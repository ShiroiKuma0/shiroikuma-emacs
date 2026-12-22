/* The house look for Emacs's own dialogs.  -*- c-file-style: "GNU" -*-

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

import android.app.AlertDialog;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;

import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;

import android.widget.Button;

import org.gnu.emacs.EmacsDialogButtonLayout;
import org.gnu.emacs.R;

/**
 * Gives the dialogs Emacs raises from Lisp (x-popup-dialog, and with
 * it yes-or-no-p after a touch) the house look: the black panel with
 * the yellow frame of {@code ShiroikumaDialog}, yellow title and text,
 * and outlined pill buttons, never filled.  The first button of the
 * dialog is its main action (3 dp frame, bold); every other button has
 * the thin 1.25 dp frame.  A button Lisp marked as destructive (the
 * {@code shiroikuma-destructive} text property on its label) is red
 * and always thin, wherever it stands.
 *
 * <p>Two calls from {@code EmacsDialog.toAlertDialog}: {@link #wrap}
 * on the context the dialog is built with, {@link #attach} on the
 * finished dialog.  Nothing about the dialog's behaviour changes.</p>
 */
public final class ShiroikumaDialogLook
{
  /** Frame and text of a destructive button: a coral that reads well
      on black, where the pure red of ShiroikumaLook.WARN does not.  */
  private static final int DESTRUCTIVE = 0xFFFF6A5E;

  private
  ShiroikumaDialogLook ()
  {
  }

  /** CONTEXT with the theme whose alert dialogs are ours.  */
  public static Context
  wrap (Context context)
  {
    return new ContextThemeWrapper (context, R.style.ShiroikumaStyle);
  }

  /** Paint DIALOG once it is shown.  DESTRUCTIVE says, button by
      button in the order Lisp gave them, which ones are red.  */
  public static void
  attach (final AlertDialog dialog, final boolean[] destructive)
  {
    dialog.setOnShowListener (new DialogInterface.OnShowListener () {
        @Override
        public void
        onShow (DialogInterface d)
        {
          try
            {
              paint (dialog, destructive);
            }
          catch (RuntimeException exception)
            {
              /* A dialog in the stock look is better than none.  */
            }
        }
      });
  }

  private static boolean
  at (boolean[] flags, int i)
  {
    return flags != null && i < flags.length && flags[i];
  }

  private static void
  paint (AlertDialog dialog, boolean[] destructive)
  {
    View root, main;
    EmacsDialogButtonLayout layout;
    int i;

    ShiroikumaLook.style (dialog);

    /* Three buttons or fewer: the platform's own, of which the
       positive one is the first button Lisp gave.  */

    main = dialog.getButton (DialogInterface.BUTTON_POSITIVE);
    pill (dialog.getButton (DialogInterface.BUTTON_POSITIVE), true,
          at (destructive, 0));
    pill (dialog.getButton (DialogInterface.BUTTON_NEGATIVE), false,
          at (destructive, 1));
    pill (dialog.getButton (DialogInterface.BUTTON_NEUTRAL), false,
          at (destructive, 2));

    /* More than three: the buttons Emacs lays out itself.  */

    root = dialog.getWindow () != null
      ? dialog.getWindow ().getDecorView () : null;
    layout = findLayout (root);

    if (layout != null)
      for (i = 0; i < layout.getChildCount (); ++i)
        if (layout.getChildAt (i) instanceof Button)
          pill ((Button) layout.getChildAt (i),
                i == 0 && (main == null
                           || main.getVisibility () != View.VISIBLE),
                at (destructive, i));
  }

  private static EmacsDialogButtonLayout
  findLayout (View view)
  {
    ViewGroup group;
    EmacsDialogButtonLayout found;
    int i;

    if (view instanceof EmacsDialogButtonLayout)
      return (EmacsDialogButtonLayout) view;

    if (!(view instanceof ViewGroup))
      return null;

    group = (ViewGroup) view;

    for (i = 0; i < group.getChildCount (); ++i)
      {
        found = findLayout (group.getChildAt (i));

        if (found != null)
          return found;
      }

    return null;
  }

  private static Drawable
  outline (Context context, float strokeDp, int color)
  {
    GradientDrawable shape;

    shape = new GradientDrawable ();
    shape.setColor (ShiroikumaLook.BG);
    shape.setStroke (Math.max (1, Math.round (strokeDp * context.getResources ()
                                              .getDisplayMetrics ().density)),
                     color);
    shape.setCornerRadius (ShiroikumaLook.dp (context, 50));
    return shape;
  }

  /* Turn BUTTON into an outlined pill; MAIN gives it the thick frame
     and bold text.  A DESTRUCTIVE button is red and never main.  A
     disabled button is dim.  */

  private static void
  pill (Button button, boolean main, boolean destructive)
  {
    Context context;
    StateListDrawable states;
    float stroke;
    int gap, side, ink;

    if (button == null)
      return;

    if (destructive)
      main = false;

    ink = destructive ? DESTRUCTIVE : ShiroikumaLook.INK;

    context = button.getContext ();
    stroke = main ? 3f : 1.25f;
    gap = ShiroikumaLook.dp (context, 4);
    side = ShiroikumaLook.dp (context, 20);

    states = new StateListDrawable ();
    states.addState (new int[] { -android.R.attr.state_enabled, },
                     outline (context, stroke, ShiroikumaLook.DIM));
    states.addState (new int[] { },
                     outline (context, stroke, ink));

    button.setAllCaps (false);
    button.setTextColor (new ColorStateList (new int[][] {
          { -android.R.attr.state_enabled, }, { }, },
        new int[] { ShiroikumaLook.DIM, ink, }));
    button.setTypeface (null, main ? Typeface.BOLD : Typeface.NORMAL);
    button.setStateListAnimator (null);

    /* The inset keeps neighbouring pills apart: Emacs's own layout
       places its buttons edge to edge.  */
    button.setBackground
      (new InsetDrawable (new RippleDrawable
                          (ColorStateList.valueOf ((ink & 0x00FFFFFF)
                                                   | 0x33000000),
                           states, null),
                          gap, gap, gap, gap));
    button.setPadding (side + gap, button.getPaddingTop (),
                       side + gap, button.getPaddingBottom ());
  }
}
