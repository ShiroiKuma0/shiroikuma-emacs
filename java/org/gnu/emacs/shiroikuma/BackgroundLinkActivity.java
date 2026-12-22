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

import android.content.Intent;

import android.os.Bundle;

import org.gnu.emacs.EmacsOpenActivity;

/**
 * The door for background links that never shows a window: its theme
 * is Theme.NoDisplay, and it finishes inside onCreate.  It takes what
 * {@link BackgroundLink} describes; anything else (no extra, another
 * scheme, a missing token) is passed on to EmacsOpenActivity
 * unchanged, and so behaves as an ordinary link.
 */
public final class BackgroundLinkActivity extends Activity
{
  @Override
  public void
  onCreate (Bundle savedInstanceState)
  {
    Intent intent;

    super.onCreate (savedInstanceState);

    if (!BackgroundLink.accept (this) && getIntent () != null)
      {
        try
          {
            intent = new Intent (getIntent ());
            intent.setClass (this, EmacsOpenActivity.class);
            intent.removeExtra (BackgroundLink.EXTRA_BACKGROUND);
            startActivity (intent);
          }
        catch (RuntimeException exception)
          {
            /* Nothing can be shown from here.  */
          }
      }

    finish ();
  }
}
