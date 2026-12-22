# Changelog

This file carries the history of the **白い熊 GNU Emacs** fork (`shiroikuma-emacs`) — everything
built on top of stock GNU Emacs, one section per fork release, newest first, each naming the
upstream commit it is rebased on: `### 白い熊 GNU Emacs` for our changes, `### Upstream GNU
Emacs <range>` for what upstream newly brings. Between releases the top section is
`## Unreleased`. Upstream GNU Emacs ships no `CHANGELOG.md`; its own history is
`etc/NEWS` and the `ChangeLog.*` files, which are left untouched.

## 32.0.50+2026-12-20.12-47.g748486d7+005 — 2026-12-22

### 白い熊 GNU Emacs

- Fix: the button labels of a dialog raised from Lisp show their real text. Every character
  outside Latin-1 was cut to its low byte — “削除” appeared as “Jd”, “取消” as one stray glyph —
  because upstream’s `ENCODE_MENU_STRING` ended in `string_make_unibyte` on Android; it now
  hands the string on unchanged. The pane and item names of an alist-style `x-popup-menu` had
  the same fault and are corrected with it. The message text was never affected.
- New: Lisp can mark a dialog button as destructive with a text property on its label —
  `(propertize "削除" 'shiroikuma-destructive t)`. Such a button has a coral frame and coral
  text (`#FF6A5E`) and always the thin frame and normal weight, even as the first button.
  `x-popup-dialog` returns what it returned before; other builds of Emacs ignore the property.
- Change: a dialog with four or more buttons is laid out from the right — the first button,
  the main action, stands at the right end of the first row and every row fills from the
  right, as the platform already does with up to three buttons.
- Build `+004` (2026-12-22, `versionCode 320050028`) first carried all three, with the
  destructive button in red `#FF5252`; it was delivered but not released. This release is
  `versionCode 320050029`.

## 32.0.50+2026-12-20.12-47.g748486d7+003 — 2026-12-22

### 白い熊 GNU Emacs

- Fix: the unset export directory reads “Not set — tap to choose a directory” (it said
  “folder”); the same word is gone from the README and the code comments.
- `versionCode 320050027`.

## 32.0.50+2026-12-20.12-47.g748486d7+002 — 2026-12-22

### 白い熊 GNU Emacs

- Change: the dialogs Emacs raises from Lisp (`x-popup-dialog`, and `yes-or-no-p` after a
  touch) have the house look — the black panel with the yellow frame, yellow title and text,
  and outlined pill buttons. The first button is the main action (thick frame, bold text); the
  others have the thin frame. Answers and dismissal behave as before.
- New: an `org-protocol://` link can be handed to Emacs **in the background** — no window, and
  no Emacs frame brought to the front. Another app sends `android.intent.action.VIEW` with the
  link and the boolean extra `shiroikuma.emacs.extra.BACKGROUND` to
  `shiroikuma.emacs/org.gnu.emacs.shiroikuma.BackgroundLinkActivity` (never shows a window) or
  to `shiroikuma.emacs/org.gnu.emacs.EmacsOpenActivity` (finishes before it draws). Links
  without the extra behave as before.
- New: when Emacs is not running, a background link starts it without a frame on screen; the
  link is delivered as soon as the Emacs server answers (up to 120 seconds), and the frame
  appears when Emacs is next opened.
- New: a background link that does not reach Emacs is reported in a notification (channel
  “白い熊 GNU Emacs background links”) with emacsclient’s own message; tapping it opens Emacs.
- New: while “Use authorization token?” is on, a background link must carry the automation
  token in the string extra `token`; without it the link is treated as an ordinary one.
- New: the app is fully translated into Japanese — the UI page, Export / Import, the
  automation rows, the notifications and upstream’s three “Emacs options” rows.
- Build `+001` (2026-12-21, `versionCode 320050025`) first carried the background links and the
  Japanese translation; it was delivered but not released. This release is `versionCode 320050026`.

## 32.0.50+2026-12-20.12-47.g748486d7+000 — 2026-12-20

### 白い熊 GNU Emacs

- None in the fork layer: the fork commits were rebased onto `748486d7` without a conflict.
- The build counter starts again at `+000` on the new pin (`32.0.50+2026-12-20.12-47.g748486d7+000`);
  `versionCode 320050024`, so it installs over the previous build as an ordinary update.

### Upstream GNU Emacs `067ae759`..`748486d7`

1 commit (2026-12-20); none on the Android port; `AC_INIT` stays `32.0.50`.

- Fix: subprocess handling on MS-Windows is thread-safe (Bug#82462) — Windows only; on Android
  two internal lock helpers in `src/thread.c` merely become `extern`.

## 32.0.50+2026-12-19.23-15.g067ae759+000 — 2026-12-20

### 白い熊 GNU Emacs

- None in the fork layer: the fork commits were rebased onto `067ae759` without a conflict.
- The build counter starts again at `+000` on the new pin (`32.0.50+2026-12-19.23-15.g067ae759+000`);
  `versionCode 320050023`, so it installs over the previous build as an ordinary update.

### Upstream GNU Emacs `e7b94a5a`..`067ae759`

4 commits (2026-12-19); none on the Android port; `AC_INIT` stays `32.0.50`.

- Fix: EditorConfig glob patterns are translated to regexps anew — character sets (`[…]`) and a
  `\` before `*` and `?` are now handled correctly, so section names using them match the right
  files.
- Internal: new tests, `test/lisp/editorconfig-fnmatch-tests.el` (not shipped in the app).

## 32.0.50+2026-12-19.16-44.ge7b94a5a+000 — 2026-12-19

### 白い熊 GNU Emacs

- None in the fork layer: the fork commits were rebased onto `e7b94a5a` without a conflict.
- The build counter starts again at `+000` on the new pin (`32.0.50+2026-12-19.16-44.ge7b94a5a+000`);
  `versionCode 320050022`, so it installs over the previous build as an ordinary update.

### Upstream GNU Emacs `9d8dbdfd`..`e7b94a5a`

14 commits (2026-12-18 – 2026-12-19, two merges from `emacs-31`); none on the Android port;
`AC_INIT` stays `32.0.50`.

- Fix: `set-auto-mode` can no longer loop forever on a matching-alist entry, so opening certain
  files no longer hangs Emacs.
- Fix / Performance: syntax-propertize no longer runs during a tree-sitter query.
- Fix: `markdown-ts-mode` fills list-item paragraphs apart (bug#82470), with new fill-region tests.
- Fix: Tramp handles plink options correctly with multi-hop.
- Fix: the `rust` regexp of `compilation-mode` allows leading spaces.
- Fix: cursor positioning in the Dunnet game.
- Internal: `grep.el` supports MSYS2 find/grep (the command builder is reworked); PGTK no longer
  delays mouse hover; a compilation warning in `transpose-regions`; comment fixes.

## 32.0.50+2026-12-19.07-23.g9d8dbdfd+000 — 2026-12-19

### 白い熊 GNU Emacs

- None in the fork layer: the fork commits were rebased onto `9d8dbdfd` without a conflict.
- The build counter starts again at `+000` on the new pin (`32.0.50+2026-12-19.07-23.g9d8dbdfd+000`);
  `versionCode 320050021`, so it installs over the previous build as an ordinary update.

### Upstream GNU Emacs `d93b7f6b`..`9d8dbdfd`

18 commits (2026-12-15 – 2026-12-19); none on the Android port; `AC_INIT` stays `32.0.50`.

- Changed behaviour: the `\=` regexp operator now has a defined meaning for strings — it matches
  an empty string at the beginning of the search, e.g. at the START position of `string-match`
  (`etc/NEWS`).
- Performance: `keep-lines` is faster when lines have many matches.
- Performance: `c-indent-region` is refactored and optimised (CC Mode).
- Fix: `project-any-command` always applies `project-current-directory-override`, following the
  approach of `project-switch-project`.
- Fix: SHR handles invalid uses of `<li>` properly.
- Fix: `vtable-update-object` preserves the column when updating the current line.
- Fix: `use-package-core.el` installs a workaround for bug#82447.
- Internal: CC Mode modernises unquoted `font-lock-*-face` and fixes whitespace; `cond-star.el`
  version 1.1 (bug#82471); minor Tramp changes; the manual's `addr2line` advice in the Trouble
  section; doc and comment fixes.

## 32.0.50+2026-12-14.10-23.gd93b7f6b+000 — 2026-12-14

### 白い熊 GNU Emacs

- None in the fork layer: the fork commits were rebased onto `d93b7f6b` without a conflict.
- The build counter starts again at `+000` on the new pin (`32.0.50+2026-12-14.10-23.gd93b7f6b+000`);
  `versionCode 320050020`, so it installs over the previous build as an ordinary update.

### Upstream GNU Emacs `ab5082fa`..`d93b7f6b`

16 commits (2026-12-13 – 2026-12-14); none on the Android port; `AC_INIT` stays `32.0.50`.

- Fix: no more crashes in `transpose-regions` and `replace-region-contents` (`src/editfns.c`).
- Fix: no more crash in `bidi_find_paragraph_start` on narrowed buffers (bug#82357).
- Changed behaviour: `tty-defined-color-alist` is obsolete — every terminal has its own colour
  list (`tty-color-alist` takes a frame); top-level `tty-color-define` calls in an init file
  belong in `tty-setup-hook`. Text terminals only (`emacs -nw`).
- Performance: Tramp sends its shell commands in batches, with fewer round trips.
- UI: `remove-hook` offers its candidates in the hook's own order (bug#82434).
- Fix: `ange-ftp-delete-file` no longer signals an error for a missing file.
- Internal: the `string-empty-p` docstring change is reverted; typo fixes and reformats.

## 32.0.50+2026-12-13.06-44.gab5082fa+000 — 2026-12-13

### 白い熊 GNU Emacs

- None in the fork layer: the fork commits were rebased onto `ab5082fa` without a conflict.
- The build counter starts again at `+000` on the new pin (`32.0.50+2026-12-13.06-44.gab5082fa+000`);
  `versionCode 320050019`, so it installs over the previous build as an ordinary update.

### Upstream GNU Emacs `6d24c793`..`ab5082fa`

11 commits (2026-12-08 – 2026-12-13); none on the Android port; `AC_INIT` stays `32.0.50`.

- Fix: the text-property search functions guard against an invalid LIMIT (`src/textprop.c`).
- Performance: `flex` completion is faster when many candidates do not match (bug#82333).
- Feature: Eglot 1.27 — stale diagnostics of visited files are dropped (bug#82290), and packages
  can supply their own code-action kinds (bug#82316); Jsonrpc 1.0.31, refactor.el 0.1.2.
- UI: the diff, ediff and smerge faces get adjusted brightness on a dark background.
- Fix: Flymake's “fancy” inline diagnostics are aligned correctly (bug#82232).
- Fix: `c-or-c++-mode` recognises `namespace` followed by a newline and `{` as C++.
- Internal: `configure` treats MidnightBSD as FreeBSD (no effect on Android).

## 32.0.50+2026-12-12.11-56.g6d24c793+000 — 2026-12-12

### 白い熊 GNU Emacs

- None in the fork layer: the fork commits were rebased onto `6d24c793` without a conflict.
- The build counter starts again at `+000` on the new pin (`32.0.50+2026-12-12.11-56.g6d24c793+000`);
  `versionCode 320050018`, so it installs over the previous build as an ordinary update.

### Upstream GNU Emacs `4d725fa2`..`6d24c793`

One commit (2026-12-12); none on the Android port; `AC_INIT` stays `32.0.50`.

- Performance: Tramp sends its shell setup commands in batches (`tramp-send-commands-batch`), so
  opening a remote connection needs fewer round trips (Bug#56342).

## 32.0.50+2026-12-12.11-39.g4d725fa2+000 — 2026-12-12

### 白い熊 GNU Emacs

- None in the fork layer: the fork commits were rebased onto `4d725fa2` without a conflict.
- The build counter starts again at `+000` on the new pin; `versionCode 320050017`, so it
  installs over the `+000` of `ded982d4` as an ordinary update.

### Upstream GNU Emacs `ded982d4`..`4d725fa2`

24 commits (2026-11-18 – 2026-12-12), mostly merges from `emacs-31` (the 31.2 release
bookkeeping); none on the Android port; `AC_INIT` stays `32.0.50`.

- Fix: `vhdl-mode` asks before `load-file` on untrusted content.
- Fix: `gnutls-bye` no longer errors on non-TLS processes.
- Fix: EasyPG works under the Turkish language environment.
- Fix: `define-minor-mode` tolerates an invalid `fill-column`.
- Fix: `plist-get` `gv-expander` / `gv-ref` return the right value.
- Fix: `Man-default-man-entry` handles empty strings.
- Fix: FreeBSD 15 AF_UNIX socket overflow (FreeBSD only).
- Internal: typo and documentation fixes; Emacs 31.2 version bump and `ldefs-boot.el`.

## 32.0.50+2026-12-10.21-14.gded982d4+000 — 2026-12-11

### 白い熊 GNU Emacs

- None in the fork layer: the fork commits were rebased onto `ded982d4` without a conflict.
- The build counter starts again at `+000` on the new pin; `versionCode 320050016`, so it
  installs over the `+000` of `6c051a17` as an ordinary update.

### Upstream GNU Emacs `6c051a17`..`ded982d4`

Two commits (2026-12-10), none on the Android port (`java/`, `src/android*`, `src/sfnt*`,
`cross/`, `exec/`, `configure.ac`); `AC_INIT` stays `32.0.50`.

- Fix: `C-u C-x =` (describe the character at point) no longer trips over text properties
  whose names are not symbols (`lisp/descr-text.el`).
- Internal: a redundant reallocation dropped from the text-terminal menu code
  (`tty_menu_make_room`, `src/term.c`); nothing visible changes.

## 32.0.50+2026-12-10.14-34.g6c051a17+000 — 2026-12-10

### 白い熊 GNU Emacs

- None in the fork layer: the fork commits were rebased onto `6c051a17` without a conflict.
- The build counter starts again at `+000` on the new pin; `versionCode 320050015`, so it
  installs over the `+000` of `f7f37d02` as an ordinary update.

### Upstream GNU Emacs `f7f37d02`..`6c051a17`

One commit (2026-12-10), none on the Android port (`java/`, `src/android*`, `src/sfnt*`,
`cross/`, `exec/`, `configure.ac`); `AC_INIT` stays `32.0.50`.

- Feature: in `context-menu-mode`, typing “`” on read-only text (Help, Info, Dired …) opens
  the context menu (`context-menu-open`) — a way to it without `mouse-3`; a mode's own “`”
  binding still wins (`lisp/mouse.el`, `etc/NEWS`, the Emacs manual's “Menu Mouse Clicks”).

## 32.0.50+2026-12-10.12-53.gf7f37d02+000 — 2026-12-10

### 白い熊 GNU Emacs

- None in the fork layer: the fork commits were rebased onto `f7f37d02` without a conflict.
- The build counter starts again at `+000` on the new pin; `versionCode 320050014`, so it
  installs over the `+000` of `3c357f03` as an ordinary update.

### Upstream GNU Emacs `3c357f03`..`f7f37d02`

Four commits (2026-12-10), none on the Android port (`java/`, `src/android*`, `src/sfnt*`,
`cross/`, `exec/`, `configure.ac`); `AC_INIT` stays `32.0.50`.

- Fix: paragraph filling (`M-q`) breaks lines of wide characters — Japanese and other
  full-width text — in the right places again (`lisp/textmodes/fill.el`).
- Feature: the directory prompt of `C-x v d` has a future history — `M-n` offers useful
  defaults (`lisp/vc/vc-dir.el`).
- Internal: new tests for `fill-region-as-paragraph-default`.
- Internal: the Lisp manual documents text properties more clearly (`doc/lispref/text.texi`).

## 32.0.50+2026-12-10.11-20.g3c357f03+000 — 2026-12-10

### 白い熊 GNU Emacs

- None in the fork layer: the fork commits were rebased onto `3c357f03` without a conflict.
- The build counter starts again at `+000` on the new pin; `versionCode 320050013`, so it
  installs over the `+000` of `c57135d6` as an ordinary update.

### Upstream GNU Emacs `c57135d6`..`3c357f03`

One commit (2026-12-10), none on the Android port (`java/`, `src/android*`, `src/sfnt*`,
`cross/`, `exec/`, `configure.ac`); `AC_INIT` stays `32.0.50`.

- Fix: with `goto-address-mode` on, activating a URL that embeds a mail address (such as
  `https://example.org/list/foo.bar@example.com/`) now opens the URL from anywhere inside it,
  instead of composing a mail to the embedded address (bug#82388).
- Internal: new tests `test/lisp/net/goto-addr-tests.el` for that fix.

## 32.0.50+2026-12-10.10-33.gc57135d6+000 — 2026-12-10

### 白い熊 GNU Emacs

- None in the fork layer: the fork commits were rebased onto `c57135d6` without a conflict.
- The build counter starts again at `+000` on the new pin; `versionCode 320050012`, so it
  installs over the `+000` of `3e3f6544` as an ordinary update.

### Upstream GNU Emacs `3e3f6544`..`c57135d6`

Eleven commits (2026-12-09 – 2026-12-10), none on the Android port (`java/`, `src/android*`,
`src/sfnt*`, `cross/`, `exec/`, `configure.ac`); `AC_INIT` stays `32.0.50`.

- Fix: `src/eval.c` no longer uses `nullptr` in the delayed-message code, which upstream names a
  fix of the Android build.
- Fix: the message saved by `with-delayed-message` is held in a Lisp object on the stack, so it
  can no longer be garbage-collected prematurely.
- Feature: new option `sgml-omit-optional-close-tags` — when it is non-nil, `sgml-close-tag`
  does not insert optional end tags such as `</p>` (bug#82343).
- Changed behaviour: the return value of `sgml-close-tag` now indicates whether it closed an
  element (bug#82343).
- Changed behaviour: `sgml-unclosed-tags` and `sgml-empty-tags` now include all the HTML5
  elements (bug#82343).
- Fix: RefTeX's `reftex-all-document-files` lists a file once even when it is `\input`'ed
  several times (bug#82419).
- Internal: documentation, comments and typos (`dired-sort-by-name-regexp`,
  `byte-run--set-function-type`, `markdown-ts--fill-list-item`, two notes on why
  `with-delayed-message` does not use normal timers).

## 32.0.50+2026-12-09.03-54.g3e3f6544+000 — 2026-12-09

### 白い熊 GNU Emacs

- None in the fork layer: the fork commits were rebased onto `3e3f6544` without a conflict.
- The build counter starts again at `+000` on the new pin; `versionCode 320050011`, so it
  installs over `+010` as an ordinary update.

### Upstream GNU Emacs `8f05a4a1`..`3e3f6544`

Eight commits (2026-12-08 – 2026-12-09), none on the Android port (`java/`, `src/android*`,
`src/sfnt*`, `cross/`, `exec/`, `configure.ac`); `AC_INIT` stays `32.0.50`.

- Fix: `visual-wrap-prefix-mode` no longer hangs in a narrowed buffer.
- Changed behaviour: `length<`, `length=` and `length>` now have well-defined behaviour on dotted
  and cyclic lists — a dotted list has as many elements as conses, a cyclic list is infinitely
  long; formerly they were inconsistent and sometimes signalled errors (bug#82363).
- Feature: the macro `with-delayed-message` supports temporary messages and can restore the
  previous message after its body finishes.
- Internal: `nthcdr` bignum simplification.
- Fix: missing and wrong Edebug specifications (`with-delayed-message`, `rx-let-eval` and a few
  others in `subr.el`, `dired.el`, `faces.el`).

## 32.0.50+2026-12-07.17-15.g8f05a4a1+010 — 2026-12-08

### 白い熊 GNU Emacs

- The versioning follows the global fork rules: `versionCode` is a plain `FORK_VERSION_CODE` in
  `fork.properties`, raised by one with every build and no longer computed from upstream's
  `Version-code:` slot (`320050010` for `+010`, one above `+009`); `BUILD_NUMBER` starts again at
  `+000` on every new upstream pin. Nothing changes in the app.
- The fork's changelog is now `CHANGELOG-shiroikuma.md` (it was `CHANGELOG.md`), with one
  `### 白い熊 GNU Emacs` and one `### Upstream GNU Emacs` part per release.
- The repository no longer carries agent skills of its own (`.claude/skills/` removed).
- Same upstream base and same app as `+009`; installs over it as an ordinary update
  (`versionCode 320050010`).

### Upstream GNU Emacs since `8f05a4a1`

- No new upstream commits; the base is still `8f05a4a1`.

## 32.0.50+2026-12-07.17-15.g8f05a4a1+009 — 2026-12-08

**Upstream base:** [emacs-mirror/emacs](https://github.com/emacs-mirror/emacs) branch `master`,
commit `8f05a4a1b45` (2026-12-07 17:15 UTC, *"Set non-nil DEDICATED flag in some 'get-\*-window'
calls"*), `AC_INIT` version `32.0.50`, F-Droid `Version-code:` slot `320050000`.
`versionName 32.0.50+2026-12-07.17-15.g8f05a4a1+009`, `versionCode 320050009`, `arm64-v8a`,
`minSdk 29` (Android 10+), `targetSdk 37`. Installs over `+008` as an ordinary update.

### 白い熊 GNU Emacs

- **None in the fork layer.** This release is a pure upstream sync: the fork commits were rebased
  onto `8f05a4a1` without a conflict. The installed-id patch list, the 白い熊 GNU Emacs UI page,
  Export / Import and the automation contract are byte-for-byte what `+008` shipped.
- The dependency set in `emacs_deps/` is unchanged.

### Upstream GNU Emacs `4efa8317`..`8f05a4a1`

6 upstream commits (all of 2026-12-07).

**Android port and build**

- No change to `java/`, `src/android*`, `src/sfnt*`, `lisp/term/android-win.el`, `configure.ac`,
  `cross/`, `exec/`, `m4/ndk-build.m4` or the dependency script.

**Core C that also compiles into `libemacs.so`**

- `src/composite.c`, `src/indent.c`, `src/character.c`: column counting on GUI frames is fixed
  (Bug#82371). A composed sequence is measured with the font whose glyphs actually display it, the
  number of columns is rounded to the nearest integer instead of truncated, and every glyph with a
  non-zero pixel width counts as at least one column; `scan_for_column` no longer mis-measures the
  glyphs at the end position.

**Emacs itself** (from `etc/NEWS` and the commit log)

- **Rectangles:** `rect.el` handles multi-character grapheme clusters — when `move-to-column`
  overshoots, it steps back to the start of the cluster instead of assuming one column per
  character (Bug#82371).
- **Tramp:** new optional connection method `encapsule`, for the system containers provided by
  Encapsule (`tramp-encapsule-program`, `tramp-enable-encapsule-method`).
- **Compilation:** `compilation-filter-hook` runs before the errors are parsed, so a hook that
  deletes text — `ansi-color-compilation-filter` — no longer makes the same lines count twice in
  the mode-line error counters (Bug#82314).
- **Dedicated windows:** `dabbrev-expand`, `eldoc-minibuffer-message`, `sql-execute`,
  `erc-status-sidebar-click` and three `tab-bar` functions now ask for a window regardless of its
  dedicated status, and so no longer fail when the only window is dedicated (Bug#82386).
- **RefTeX:** better matched text when following an entry from the table of contents, for the
  macros of `contract.sty`.
- `etc/NEWS` received presentational fixes only, besides the Tramp entry.

## 32.0.50+2026-12-07.01-48.g4efa8317+008 — 2026-12-07

**Upstream base:** [emacs-mirror/emacs](https://github.com/emacs-mirror/emacs) branch `master`,
commit `4efa8317a25` (2026-12-07 01:48 UTC, a merge of Savannah's `master`), `AC_INIT` version
`32.0.50`, F-Droid `Version-code:` slot `320050000`.
`versionName 32.0.50+2026-12-07.01-48.g4efa8317+008`, `versionCode 320050008`, `arm64-v8a`,
`minSdk 29` (Android 10+), `targetSdk 37`. Installs over `+006` as an ordinary update.

### 白い熊 GNU Emacs

- **None in the fork layer.** This release is a pure upstream sync, made in two steps: the six fork
  commits were rebased onto `2bdf5612` (2026-12-02, built as `+007`, which was tested but not
  published) and then onto `4efa8317`, both times without a conflict. The installed-id patch list,
  the 白い熊 GNU Emacs UI page, Export / Import and the automation contract are byte-for-byte what
  `+006` shipped.
- The dependency set in `emacs_deps/` is unchanged.

### Upstream GNU Emacs `d7d730f5`..`4efa8317`

66 upstream commits (2026-11-29 → 2026-12-07).

**Android port and build**

- No change to `java/`, `src/android*`, `src/sfnt*`, `lisp/term/android-win.el`, `cross/`, `exec/`,
  `m4/ndk-build.m4` or the dependency script.
- `configure.ac` gained a check for libX11 1.8.14 and the `X_DEFER_TEARDOWN` define, a reworded
  GTK warning and one more line in the configure summary (*"Does Emacs survive X disconnects?"*).
  All of it sits inside the X11 / GTK branches, which an Android configure never enters; no option
  the fork passes moved.

**Core C that also compiles into `libemacs.so`**

- `src/sort.c`: the binary sort no longer subtracts pointers into different arrays — undefined
  behaviour that was observed with Clang, the compiler the Android build uses (Bug#82322).
- `src/data.c`: a crash in `bool-vector-union` is fixed.
- `src/font.c`: `font-has-char-p` is protected against font-spec arguments (Bug#82401).
- `src/textprop.c`, `src/editfns.c`, `src/insdel.c`: the `INHERIT` argument of
  `replace-region-contents` is handled correctly.
- `src/window.c`, `src/xdisp.c`, `src/frame.c`: `delete-window-internal` records the window buffer
  only for a live window; a wrong `window-side` parameter is fixed (Bug#82356); a follow-up to the
  window-scroll-functions change.
- `src/process.c`: *"Restore current buffer on nonlocal exits"* was reverted.
- `src/alloc.c`: the malloc-alignment check was ported to musl on powerpc and to glibc before 2.26
  (Bug#82325).
- `src/keyboard.c`: Kitty Keyboard Protocol escape sequences split across reads are handled (text
  terminals only).

**Emacs itself** (from `etc/NEWS` and the commit log)

- **Tab line:** new commands `tab-line-switch-to-next-group` (`C-x <UP>`) and
  `tab-line-switch-to-prev-group` (`C-x <DOWN>`); the status of modified buffers is kept current.
- **vtable:** new `vtable-mode` and the `:keymap 'none` parameter (Bug#82131).
- **Minibuffer:** `completion-selected-candidate` was promoted.
- **Hangul** composition was corrected to conform to Unicode.
- GTK builds on X can survive a lost X display (not applicable to Android).
- `file-equal-p` copes better with files that change behind Emacs's back; `insert-directory` uses
  `--` as the separator; `scroll-preserve-screen-position` is fixed in hscrolled windows on text
  terminals.
- **Tramp:** `process-attributes` fixed; timers are suspended while Tramp waits for a regexp.
- **Gnus / mail:** IMAP search no longer double-quotes query strings; `nnimap-transform-headers`
  uses a hash table; `message-tokenize-header` trims whitespace.
- `format-spec`: an edge case with `IGNORE-MISSING` fixed, and it now uses `with-work-buffer`;
  `customize-push-and-save` defers the save with `after-load-functions`.
- The obsolete `font-lock-*-face` variables were replaced across some seventy major modes.

## 32.0.50+2026-11-29.09-52.gd7d730f5+006 — 2026-11-29

**Upstream base:** [emacs-mirror/emacs](https://github.com/emacs-mirror/emacs) branch `master`,
commit `d7d730f5aa7` (2026-11-29 09:52 UTC, *"'makefile-mode': show buffer when warning at save
time"*), `AC_INIT` version `32.0.50`, F-Droid `Version-code:` slot `320050000`.
`versionName 32.0.50+2026-11-29.09-52.gd7d730f5+006`, `versionCode 320050006`, `arm64-v8a`,
`minSdk 29` (Android 10+), `targetSdk 37`. Installs over `+005` as an ordinary update.

### 白い熊 GNU Emacs

- **None in the fork layer.** This release is a pure upstream sync: the four fork commits were
  rebased onto the new base without a conflict, and the installed-id patch list, the 白い熊 GNU
  Emacs UI page, Export / Import and the automation contract are byte-for-byte what `+005` shipped.
- The build ran with a fresh `./configure` (upstream reworked `configure.ac`); the dependency set
  in `emacs_deps/` is unchanged.

### Upstream GNU Emacs `f0430371`..`d7d730f5`

772 upstream commits (2026-09-13 → 2026-11-29).

**Android port and build**

- *Fix the Android build* — `src/fileio.c` now includes `treesit.h` on Android too; a tree-sitter
  change had broken the Android compile in between. The same commit adds `java/wrap.sh`, the NDK's
  stock ASan wrapper script, which nothing references and which is not packaged.
- `configure.ac` lost 184 lines in a malloc clean-up: `gmalloc`, `GNU_MALLOC` and `ralloc` are now
  MS-DOS only, and the probes for old glibc malloc hooks, `sbrk`, `aligned_alloc`,
  `sys/vlimit.h` and `BROKEN_GET_CURRENT_DIR_NAME` are gone; `-Wvla` is no longer suppressed.
  Android already used the system allocator, and no option the fork passes moved.
- No change to `java/*.java`, `java/Makefile.in`, `java/AndroidManifest.xml.in`, `src/android*`,
  `src/sfnt*`, `lisp/term/android-win.el`, `cross/`, `exec/` or the dependency script.
- `.gitignore` gained rules for `*.i`, `*.s`, `*.patch`, `*.diff`, `*.rej`, bundles and root-level
  archives.

**Emacs itself** (from `etc/NEWS`)

- **The regexp engine now matches in linear time** (full memoization of failures).
- **Unicode 18.0.**
- Support for the **Kitty Keyboard Protocol**; overline on text terminals; underline, overline and
  strike-through can scale with the text.
- New library **`refactor`** — the generic code-action machinery moved out of Eglot.
- New faces `header-line-emphasis` and `mode-line-recursive-edit`; `%e` in the mode line warns
  when memory is low; a dialog with too many items degrades gracefully.
- `make-network-process` can set TCP keepalive options; new default for
  `backup-by-copying-when-privileged-mismatch`.
- **Tramp:** new method `wslc`; stricter `~USER` expansion; `tramp-archive.el` and the `afp` and
  `gdrive` methods removed.
- **VC / Diff:** new options `vc-dir-simple-unmark-all-files` and
  `vc-quick-select-current-working-tree`; `diff-switches` includes `-r`; Diff mode's new `f`
  command jumps to the old source.
- **SHR / browse-url:** consistent list indentation, `<ol>` attributes, numeric prefixes for
  `shr-next-link` / `shr-previous-link`; `browse-url-chromium` / `browse-url-chrome` can open new
  windows.
- **Gnus / mail:** non-ASCII IMAP search queries (RFC 9755), `nnimap-native-utf8`, auth-source
  support in `imap.el`, MML can generate unobtrusive signatures.
- **Other:** Kyrgyz language environment and input method; Desktop saves and restores
  `buffer-list`; `use-package`'s `:ensure t` installs only at run time; Ruff messages in
  `compilation-mode`; Calc's mass unit `stone`; `number-to-roman` / `roman-to-number`; a `LESSP`
  parameter for `directory-files-recursively`; `column-ignore-props`; D-Bus error handlers for
  asynchronous calls; more accurate Common Lisp parsing in Lisp mode; Speedbar keybinding and
  option clean-ups; `byte-compile-file` ignores `.dir-locals.el`.

## 32.0.50+2026-09-13.02-35.gf0430371+005 — 2026-09-13

**Upstream base:** [emacs-mirror/emacs](https://github.com/emacs-mirror/emacs) branch `master`,
commit `f0430371c8d5b1e172670cdbc59f4d298be64a29` (2026-09-13 02:35 UTC, *"elec-pair.el: fix typo
in comment"*), `AC_INIT` version `32.0.50`, F-Droid `Version-code:` slot `320050000`.
`versionName 32.0.50+2026-09-13.02-35.gf0430371+005`, `versionCode 320050005`, `arm64-v8a`,
`minSdk 29` (Android 10+), `targetSdk 37`. First fork release — this section lists everything
built on top of stock.

### 白い熊 GNU Emacs

#### Major features

- **GNU Emacs `master` for Android with the full dependency set**, configured the way the
  SourceForge `termux/` packages are: `--with-gnutls`, `--with-harfbuzz`, `--with-tree-sitter`,
  `--with-sqlite3`, `--with-xml2`, `--with-gif --with-jpeg --with-png --with-tiff --with-webp`,
  `--with-selinux`, all from upstream's own ndk-build ports (`admin/download-android-deps.sh 64`);
  `--without-android-debug`, `--with-native-compilation=no`. One ABI, `arm64-v8a`, built with
  `aarch64-linux-android29-clang` (`minSdk 29`).
- **Termux's shared user ID** (`./configure --with-shared-user-id=com.termux`) and the Termux
  family's signing key, so the Emacs process runs as the same Linux user as Termux and every tool
  in `/data/data/com.termux/files/usr` is readable and executable from `shell`, `eshell`,
  `compile`, `vc`, `grep`, `eglot`, `magit` and the rest. `HOME` is
  `/data/data/shiroikuma.emacs/files`; the stock app's home migrates with one
  `cp -a /data/data/org.gnu.emacs/files/. /data/data/shiroikuma.emacs/files/` from Termux.
- **Installs side-by-side with the stock `org.gnu.emacs`** as `shiroikuma.emacs` — the installed
  id is renamed at packaging time (aapt `--rename-manifest-package`) while the `org.gnu.emacs`
  Java namespace, which every JNI class path in `src/android*.c` depends on, stays as upstream has
  it. Every runtime use of the package name was made to follow the *installed* id (see *Identity &
  packaging*), which is what removes `INSTALL_FAILED_CONFLICTING_PROVIDER` and lets both apps
  coexist.
- **The 白い熊 GNU Emacs UI page** (`org.gnu.emacs.shiroikuma.ShiroikumaUiActivity`) replacing the
  stock options screen, with Export/Import of the whole `~`, the stock options, Appearance and
  Reset (see *UI & theming*).
- **Export / Import of settings and the entire Emacs home directory** as one zip with an in-tree
  tar engine, and the **sister-app backup-automation contract v2** so 保存復元 (the
  shiroikuma-jiyusagyoban automation) and 応用管理 can back the app up headlessly (see *Backup &
  automation*).
- **Upstream-pinned versioning**: `versionName = <AC_INIT>+<base commit date>.<HH-MM>.g<sha8>+<NNN>`
  (UTC committer time and 8-char sha of `git merge-base HEAD master`), `versionCode` = upstream's
  reserved `Version-code:` trailer + `BUILD_NUMBER` (`320050000 + N`, plain integer, monotonic
  across syncs — reset only when the base itself moves). Upstream's `AC_INIT` literal and the
  manifest's placeholder `android:versionCode="30"` are read, never edited, so a rebase never
  conflicts.

#### UI & theming

- **Black/yellow traced launcher icon**: the gnu-E swirl inside a disc outline as `#FFFF00` line
  art on black (`design/shiroikuma-emacs-icon.svg`); the options entry adds a wrench
  (`design/shiroikuma-emacs-ui-icon.svg`). `tools/icon/emit_launcher.py` generates everything from
  the two SVG models: the adaptive icons (`java/res/mipmap-v26/shiroikuma_icon.xml`,
  `shiroikuma_ui_icon.xml`, with `drawable/shiroikuma_background.xml`, `shiroikuma_foreground.xml`,
  `shiroikuma_ui_foreground.xml`), the legacy mipmap PNGs (`mipmap/shiroikuma_icon.png`,
  `shiroikuma_ui_icon.png`), the DocumentsProvider sidebar icon (`drawable/shiroikuma.png`) and the
  monochrome notification glyph (`drawable/shiroikuma_notification.xml`). Upstream's
  `emacs_icon.*`, `emacs.png` and `emacs_wrench.png` stay in the tree, unreferenced.
- **Our name everywhere user-visible** (`java/res/values/shiroikuma_strings.xml`, upstream's
  `strings.xml` untouched): app label *白い熊 GNU Emacs*, the options activities *白い熊 GNU Emacs
  UI*, the service *白い熊 GNU Emacs service*, the Files/SAF root title *白い熊 GNU Emacs* with
  summary *白い熊 GNU Emacs home directory*, the notification channel *白い熊 GNU Emacs background
  service*. Upstream's copyright and attribution, code namespaces, log tags, intent actions and
  extras are untouched.
- **The 白い熊 GNU Emacs UI page** — a plain `Activity` with programmatic views, framework Java 7
  only (`--release 7`: anonymous classes, no lambdas, no AndroidX; SAF via `DocumentsContract`,
  dialogs via `android.app.AlertDialog`), house look (`ShiroikumaLook`: black ground, `#FFFF00`
  ink, dimmed yellow captions, red warnings; theme `ShiroikumaStyle` in
  `java/res/values/shiroikuma_style.xml`; bordered dialog background
  `drawable/shiroikuma_dialog_bg.xml`). Sections:
  - **Export / Import** — the *Export / Import…* entry row; *Export directory* (red *Not set — tap
    to choose a folder* until chosen; *Access lost with the install — tap to choose it again* when
    the SAF grant is gone); *Last export* (name, size and date of the newest backup in that
    directory, queried on resume on a background thread); *Automation export* switch (on by
    default); *Use authorization token?* switch (off by default) with the token row — copy to
    clipboard, *Regenerate* with a confirming dialog — shown while on.
  - **Emacs options** — the three stock rows re-implemented on the page: *Restart with `-Q`*,
    *Restart with `--debug-init`* (both via upstream's own `System.exit(0)` restart trick) and
    *Delete dump file* (removes `emacs-*.pdmp`, forgets `EmacsApplication.dumpFileName`, toasts
    *Dump file removed.* / *There is no dump file to remove.*). Upstream's
    `EmacsPreferencesActivity` and `res/xml/preferences.xml` stay compiled but unreferenced.
  - **Appearance** — *Black system bars* (default on: `ShiroikumaPrefs.applyWindowPrefs` paints the
    status and navigation bars black behind `EmacsActivity`) and *Keep screen on while Emacs is in
    front* (default off: `FLAG_KEEP_SCREEN_ON`); caption noting that fonts, colours, the cursor and
    the keyboard are Emacs's own.
  - **Reset** — *Reset this page* with a confirming dialog: clears the `shiroikuma_ui` and
    `shiroikuma_eximport` preferences only; the automation switch, the token and `~` are left alone.
- **Three ways into the page**: the *白い熊 GNU Emacs UI* launcher entry
  (`EmacsLauncherPreferencesActivity extends ShiroikumaUiActivity`, now enabled on every Android
  version rather than only before Nougat); Android Settings › App info › *App settings*
  (`android.intent.action.APPLICATION_PREFERENCES` on the page); and a static launcher shortcut on
  a long-press of the Emacs icon (`java/res/xml/shortcuts.xml`, `android.app.shortcuts` meta-data
  on `EmacsActivity`).
- **Preferences files**: `shiroikuma_ui` (exported: `black_bars`, `keep_screen_on`),
  `shiroikuma_eximport` (device-local: the export directory's SAF tree URI, the `pending_import`
  relaunch marker and its item list), `shiroikuma_automation` (device-local: `automation_enabled`,
  `automation_require_token`, a lazily generated 48-hex `automation_token`). All writes `commit()`.

#### Backup & automation

- **Export / Import panel** (`ExportImportPanel`, the family panel): a settable export directory
  (SAF tree picker, persisted grant), category checkboxes with *Select all*, pill buttons
  *Export* / *Import* / *Browse…* / *Close* / *Start Emacs*, progress lines (*Exporting…* /
  *Importing…*, `files n/N · size`), chain-closing result dialogs (*Export finished* with the
  written path, size and category count; *Import finished* with the per-category summary and the
  hint that Emacs reads the restored files on its next start; *Export failed* / *Import failed*
  with the reason), and refusals for a foreign zip (*Not a 白い熊 GNU Emacs backup.*) and an
  empty selection.
- **Backup engine** (`EmacsBackup`): one `shiroikuma-emacs_<yyyy-MM-dd_HH-mm-ss>.zip`, written as
  `<name>.part` and renamed on completion (the partial is deleted on any failure or cancel).
  Entries: `manifest.json` first (app id, version, format, categories), `settings.json` (the
  `shiroikuma_ui` preferences as type-tagged JSON), `data.home.tar`. Two top-level categories,
  both on by default: `settings` (*Settings*) and `data.home` (*Home directory (~/.emacs.d, init
  files, packages)*). DEFLATE at `BEST_SPEED`. `emacsRunning()` (`EmacsService.SERVICE != null`)
  guards the home restore.
- **In-tree tar engine** (`TarWriter` / `TarReader`): POSIX ustar with GNU `././@LongLink` records
  for long names and link targets, modes and mtimes from `Os.lstat`, symlinks kept as symlinks,
  sockets and devices skipped (and counted in the summary), `files/emacs-*.pdmp` excluded. The
  archive is `tar -C <dataDir> -cf - files`, restorable by hand with
  `unzip -p x.zip data.home.tar | tar -C /data/data/shiroikuma.emacs -x`.
- **Import while Emacs runs**: the page explains (*Emacs is running — the home directory cannot be
  restored under a running Emacs*), spools the zip, sets the `pending_import` marker, relaunches
  itself with `System.exit(0)`, restores in the fresh process (*Restoring…*, do not start Emacs) and
  then offers *Start Emacs*.
- **SAF helper** (`SafDir`): `usableDir` (re-checks the persisted grant), `createFile` (MIME
  `application/octet-stream` for the `.part`, so the provider does not append `.zip`), `rename`,
  `delete`, `stat`, `absolutePathOf` for the reply strings.
- **Sister-app backup-automation contract v2**, §1 broadcast door — `StateExportReceiver`
  (exported, no permission by design): `shiroikuma.emacs.action.EXPORT_STATE` (gated by
  `AutomationAuth`; `items` absent = the default categories, unknown item → `ERROR:unknown item
  <id>`; a `path` extra is honoured only with All-files access, otherwise exactly
  `ERROR:no-storage-access`; no `path` → the configured export directory, else
  `ERROR:no-directory`; mints a job and starts the foreground service, mapping a refused start to
  `ERROR:no-foreground-start` / `ERROR:cannot start export service: <Class>`),
  `shiroikuma.emacs.action.LIST_CATEGORIES` (answered in `onReceive`) and
  `shiroikuma.emacs.action.CANCEL_EXPORT` (silent). Replies are fresh broadcasts with `setPackage`
  and `FLAG_INCLUDE_STOPPED_PACKAGES`, `reply_id` echoed verbatim, `result` =
  `OK:<abs path>|<bytes>|<human>|<n> categories`; exactly one terminal reply per request.
- **§2a data door** — `AutomationProvider` (authority `shiroikuma.emacs.automation`, exported):
  caller verified by `AutomationCallers` (exact package name → UID cross-check → pinned SHA-256 of
  the signing certificate; callers `shiroikuma.oyokanri` and `shiroikuma.jiyusagyoban`), then the
  token gate. `describe` (header JSON from PackageManager plus the category enum — runs before
  `Application.onCreate`, never touches `EmacsNative`), `export` / `import` over a duplicated file
  descriptor (`OK:<job_id>`; `import` refuses `ERROR:Emacs is running; quit it (C-x C-c) or
  force-stop, then retry` when `data.home` is wanted under a running Emacs), `cancel`
  (`OK:cancelled`). Refusals are returned, never thrown.
- **`BackupService`** (`foregroundServiceType="dataSync"`, unexported, one job at a time,
  notification channel `shiroikuma_backup` — *白い熊 GNU Emacs backup* — with *Backing up for a
  sister app…* / *Restoring from a sister app…* / *Receiving the archive…*, a 15-minute partial
  wakelock): §1 writes the `.part` and renames on completion; §2a export streams into the
  descriptor through a counting stream (`OK:<bytes>|<human>|<n> categories`); §2a import spools to
  `getCacheDir()/automation-import-<job>.zip`, validates, merges, commits `shiroikuma_ui` and
  replies `OK:<n> categories restored; …`. `AutomationJobs` holds job ids and cancel flags;
  `AutomationAuth` the switch and token (`refuse (Context, token)`).
- **Progress broadcasts** (`AutomationProgress`, the one §3 sender): only with a `progress_action`
  and a `reply_package`; `reply_id` (+ `job_id` on the descriptor door), `app`, `item` = category
  id, numbers-first `text` (`区分 1/2 — Settings`, `ファイル n/N · x MB / y MB`), `current` / `total`,
  `unit`, `bytes` / `bytes_total`; at least 500 ms apart, the final line always sent, a heartbeat
  re-sending the last line every 20 s.
- **Manifest**: `<queries>` for the two callers, the receiver, the provider, the service, and the
  three capability integers `shiroikuma.automation.contract = 2`, `shiroikuma.automation.format =
  1`, `shiroikuma.automation.min_format = 1` as `<meta-data>` (readable by 応用管理 without
  waking the app).

#### Identity & packaging

- **`java/Makefile.in` fork block** (`# --- shiroikuma fork ---`): `FORK_APPLICATION_ID`
  (default `shiroikuma.emacs`; passed as aapt `--rename-manifest-package` to the two packaging
  invocations only, never to the one generating `R.java`, so `org.gnu.emacs.R` stays),
  `FORK_VERSION_NAME` / `FORK_VERSION_CODE` (aapt `--version-name` / `--version-code`
  `--replace-version`), `FORK_KEYSTORE` / `FORK_KEYSTORE_ALIAS` / `FORK_KEYSTORE_PASS` /
  `FORK_KEY_PASS` (jarsigner `-storepass:env`, apksigner `--ks-pass env:` — the passwords never
  appear on a command line). Every variable defaults to upstream's behaviour when unset.
  `JAVA_FILES` also globs `org/gnu/emacs/shiroikuma/`. `EmacsConfig` gains
  `APPLICATION_ID`, the installed id, for code that runs before any `Context` exists.
- **Installed-id patch list** — every runtime use of the package name follows the installed id,
  never the namespace: `EmacsApplication` (`getPackageName ()`), `EmacsNoninteractive`
  (`EmacsConfig.APPLICATION_ID`, no Context yet), `EmacsDesktopNotification`
  (`context.getPackageName ()` for `RemoteViews` / `setPackage`), `EmacsDocumentsProvider`
  (`buildChildDocumentsUri` authority; root title, summary and icon), `EmacsService`
  (`buildDocumentUri` authority, the `package:` All-files-access settings URI, channel name,
  notification title and small icon), `EmacsWindowManager` (full `getClassName ()` comparison
  against `EmacsMultitaskActivity.class.getName ()` — `getShortClassName ()` only abbreviates
  inside the manifest package). The DocumentsProvider authority in the manifest is
  `shiroikuma.emacs`. The three `org.gnu.emacs` strings that remain are names, not the package:
  the `org.gnu.emacs.DISMISSED` intent action, the `org.gnu.emacs.STARTUP_ARGUMENTS` extra and the
  `org.gnu.emacs.EmacsNoninteractive` class loaded by reflection.
- **One key for the whole `com.termux` family**: `keystore.properties` (gitignored; template
  `keystore.properties_sample`) points at the family keystore; `build-fork.sh` refuses to run
  without it. Upstream's tracked `java/emacs.keystore` stays as upstream has it but no longer
  signs.
- **Fork header prepended to the plain-text `README`** above upstream's text (what the fork
  changes, fork home and releases); `README.md` (this repo page) and `CHANGELOG.md` added.
  `CLAUDE.md` replaces upstream's `@AGENTS.md` pointer for the fork layer (upstream's `AGENTS.md`
  itself is left untouched); `.claude/skills/build-apk` and `.claude/skills/upstream-new-version`
  document the build and the proceed-gated upstream sync.
- **`.gitignore`**: `keystore.properties`, root `*.jks`, `emacs_deps/`, `.scratch/`,
  `fork.properties.bak`, `.claude/settings.local.json`, `java/org/gnu/emacs/shiroikuma/*.class`;
  `.claude/` un-ignored from upstream's leading `.*` rule so the agent docs are tracked.

#### Build pipeline

- **`build-fork.sh`** — the one reproducible entry point: JDK 11 (`/usr/lib/jvm/zulu11`, because
  `configure.ac` compiles Java with `--release 7`), SDK build-tools `37.0.0`,
  `platforms/android-37.1/android.jar`, NDK r27 (`27.3.13750724`, 16 KB page-size support),
  `aarch64-linux-android29-clang`; checks every toolchain file and host tool up front; reads
  `keystore.properties` and `fork.properties`; computes `versionName` / `versionCode` and refuses a
  `versionCode` at or below `LAST_BUILT_VERSION_CODE`; fetches the dependencies once into
  `emacs_deps/` (`admin/download-android-deps.sh 64`, run with bash since the `sh`-shebanged
  script uses `==`); runs `./autogen.sh autoconf` (never bare `./autogen.sh`, which would install
  upstream's `commit-msg` / `pre-commit` hooks); configures only when `config.status` is missing
  or `--reconfigure` is given; `make all -j$(nproc)` with the `FORK_*` variables; verifies the APK
  is one this run produced; prints the badging, the `sharedUserId` and the signing certificate;
  copies to `~/tmp/shiroikuma-emacs_<versionName>_arm64-v8a.apk` (never overwriting) and bumps
  `BUILD_NUMBER` + `LAST_BUILT_VERSION_CODE`. `--no-deliver` builds without the copy and the bump.
- **The sqlite3 patch**: `admin/download-android-deps.sh` clones AOSP sqlite but never applies the
  patch `java/INSTALL` (*PATCH FOR SQLITE3*) requires — without it `configure` finds the module,
  fails with `sqlite3.h file not found` and silently drops `--with-sqlite3`. `build-fork.sh` now
  adds `LOCAL_EXPORT_C_INCLUDES += $(LOCAL_PATH)` to `libsqlite_static_minimal` in
  `emacs_deps/sqlite/dist/Android.mk` and comments out `HAVE_POSIX_FALLOCATE` in `sqlite3.c`, so
  SQLite is really compiled in.
- **`fork.properties`**: `BUILD_NUMBER` (our per-build `N`, monotonic) and
  `LAST_BUILT_VERSION_CODE` (the floor the script enforces), with the versioning rules documented
  in the file.
- Measured on the 24-core build host: one-time deps download ≈ 13 min, `./configure` ≈ 2 min, the
  full `make` ≈ 6 min, warm no-op rebuild ≈ 35 s.

### Upstream GNU Emacs `master` up to `f0430371`

- The first fork release; upstream's own history up to this base is `etc/NEWS` and the
  `ChangeLog.*` files.
