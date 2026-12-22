/* Background org-protocol links for the shiroikuma-emacs fork.  -*- c-file-style: "GNU" -*-

This file is part of the shiroikuma-emacs fork of GNU Emacs
(https://github.com/ShiroiKuma0/shiroikuma-emacs).

GNU Emacs is free software: you can redistribute it and/or modify
it under the terms of the GNU General Public License as published by
the Free Software Foundation, either version 3 of the License, or (at
your option) any later version.

GNU Emacs is distributed in the hope that it will be useful,
but WITHOUT ANY WARRANTY; without even the implied warranty of
MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
GNU General Public License for more details.

You should have received a copy of the GNU General Public License
along with GNU Emacs.  If not, see <https://www.gnu.org/licenses/>.  */

package org.gnu.emacs.shiroikuma;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;

import android.content.Context;
import android.content.Intent;

import android.net.Uri;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

import android.widget.Toast;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

import org.gnu.emacs.EmacsActivity;
import org.gnu.emacs.EmacsService;
import org.gnu.emacs.R;

/**
 * Hands an {@code org-protocol://} link to the Emacs server without
 * showing anything: no window, no frame brought to the front.
 *
 * <p>The contract: {@code android.intent.action.VIEW} with an
 * {@code org-protocol://} address and the boolean extra
 * {@link #EXTRA_BACKGROUND} set, sent to
 * {@link BackgroundLinkActivity} (no window at all) or to
 * {@code org.gnu.emacs.EmacsOpenActivity} (which then finishes before
 * it draws).  While «Use authorization token?» is on, the string extra
 * {@code token} must carry the automation token; without it the link
 * is treated as an ordinary one and Emacs comes to the front.</p>
 *
 * <p>Emacs running: emacsclient delivers the link, nothing else
 * happens.  Emacs not running: the Emacs service is started without
 * its activity, the start of EmacsActivity on behalf of the initial
 * frame is suppressed once ({@link #consumeHeadlessStart}), and the
 * link is delivered as soon as the server answers.  A failure is
 * reported in a notification.</p>
 */
public final class BackgroundLink
{
  public static final String EXTRA_BACKGROUND
    = "shiroikuma.emacs.extra.BACKGROUND";
  private static final String EXTRA_TOKEN = "token";

  private static final String CHANNEL = "shiroikuma_link";

  /* How long a cold start may take until the server answers.  */
  private static final long COLD_DEADLINE_MS = 120000;

  /* A client that fails sooner than this never reached the server;
     one that fails later may have delivered the link to an Emacs too
     busy to answer, and is never run a second time.  */
  private static final long FAST_FAILURE_MS = 5000;

  /* For how long after a headless start the start of EmacsActivity
     on behalf of the initial frame is suppressed.  */
  private static final long HEADLESS_WINDOW_MS = 120000;

  /* Elapsed time of the last headless start, or 0.  */
  private static volatile long headlessStart;

  /* Serializes deliveries: one client and one log file at a time, and
     links arrive in the order they were sent.  */
  private static final Object LOCK = new Object ();

  private static int nextNotification = 4300;

  private
  BackgroundLink ()
  {
  }

  /**
   * Whether INTENT asks for a background delivery this application
   * grants.
   */
  public static boolean
  wanted (Context context, Intent intent)
  {
    Uri uri;

    if (intent == null
        || !Intent.ACTION_VIEW.equals (intent.getAction ()))
      return false;

    uri = intent.getData ();

    if (uri == null || !"org-protocol".equals (uri.getScheme ()))
      return false;

    try
      {
        if (!intent.getBooleanExtra (EXTRA_BACKGROUND, false))
          return false;

        if (AutomationAuth.isTokenRequired (context)
            && !AutomationAuth.isTokenValid (context,
                                             intent.getStringExtra (EXTRA_TOKEN)))
          return false;
      }
    catch (RuntimeException exception)
      {
        /* An extras bundle that cannot be unparcelled.  */
        return false;
      }

    return true;
  }

  /**
   * Take the link in ACTIVITY's intent if it is a background link.
   * Return true if it was taken; the caller must then finish without
   * doing anything else.  Call on the UI thread, from onCreate.
   */
  public static boolean
  accept (Activity activity)
  {
    final Context context;
    final String link;
    final boolean cold;

    if (!wanted (activity, activity.getIntent ()))
      return false;

    context = activity.getApplicationContext ();
    link = activity.getIntent ().getData ().toString ();
    cold = EmacsService.SERVICE == null;

    if (cold)
      {
        /* Start Emacs without its activity.  This must happen here,
           while this activity is being started: a foreground service
           cannot be started from the background.  */

        try
          {
            headlessStart = SystemClock.elapsedRealtime ();
            EmacsService.extraStartupArguments = null;
            EmacsService.startEmacsService (context);
          }
        catch (RuntimeException exception)
          {
            headlessStart = 0;
            fail (context, link,
                  context.getString (R.string.shiroikuma_link_fail_start,
                                     exception.toString ()));
            return true;
          }
      }

    new Thread ("shiroikuma-background-link") {
      @Override
      public void
      run ()
      {
        synchronized (LOCK)
          {
            deliver (context, link, cold);
          }
      }
    }.start ();

    return true;
  }

  /**
   * Return true, once, if Emacs was just started for a background
   * link, in which case no activity is to be started for its initial
   * frame.  The frame is attached when EmacsActivity is next opened.
   */
  public static boolean
  consumeHeadlessStart ()
  {
    long start;

    start = headlessStart;

    if (start == 0)
      return false;

    headlessStart = 0;
    return SystemClock.elapsedRealtime () - start < HEADLESS_WINDOW_MS;
  }

  private static void
  deliver (Context context, String link, boolean cold)
  {
    File log;
    long deadline, began;
    int rc;
    String problem;

    log = new File (context.getCacheDir (), "emacsclient-background.txt");
    deadline = SystemClock.elapsedRealtime () + COLD_DEADLINE_MS;

    for (;;)
      {
        began = SystemClock.elapsedRealtime ();
        problem = null;
        rc = -1;

        try
          {
            rc = runClient (context, link, cold ? 60 : 10, log);
          }
        catch (IOException exception)
          {
            problem = exception.toString ();
          }
        catch (InterruptedException exception)
          {
            problem = exception.toString ();
          }

        if (rc == 0)
          return;

        /* Emacs is still starting: its server is not there yet.  */

        if (cold && problem == null
            && SystemClock.elapsedRealtime () - began < FAST_FAILURE_MS
            && SystemClock.elapsedRealtime () < deadline)
          {
            SystemClock.sleep (1500);
            continue;
          }

        if (problem == null)
          problem = read (log);

        if (cold && SystemClock.elapsedRealtime () >= deadline)
          problem = (context.getString (R.string.shiroikuma_link_fail_timeout,
                                        (int) (COLD_DEADLINE_MS / 1000))
                     + "\n" + problem);

        fail (context, link, problem);
        return;
      }
  }

  private static int
  runClient (Context context, String link, int timeout, File log)
    throws IOException, InterruptedException
  {
    ProcessBuilder builder;
    Process process;

    builder
      = new ProcessBuilder (EmacsService.getLibraryDirectory (context)
                            + "/libemacsclient.so",
                            "--timeout=" + timeout, "--no-wait",
                            "--reuse-frame", link);

    if (log.exists ())
      log.delete ();

    builder.redirectError (log);
    builder.redirectOutput (new File ("/dev/null"));
    process = builder.start ();
    process.getOutputStream ().close ();
    process.waitFor ();
    return process.exitValue ();
  }

  private static String
  read (File file)
  {
    FileReader reader;
    StringBuilder builder;
    char[] buffer;
    int rc;

    reader = null;
    builder = new StringBuilder ();
    buffer = new char[2048];

    try
      {
        reader = new FileReader (file);

        while ((rc = reader.read (buffer, 0, buffer.length)) != -1
               && builder.length () < 4096)
          builder.append (buffer, 0, rc);
      }
    catch (IOException exception)
      {
        builder.append (exception.toString ());
      }
    finally
      {
        try
          {
            if (reader != null)
              reader.close ();
          }
        catch (IOException exception)
          {
            /* Nothing to do.  */
          }
      }

    return builder.toString ().trim ();
  }

  /* Tell the user that LINK did not reach Emacs: a notification, or a
     toast if this application may not post notifications.  */

  private static void
  fail (final Context context, String link, String problem)
  {
    NotificationManager manager;
    Notification notification;
    Intent intent;
    PendingIntent pending;
    final String title, text;
    int id;

    title = context.getString (R.string.shiroikuma_link_fail_title);

    if (link.length () > 200)
      link = link.substring (0, 200) + "…";

    text = (problem == null || problem.isEmpty ()
            ? link : problem + "\n\n" + link);

    manager = (NotificationManager)
      context.getSystemService (Context.NOTIFICATION_SERVICE);

    try
      {
        if (manager != null && manager.areNotificationsEnabled ())
          {
            manager.createNotificationChannel
              (new NotificationChannel (CHANNEL,
                                        context.getString (R.string
                                                           .shiroikuma_link_channel),
                                        NotificationManager.IMPORTANCE_DEFAULT));

            intent = new Intent (context, EmacsActivity.class);
            intent.addFlags (Intent.FLAG_ACTIVITY_NEW_TASK);
            pending
              = PendingIntent.getActivity (context, 0, intent,
                                           PendingIntent.FLAG_IMMUTABLE);

            notification = new Notification.Builder (context, CHANNEL)
              .setContentTitle (title)
              .setContentText (text)
              .setStyle (new Notification.BigTextStyle ().bigText (text))
              .setSmallIcon (R.drawable.shiroikuma_notification)
              .setContentIntent (pending)
              .setAutoCancel (true)
              .build ();

            synchronized (BackgroundLink.class)
              {
                id = nextNotification++;
              }

            manager.notify (id, notification);
            return;
          }
      }
    catch (RuntimeException exception)
      {
        /* Fall through to the toast.  */
      }

    new Handler (Looper.getMainLooper ()).post (new Runnable () {
        @Override
        public void
        run ()
        {
          Toast.makeText (context, title + "\n" + text,
                          Toast.LENGTH_LONG).show ();
        }
      });
  }
}
