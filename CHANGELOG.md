# Changelog

All notable changes to this project will be documented in this file.

The format is a modified version of [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).
- `Added` - for new features.
- `Changed ` - for changes in existing functionality.
- `Improved` - for enhancement or optimization in existing functionality.
- `Removed` - for now removed features.
- `Fixed` - for any bug fixes.
- `Other` - for technical stuff.

## [Unreleased]

## [v1.23.0] - 2027-01-01

### Added

- Kitsu start and finish dates now include the time.
- Data Saver can use a self-hosted Imagor server and offers image quality settings below 10%.

### Changed

- Migrating custom entry info now copies edited details as well as the cover.

### Improved

- Library search, History search, migration and the duplicate check also use the other titles a source gives. The
  duplicate check uses its tracker IDs too.
- Migration keeps the results of the searches that worked when one of them fails.
- Startup reads each private extension's manifest only once.
- Exporting the library writes the list in one go, reports when it fails and can replace an earlier export.
- A source that only changes its chapter links no longer loses reading progress, bookmarks and downloads.

### Fixed

- Reading offline keeps the original tracking dates. Starting on a later chapter and marking an entry Completed fill in
  missing dates without replacing dates you chose. Removing a date on MyAnimeList clears it in the app too.
- Expected updates and tracker dates keep their calendar day across time zones. Tomorrow's releases no longer show as due today.
- Changing the device clock no longer changes reading time or delays the app lock.
- Local EPUBs use the publication date when the book gives a date without a time or a timestamp in UTC.
- Replacing an export or image no longer leaves the end of the old file behind. Reopening the app keeps the day's log.
- MangaDex chapters without a group show the uploader when available.
- Restoring a backup keeps the date added when an entry is already on the device.
- Sync includes entries added directly to the library and repairs old refresh times that could override a library change.
- Merged entries sync with their sources and load covers using the source that supplied the details.
- Data Saver keeps image URLs with query parameters intact and respects the JPEG and greyscale settings.
- Expired ExHentai cookies no longer look like an empty favorites list. Syncing duplicate gallery versions keeps
  the category on the retained entry and carries over bookmarks and reading progress.
- Sites opened in WebView no longer see a phone when a source, or the default user agent setting, asks for a computer or
  a tablet.
- Cloudflare: sources and WebView now connect from the same address, so a solved check keeps working. Redirected
  sites are solved where they lead, and a source that asks for a computer's browser retries as a phone when refused.
- Requests to one site no longer wait on each other forever while a Cloudflare check is open.
- Discord Rich Presence reconnects after losing the connection, stops with a message when Discord refuses the login,
  keeps showing the chapter being read after turning the screen, and hides entries from 18+ sources. Removing the
  account in use switches to another saved one.
- Discord logins are stored as private settings, left out of backups and sync unless private settings are included.
- Choosing a cover or a backup file still works when Android closes the app behind the file picker.
- An extension install left unanswered, for example by going to the home screen, no longer blocks the ones after it.
- Resuming from History skips chapters hidden by the entry's filters.
- Merged entries count unread chapters as their chapter list shows them: without duplicates and without the
  scanlators excluded there.
- Incognito for an extension now covers merged entries that use it.
- Long strip no longer marks the previous chapter as read just after opening a chapter.
- Splitting tall images works for AVIF and JPEG XL pages.
- Chapters with the same number in different volumes are no longer taken for duplicates, in the reader, in merged
  entries, when marking duplicates as read, in automatic downloads and in migration.
- Chapter 1.10 is no longer taken for chapter 1.1, and sorts after 1.9.
- A tracker request that ends after an entry was removed or switched to another one no longer brings the old one back
  or sends its chapter to the new one. Changing the progress or status drops an older chapter still waiting to be sent.
- An extension install with the legacy installer no longer stays on Installing when its prompt closes without an answer.
- Installing an extension no longer crashes the app when the device is too busy to start the install in time.
- "Retry all" in the reader's E-Hentai tools no longer crashes the app.
- Refreshing only the chapters keeps the source's choice to skip an entry in library updates.
- Tapping the title of a tracked entry opens the search again instead of picking the entry the source names.
- AniList entries can be added from the ID a source gives, and one that is private on your list stays private.
- The default reader shows the error and Retry when a page fails to load just as it's opened, instead of crashing.

### Other

- Updated the image decoder and its libraries. JPEG XL images use a new decoder.

## [v1.22.0] - 2026-12-18
### Added
- Browse settings: the highest content rating extensions may show, for extensions that support it. Raising it asks
  to unlock the app.
- Chapter thumbnails, turned on per entry in the chapter settings' Display tab: the chapter's own picture when its
  source gives one, the cover otherwise.
- The statuses Dropped and Upcoming, for sources that give them.
- An entry without a reading mode of its own opens in the one its source suggests, before the default reading mode
  and the automatic long strip guess.
- Chapters a source marks as locked show a lock and aren't downloaded, until the source unlocks them.
- The entry screen shows what newer extensions tell about a title: its rating, banner, alternative titles, content
  rating, languages, views, links and more. Chapters show their volume, language and note.
- Tracking links an entry straight away when its source knows the tracker's id, on AniList, MyAnimeList, MangaUpdates,
  Kitsu, Shikimori and Bangumi.
- Suggestions use the related titles newer extensions give.
- Reader setting "Play chapter music", for sources whose chapters have music. Off by default; downloaded chapters play
  none.
- Custom reader shaders can read a page's minimum, maximum and average colour, for filters such as auto levels.

### Fixed
- The splash screen shows the logo on its own again; the ringed icon was clipped into a polygon on some phones and
  to a thin sliver on others.
- The entry screen's cover-based theme follows the cover as soon as it loads, and wide covers get their wide layout.
  Covers of Local source entries colour the theme too.
- Google Drive sync could miss the file it had uploaded and keep adding new ones, or upload over other devices'
  changes when looking it up failed.
- Library entries restored from old backups were left out of sync.
- A library search that hides the open category returns to it once the search is cleared.
- The update errors notification goes away once every failed title has updated.
- Editing a Local source entry's artist or genres could bring the old ones back on the next refresh.

## [v1.21.0] - 2026-12-17
### Changed
- The library update's "skip completed" restriction also skips cancelled entries.

### Improved
- What's new, What's coming and the update screen open and scroll smoothly however long the release notes are.
- Global search over hundreds of sources no longer pins the CPU or freezes: results are added in batches, sorted once
  per batch, instead of re-sorting the whole list for every source on every IO thread.
- Tablet sheets fade out before closing and fit screens narrower than their usual width.

### Fixed
- The ring around the app icon and splash screen is a true circle; its traced outline had flat spots and a corner.
- A global search over many sources could hang browsing, searching and covers across the app until a restart: a burst
  of database transactions took every IO thread.
- Starting a new global search while the previous one's results were still arriving could mix old results in.
- A global search started right after the app opened found nothing, and could reset the Pinned filter to All.
- Theme, dark mode, pure black and custom colour changes, including those from a restored backup, apply at once
  instead of after a restart.
- Restoring a backup could fail just after it started, and its progress could jump back, when steps finished together.
- Shikimori: logging in failed since Shikimori stopped sending the token's creation time.
- MangaUpdates: an entry added to the wish list showed chapter 1 as read.
- A Cloudflare challenge that failed on an outdated WebView could crash instead of suggesting a WebView update.
- Long text in category names, text settings, source filters and the extra migration search didn't scroll with the
  cursor.
- The cleared-cache, database-entry and new-chapter counts use singular forms where they apply.
- The CBZ password field's eye icon showed the current state instead of what a tap does.
- A setting slider over a single value crashed.
- An extension that throws an internal error (instead of a network one) shows as failed in browse, feeds, global
  search, migration and the entry screen instead of crashing the app.
- An extension cancelling its own request silently stopped a download, merge or migration; it now fails that item.
- Switching the global search source filter while results were arriving dropped the ones still queued.
- What's new from the just-updated dialog never opened if the screen rotated or the theme changed while it loaded.
- An uninstalled MangaDex, NHentai or other delegated extension kept counting as installed until a restart.
- Two pages with the same image could fail to open in the reader ("file not found") when downloaded at once, and a
  page evicted from the chapter cache as it opened in the long strip reader now loads again by itself.
- Local source: Order by date sorted by title.
- Restoring a backup lost when entries were added to the library, which sync relies on.
- Saving a combined double page ignored "Save pages into separate folders".
- A chapter downloaded for a source sharing its folder with another (an obsolete copy of the same extension) only
  showed as downloaded after a restart.
- A long status or source name pushed the entry header's row off screen.
- Closing a WebView left its other open windows running.
- Opening an entry from the duplicates sheet left the sheet open over it.
- The page previews row was fetched even when its row count was set to 0.
- E-Hentai favourites sync and recommendation search could stop when the screen turned off: they never actually held
  their wake lock.

### Removed
- Mullvad DNS over HTTPS, which Mullvad shut down; anyone using it goes back to no DNS over HTTPS.

## [v1.20.0] - 2026-12-07
### Added
- GPU reader shaders can take parameters, shown as switches and choices under each sampler in the GPU reader settings.
- Extension stores show their own icon when their index names one.

### Improved
- Backups are created several times faster for large libraries: the chapters, categories, tracking and history
  of 500 entries at a time come from one query each, instead of a query per entry and kind.
- A cancelled page download stops reading its response at once instead of finishing it in the background.
- The default user agent and WebView client hints follow the installed WebView's Chrome version, so sites see the
  same browser in both; third-party cookies are allowed in WebView, which some login flows need.
- Kitsu: requests keep to Kitsu's rate limit instead of running into Cloudflare challenges.

### Fixed
- Opening a link, file or setting no installed app can handle showed a crash; it now says no app was found.
- Lists that hold rows with the same title (extensions, history, upcoming, downloads, tracker search, saved searches)
  could crash or drop rows.
- Saving a track after reading threw away changes the tracker had made to it.
- Saving a cover with nothing to save said it was saved.
- The extension language filter showed nothing when it failed to load; it now shows the error.
- Up from a reader opened from a notification or shortcut closed the app instead of opening the entry.
- Sources that implement Source directly moved their downloads on every launch and were missing from the language
  filter and migration.
- E-Hentai: refreshing an entry outside library updates didn't refresh its details.
- Delegated sources (MangaDex, NHentai, Pururin, 8Muses, LANraragi) refetched details and chapters they don't parse
  themselves from the extension one call at a time; they now take them from its combined update.
- Local source: one unreadable archive stopped the whole chapter list and the ComicInfo copy, and left archives open.
- The migrate action showed on merged entries.
- Rows of a source's home screen vanished when fast scrolling.
- MdList: a MangaDex source that was missing stayed missing until a restart.
- Refreshing the library under a category filter updated only the Default category.
- Preview builds whose tag is not a build number failed the update check.
- Online pages could be loaded by two reader threads at once.
- Sheets with a text field were covered by the keyboard.
- The reader's cutout setting did nothing without fullscreen.
- Long strip didn't mark the last page read when a page-turn jump skipped past it.
- A source's home rows said "No results found" when loading failed; they now say why (a Cloudflare challenge, no
  connection).
- MangaDex: the Latest tab failed with extensions built on the current extension library, the extension's own
  preferences and languages were read from a stale copy, and followed and similar titles ignored the title setting.
- 8Muses: entries stopped loading after the site moved from /comics to /porn.
- LANraragi: tankoubon entries didn't load.
- Komga tracking failed when the Komga source used an API key, after the server's address changed, and on merged
  entries.
- Kavita tracking crashed when a Kavita source was missing, and a server whose login failed once stayed logged out
  until a restart.
- Delegated sources and the Komga, Kavita and Suwayomi trackers didn't recognise extensions whose class names are
  obfuscated; they now match sources by id.
- Pururin sources other than the English one weren't handled as Pururin.
- Related titles were missing for extensions whose code is minified.
- Two backups made within the same minute got the same name, and the second one no longer opened with the app.
- Settings search showed breadcrumbs reversed in right-to-left languages.
- A downloaded app update stayed in the cache after it was installed.

### Changed
- The splash screen shows each build's launcher icon (red for release, yellow for debug, purple for preview) instead
  of the plain logo in every build.

### Other
- webgpuviewer 5.1.0.

## [v1.19.0] - 2026-11-28
### Added
- Custom smart-update intervals, and the library filter for them, in release builds.
- A warning when a saved extension repo now points to a repo signed by a different key, which is no longer updated
  until it is removed and added again.
- Confirmation before resetting the info of selected library entries.

### Improved
- MangaDex: logins renew on their own with a long-lived refresh token instead of asking to log in again in the
  browser, and a rejected login is announced with a notification.
- Requests queued behind a failed Cloudflare challenge fail at once instead of each opening its own WebView.

### Fixed
- MangaDex: requests were answered with a bot challenge, because MangaDex now challenges a browser User-Agent.
- MangaDex and MyAnimeList: logging in failed when Android stopped the app while the browser was open.
- MangaDex: syncing follows downloaded every cover again, dropped the covers of new entries and logged a no-chapters
  error for each; Similar titles failed when similarmanga had no data for an entry.
- Resuming from History, and download ahead, started from the first chapter when chapter filters hid the last read
  one or it was gone; double-tapping the History tab could resume an entry hidden by the search or filters.
- Download ahead didn't queue anything for entries that are not merged.
- Extensions showed as obsolete when their repo failed to load, and a repo saved without a key listed nothing until
  its first refresh.
- Global search and migration search hid one of two sources sharing a name and language.
- Sync restored chapters, tracking, history, edited info and private settings even when the sync settings left them
  out, undid library additions and removals made on the other device, and rolled back notes and memo.
- Chapters sent to trackers twice when the last page was reached twice in a row.
- Updates could replace an entry's source cover URL with its custom cover.
- Sources sharing a download folder lost their link to it after a restart.
- Migration: migrating an entry onto itself deleted its downloads, failed migrations were silent, the Migrate tab
  could load forever, and its obsolete filter and descending sort were wrong.
- An app lock time range crossing midnight never locked the app.
- Browse > Sources crashed on a source category named "lastused", and a source feed row whose saved search was gone
  crashed the feed; a 21st feed row could be added.
- Select inverse in bulk favourites could keep a changed entry selected; long-press range selection could go out of
  bounds after the list changed.
- Merged recommendations crashed when the screen was restored.
- Editing a local entry's info with the status left on Default cleared its status; reset custom info came back after
  a restart.
- The auto webtoon toast showed with "Show reading mode" off.
- The chapter navigator and the E-Hentai utilities sat under a side navigation bar or cutout in landscape.
- Closing a chapter selection flashed the remove-bookmark button.
- WebView: JavaScript dialogs of a page could pop up after its screen closed, header names were matched
  case-sensitively and a source URL with upper-case letters lost its headers.
- Startup crash on Android TV devices without Chrome.
- Cover colours: a cover was copied into memory even when its colours were known, and the colour map wasn't
  thread-safe.

## [v1.18.0] - 2026-11-07
### Added
- An "All" download option, on the entry page and for library selections, that queues every chapter not yet
  downloaded, read or not.
- Extensions are found on ROMs that hide the list of installed apps behind an extra permission (such as Honor's
  MagicOS): the app asks for it.
- WebGPU reader: a choice of upscaler and downscaler, either of which can be a user shader, and settings for a
  shader's parameters.
- WebGPU reader: "Crop instead of zoom", which cuts pages to their content and fits them again when crop borders are
  on.
- WebGPU reader: "Disable tiles", and "Show all tiles together" to swap a page's high quality tiles in at once.

### Changed
- Edit info, merge settings, the recommendation search sheet, the download queue, the source details panels
  (E-Hentai, MangaDex, nhentai and others) and the reader's failed-page view are redrawn in Material 3, matching the
  rest of the app.
- Merge settings explain what each duplicate-chapter mode does, and edit info shows the entry's cover, which can be
  changed or reset there.

### Improved
- WebGPU reader: high quality tiles start sooner and are reused while they redraw instead of blanking, and resizing
  runs on the GPU sampler.

### Fixed
- Reader: the status and navigation bar icons were white over a white page background in dark mode.
- Reset info on a local source entry didn't clear its author, artist, description or status.
- The library update could stay at 0% forever when it couldn't start as a foreground job (seen on Android 8).
- Applying source filters after clearing the search field searched the previous query again.
- A store refresh could replace a saved store with a different store, listing its extensions under the wrong store,
  and re-enabled a disabled store whose address had moved.
- An extension update signed by a different key now stops with a message instead of failing to install.
- A cover that the device's image decoder failed on could crash the app while reading its colours.

### Other
- The remaining XML screens, the reader included, moved to Jetpack Compose; the FlexibleAdapter and rating bar
  libraries are gone.
- webgpuviewer 5.0.0.

## [v1.17.0] - 2026-10-31
### Changed
- Pages and covers decode with the same image decoder Mihon uses, which makes the app about 12 MB smaller.

### Improved
- AVIF pages decode faster (HDR AVIF in about half the time), and a progressive JPEG shows the whole page,
  blurry, while it downloads.
- Standard reader: very tall pages scale down smoothly instead of with jagged edges.
- WebGPU reader: very large pages finish loading sooner (mipmap uploads no longer wait out a frame per chunk), and
  strip flings are timed from the finger lift.
- The browse feed refreshes once each time the browse tab is opened, not on every navigation back to it.
- Downloaded CBZ archives store their pages in reading order.

### Fixed
- WebGPU reader: a tap could turn the page after a cancelled press, and double tap zoom in the long strip could pass
  its limit.
- Read downloads of entries in no category were deleted even with the Default category excluded from deletion.
- A failed extension update could leave the extension uninstalled.
- Tab badges disappeared when the tab label was too long.
- Kavita tracking failed to match series with a fractional rating.
- An exclusion search in the library (`-word`) hid every local source entry.
- Standard reader: HDR pages (PQ/HLG AVIF) showed as stripes.

### Other
- webgpuviewer 4.0.1, imagedecoder 18.

## [v1.16.0] - 2026-10-24
### Added
- WebGPU reader: user shaders (WGSL, in mpv's user shader format) as image filters, run once per image, or tile
  filters, run per high quality tile, each list reorderable in WebGPU settings.
- WebGPU reader: a switch to turn off double tap gestures, so a tap acts the moment it lifts.
- A setting under Advanced to keep credentials out of logged request headers (on by default).

### Improved
- Library updates start with the sources that hold the most entries.

### Fixed
- Removing an entry from the library reloaded its cover everywhere it was shown.
- Set as cover on the second page of a double page spread set the first page.
- With the feed tab hidden, opening extensions from a notification opened Migrate.
- Rotate wide pages to fit did nothing unless dual page split was also on.
- Toggling dual page split in double page mode skipped every second page.
- Leaving a source's listing while a page loaded could show it as failed.
- Clearing search tags deleted the saved titles instead.
- The next chapter to read for a merged entry was looked up in the merge entry itself, which has none.
- Backups could hold an entry twice.
- The tracking sheet closed on an outside tap or back while on its search screen.
- Sources with a metadata panel showed an empty description above it.
- Grouping the library by tracking status left Kavita and Suwayomi entries ungrouped.

## [v1.15.0] - 2026-10-19
### Added
- Game controller support in the reader: the bumpers turn pages, X/Y, the triggers and the right stick zoom, the
  left stick pans a zoomed page (and scrolls a long strip), Start opens the menu, Select the chapter list, and B closes
  the menu before leaving. With the menu open, the D-pad moves between its buttons and A presses them.
- On Android 16 a library update shows as a Live Update, with its progress in the status bar and on the lock screen.

### Fixed
- A library update that found new chapters for many entries could freeze the app while it posted their notifications.
- The in-app WebView sent a source's request headers to every site a page loaded, not only the source.
- Downloads were not found for a source sharing its name with another installed or uninstalled source.
- WebDAV sync did not notice when the server rejected an upload.

## [v1.14.0] - 2026-10-15
### Added
- Extensions that fail to load are listed under Installed with the reason, and can be updated from their store,
  which is often what makes them load again.

### Improved
- Chapter numbers are recognized from the whole chapter list: a number every chapter name shares (like a group
  number) is no longer taken as the chapter number, volumes and seasons are no longer read as chapter numbers, and
  chapters without a number are numbered from the chapters around them.
- Starting a download right away no longer reads the database on the main thread.

### Fixed
- Downloading new chapters after a refresh cleared the chapters selected on the entry screen.
- An entry with a blank title was listed as a duplicate of every library entry.
- A download stopped just after it finished was downloaded again, leaving a second copy next to it.
- Entries added to the library without being opened never got their details from a library update, and were
  marked as having them.
- The downloads index could be left half written if the app was killed while saving it.
- Delete after read left the downloads of duplicate chapters marked read along with an older chapter.
- Kitsu and Shikimori could refresh an expired login twice when several requests found it expired at once.
- A chapter refresh that failed partway could leave the chapter list half updated.
- Opening a link to a chapter the app had not loaded yet could fail to find the chapter.
- Restoring a backup that listed a chapter twice could lose its read, bookmark or progress state.
- Chapter numbers could be misread with the device set to a language that writes decimals with a comma, and a chapter
  name holding "#" could crash number recognition.
- Sites that put a Cloudflare challenge on a request other than a page load (like a search) were never solved.
- A source filter or setting whose saved choice no longer exists crashed the screen.
- Installing several extensions at once could drop some installs, and a device with no install confirmation screen
  crashed instead of failing the install.
- Updates were offered from a store signed with a different key than the installed extension, which cannot replace it.
- An extension store removed while the stores were refreshing came back.
- Some Samsung devices on Android 9 to 11 crashed at startup.
- On tablets, the empty area beside the chapter selection actions blocked taps.
- Local entries whose folder name holds special characters showed no cover.
- With "mark duplicate chapters read" on, new chapters of a merged entry ignored chapters read in its other entries.
- In the paged reader, a wide page split near a chapter boundary could be inserted into the wrong chapter.
- The chapter transition page was shown even with "always show chapter transition" off.
- Zooming in the long strip with side padding could not pan to the page edges.
- Tapping the long strip as the reader closed could crash.
- MangaDex chapters hosted on Omoi (formerly Azuki), MANGA Plus, NamiComi, K Manga and Manga UP! failed to load.
- Shikimori stopped working after the site moved to shikimori.io.
- Pages of a chapter being downloaded could show up in gallery apps.
- Chapter count badges on library covers were cut off at larger font sizes.
- Deleting a category used in the Updates filter left the filter active with nothing to uncheck.

## [v1.13.0] - 2026-10-09
### Improved
- Lists showing the same cover on several rows, like Updates, load it once instead of once per row.
- Download progress no longer polls every queued chapter while waiting for its page list.
- Settings search also finds settings by the heading of the group they are in.

### Fixed
- A fresh install no longer opens the "what's new" dialog as if it had just been updated.
- Under the high quality renderer, every page of a CBZ or other archive failed to load in the paged modes
  (since v1.11.0).
- Under the high quality renderer, closing the reader after a page failed to load kept the reader in memory.
- Restoring a backup lost the names of sources that are not installed, so later backups and the restore warning
  showed them by number.
- A damaged compiled copy of the app could make it crash on every launch until the next update (before Android 17).
- Selecting a range in the library crashed when the last selected entry was in another category.
- Restoring the app after it was closed in the background could crash with "Key ... was used multiple times".
- Adding a tracker to an entry with reading history could set the start date a day off, depending on the timezone.

## [v1.12.0] - 2026-10-05
### Added
- Sponsor button on the More screen, linking to Ko-fi.

### Improved
- Animated pages under the high quality renderer hold two frames in GPU memory however long the animation is,
  decoding each frame as it comes due, and pause while off screen.
- Border cropping now works in the long strip modes under the high quality renderer: each page is cut to its
  content and the next one follows straight after.

### Fixed
- Under the high quality renderer, transition animation, cutout handling, double tap and pinch zoom, the long strip
  width, the zoom out lock and the page gap only took effect after a reader setting was changed (since v1.11.1).
- Long strip modes under the high quality renderer read the paged reader's border crop, tap navigation and tap
  inversion settings instead of their own.
- In a right-to-left book under the high quality renderer, auto scroll and Ctrl+arrow keys went backwards.
- Under the high quality renderer, a page could be dropped from the cache as it was created and shown blank.
- Opening a chapter from a notification or link failed when the scanlator filter hid it.
- "Skip duplicate chapters" merged every chapter without a number, such as one-shots in a merged entry, into one.
- Restoring a backup counted reading time more than once for a chapter listed twice, and overlapping reader saves
  could count a session twice.
- Restoring a backup over an existing track paired the backup's remote entry with the stored one's title and link.
- Global search and recommendations could drop a source's results when several finished at once.
- Entries tracked with a tracker that sets no remote id were all marked as duplicates of each other.
- Tapping around the buttons in tracker search changed the selected result.
- The chapter header showed a missing chapter count with missing chapter indicators hidden.
- Download error notifications kept the first one's time and the previous warning's text.
- The webtoon reader left a gap after zooming in a resized window.
- An entry's categories and the updates list could come back out of order.
- Refreshing the download index right as the app started could skip the rescan and keep the stale index.

## [v1.11.1] - 2026-09-26
### Improved
- Opening the reader with the high quality renderer no longer decodes its first pages twice. Each reader setting's
  saved value counted as a change the moment the reader opened, which threw away the pages already decoding and
  started them again.

## [v1.11.0] - 2026-09-26
### Improved
- The high quality renderer shows a page from the top as soon as its first rows are in, instead of waiting for the
  whole image. A page still downloading fills in as the rest arrives, and one already downloaded starts showing
  about ten times sooner: on a long strip the first rows appear in around 40 ms where the whole page took about
  400 ms. JPEG, PNG and still WebP pages do this. It is off while border cropping is on, since the crop needs the
  whole page and would otherwise move it after it appears.
- Long strip pages under the high quality renderer are complete in about half the time, and appear before their
  smaller zoomed-out versions are built.
- Animated pages too large to keep in memory now play every frame, decoding each as it comes due. They used to
  loop over only the frames that fit.

### Other
- webgpuviewer 1.5.0, with fixes for GPU objects that leaked or were freed while a frame could still use them.
- The image decoder is now this fork's build of imagedecoder (1.0.0), which adds the decoding above.

## [v1.10.0] - 2026-09-24
### Added
- MangaDex chapters hosted on K Manga and Manga UP! open in the reader. (komikku-app/komikku#1838)

### Fixed
- MangaDex chapters hosted on Omoi (formerly Azuki), MANGA Plus and NamiComi open again. Each of those sites had
  changed how it serves pages. (komikku-app/komikku#1838)
- The Updates tab shows new chapters from every source of a merged entry. The list kept one source of each merge,
  picked arbitrarily, so chapters from the others never appeared there even though they were fetched and listed on
  the entry. (komikku-app/komikku#1686)
- Syncing no longer restores the whole library again and again when nothing changed. Entries were matched by title
  and author as well as source and address, a synced entry's original title was never saved, and a chapter whose
  state matched but whose version was newer was skipped, so each device kept finding the other's library changed.
  A sync also restored every kind of data whatever the sync settings said. (komikku-app/komikku#1640)
- Syncing a large library no longer runs out of memory while uploading, and when memory does run out the sync says
  so instead of staying on "running". (komikku-app/komikku#1875)
- Covers downloaded without a disk cache no longer come out partly drawn. The cover colours were read from the same
  download the image was being decoded from, and each reader took part of it. (komikku-app/komikku#1627)
- The updates and lock screen widgets no longer fail when they have only text to show (no recent updates, or the
  app locked). (komikku-app/komikku#1871)
- LANraragi entries open again with servers from 0.9.80, which send a field in a different type. The field is no
  longer read at all, so older servers keep working too. (komikku-app/komikku#1802)
- Scrolling through a source no longer leaves every entry it passed watching the database for the rest of the
  visit, and an entry's page no longer risks loading its page previews twice when it opens.
  (komikku-app/komikku#1819)

## [v1.9.1] - 2026-09-24
### Fixed
- E-Hentai galleries longer than one page of thumbnails no longer open with their pages repeated. Galleries are
  stored with `?nw=always`, which E-Hentai answers with a redirect that drops the page number, so every page of
  thumbnails after the first came back as the first, and the real ones were then added after them. A 171 page
  gallery opened with 331.
- The high quality renderer no longer zooms into wide pages when the scale type asked them to fit. Landscape zoom
  fills the screen with half a wide page, which follows from a scale type that was showing the whole page, but it
  was being applied whatever the scale type said, so fit width drew a spread at twice the width with its edges off
  screen. The standard viewer has always kept it to the scale types the setting is offered for, and the setting is
  greyed out under the others, so a toggle left on from earlier could not even be turned off again.
- A chapter downloaded with "Split tall images" no longer stays in error for good when the app is closed part way
  through splitting a page. The original page is deleted only once its parts are written, so an interrupted split
  leaves both behind, and the next attempt took any file starting with the page's number as proof the page was
  already split. The leftover original then counted as an extra page and every retry failed the same way. In a
  chapter of a thousand pages or more the same lookup could also pick another page's file. (mihonapp/mihon#3990)
- Library search from a source name's long press menu finds that source's entries. It searched for the name as
  shown, which can carry the source's language, and no entry's source matched it. (mihonapp/mihon#4002)

### Improved
- Drawing the library no longer checks the filesystem once per cover on screen. Every cover asked whether its
  entry had a custom cover, and that question went to disk each time, on the thread doing the drawing. The answer
  is now remembered until the entry's cover changes.

## [v1.9.0] - 2026-09-20
### Added
- Each tracker in settings shows the account it is signed in as, under the tracker's name, so an
  account can be told apart from the tracker it belongs to without opening it.
- A tracker's settings row has a refresh button that fetches the account's current profile. The name
  shown is the one read when you signed in, so a rename on the tracker's side never reached the app,
  and signing out and back in was the only way to update it. Trackers that sign in through a source
  do not show the button.

### Improved
- Opening the app no longer walks the whole downloads folder when the cached index on disk would
  have answered. The index is read in the background, but the first screen asking whether a chapter
  is downloaded did not wait for it and started a full scan of every source, series and chapter
  folder anyway. On a large downloads folder on slow storage that scan is the app's heaviest piece
  of startup work, and it was being done for nothing. A scan that had already finished could also be
  replaced afterwards by the older index it raced.
- A source that cannot list related manga is asked once instead of once for every manga opened. Any
  source with a popular listing counts as one that can, and plenty of them answer that request by
  refusing outright, so opening a manga spent a request learning the same refusal again and wrote an
  error to the log each time. On a site that rate limits, those were requests the reader needed.

### Fixed
- Leaving a manga page while its related manga are still being fetched no longer counts as a failure.
  The cancellation was caught and logged as an error for every search keyword in flight, and could
  have put an error message on screen on the way out.
- Switches in settings now tell a screen reader whether they are on or off. Each switch row was
  announced as a plain button, because the switch drawn in it takes no input of its own and the row
  never said which state it showed.

## [v1.8.0] - 2026-09-16
### Fixed
- Opening a very large E-Hentai gallery no longer kills the app. The page list was built by
  following the gallery's "next" link one page at a time, and each hop nested inside the one before
  it, so a gallery spread over enough pages ran the stack out and the process died with no crash
  dialog and nothing in the log to explain it. A 3803 page gallery now opens instead of taking the
  app down with it.
- Restoring a backup opens the system file picker directly instead of first asking which app to pick
  the file with. A file handed back through that other app could come without permission to read
  it, and the restore then called a good backup invalid. The app also asks to keep its permission
  for the picked file, so the restore, which carries on in the background, can still read it.
- Shizuku can be picked as the extension installer when it is provided by Sui. The app only looked
  for something the Shizuku app itself declares, and Sui runs without that app, so choosing Shizuku
  always said to install and start it even though Sui was running and answering.

### Improved
- E-Hentai chapters open faster, and the wait no longer grows with how long the gallery is. Every
  page of thumbnails used to be fetched in turn, one round trip after another, before the reader
  could draw page one, so a thousand page gallery waited out about fifty of them back to back. The
  gallery says up front how many pages it has, so they are fetched together now, a few at a time so
  it is not hammered.
- Chapter transitions, failed pages and loading pages in the high quality reader look the way the
  standard viewers show them. They were drawn out of plain rectangles and text: a transition was a
  few centred lines, a failed page's retry button a flat grey box, and a loading page a dot filling
  up. They now show the same chapter card with its downloaded marks and missing chapter warnings, the
  same Material buttons, and the same spinning progress indicator, through every page turn animation
  and in the long strip.
- Buttons on the high quality reader's pages respond like buttons. Pressing one showed nothing, and a
  tap only counted once the double tap window had passed. They now ripple the moment they are touched
  and act as the finger lifts, and a drag that starts on one still turns or scrolls the page.

### Removed
- The Enhanced (ArtCNN) upscaling option in the high quality reader. The renderer's own author
  recommends against it for manga: it looks worse at high zoom, and it was only ever added to try out
  compute shaders. It also cost enough GPU time to make zooming stutter on slower devices. Every
  reader now uses Catmull-Rom, the option the setting called Standard, which the renderer's author
  recommends for the pixel density of a phone screen. With one choice left, the setting is gone too.

### Added
- A failed page in the high quality reader offers Open in WebView, as the standard viewers do.
- The high quality reader's chapter transition shows the chapter being turned to loading, or why it
  failed along with a retry button, as the standard viewers do.
- Local source chapters take their date from the Year, Month and Day in their ComicInfo.xml, instead
  of only from when the file was last modified. Downloaded chapters write their upload date there
  too, so moving downloads into the local source keeps their dates. A year is enough; a missing
  month or day counts as the first, and a date that does not exist is ignored.

## [v1.7.4] - 2026-09-15
### Fixed
- Auto scroll works in the high quality reader. It only ever recognised the two older viewers, so
  turning it on with the high quality renderer did nothing at all - no scroll, no page turn, no
  hint that the setting had been ignored. It now turns a page in the paged modes and scrolls a
  screen in the continuous ones, the same distance the older viewers cover per interval.
- The vertical seekbar shows in the high quality reader's vertical and continuous modes. It was
  offered to the two older viewers only, so turning it on left the bar along the bottom.
- Saving and sharing a two page spread works in the high quality reader. The page actions dialog
  offers both pages there, but the save and share behind them recognised only the standard paged
  viewer and quietly did nothing.
- Boosting a page on an E-Hentai style source works in the high quality reader. It could not tell
  which page you were on there, so boosting always answered that the page was invalid, and retrying
  a chapter never pushed the page you were actually looking at to the front of the queue.
- The page layout button in the reader's bottom bar works in the high quality reader. The button is
  shown by default and drove the standard viewer's layout only, so under the renderer it sat there
  doing nothing; it now turns the renderer's own dual page view on and off.
- A wide page carrying HDR gain map data can be turned to fit in the high quality reader. The gain
  map is a second image that has to turn with the page it belongs to, so rather than risk the two
  falling out of step the reader left such a page flat; both turn together now.
- The Brazilian Portuguese E-Hentai source no longer disappears when ExHentai is turned on. Its
  source id was repeated in the ExHentai list, so enabling ExHentai registered an ExHentai source
  over the top of it and left you with one source where there should be two.
- A page that will not load on E-Hentai now moves to another image server by itself. E-Hentai hands
  out a server per request and some of them answer slowly or not at all, which spent the whole
  timeout and then left a broken page for you to retry by hand. The gallery page's own link to a
  different server is followed instead.
- E-Hentai no longer writes your session cookies into the log on every single request.
- An animated page can no longer exhaust a device's graphics memory in the high quality reader.
  Every frame is held as a full size texture with no smaller version behind it, so one large page
  with many frames could ask for hundreds of megabytes at once. The animation now runs over as many
  frames as the device can hold.

### Improved
- Gallery previews on E-Hentai cost a fraction of what they did. Every preview on a page is a
  window into one shared sprite sheet, and each of them downloaded and fully decoded that entire
  sheet again - twenty times over for a page of twenty thumbnails. The sheet is now fetched and
  decoded once and only the crop is done per preview.
- The high quality reader decodes several pages at once. One worker took every page in turn, so
  each page waited out the whole of the page before it - that page's upload included, which happens
  on the renderer's own thread and left the decode threads idle meanwhile. Pages arrive sooner when
  moving quickly through a chapter.
- The high quality reader sizes its tile cache to the device instead of to fixed limits. It kept a
  screen and a half of tiles between a fixed 16 and 64 MB whatever it was running on; it now keeps
  more of the page around the viewport on a device with memory to spare and less on one without,
  and it never asks for a texture larger than the device will actually allocate.

### Added
- Smart scale on wide screens for the high quality reader's long strip modes. The setting existed
  for the standard long strip viewer only, so a strip under the renderer stretched across the whole
  width of a wide screen however tall the page was. It caps the strip to the chosen aspect ratio,
  and unlike the standard viewer it also re-measures when you rotate the device rather than only
  when the setting changes.

## [v1.7.3] - 2026-09-14
### Fixed
- Zooming and panning in the high quality reader no longer stutters with the Enhanced (ArtCNN)
  upscaler. The renderer ran the network over tiles nobody could see, both the ring it keeps ready
  around the screen and a whole grid built ahead for the next page, so most of that work went to
  pixels off screen while the frame in front of you waited behind it. Off screen tiles are drawn
  the cheap way now and redrawn at full quality only if they come into view.
- The reader menu no longer hides itself while you tap through pages in the high quality reader.

### Changed
- Enhanced (ArtCNN) upscaling is marked experimental. It is sharper on line art but costs real GPU
  time per page, and on a slower GPU it can still stutter; Standard remains the fallback.

## [v1.7.2] - 2026-09-14
### Added
- Crash reporting, on release and beta builds. Crashes, native ones included, go to this fork's own
  Firebase project. It had been dead rather than disabled: the check deciding whether to start it
  named upstream Komikku's signing certificate, which a build of this fork can never match, and no
  release was built with telemetry in it to begin with.
- Analytics beside it, which is where crash reports get their breadcrumb trail, crash-free user
  counts and spike alerts from. Without it a crash is a stack trace with no record of what led into
  it.
- Switches for both, in onboarding and under Settings and privacy. The analytics one had been
  commented out of both screens. Nothing was ever collected regardless, since no release carried
  telemetry, but it has to be reachable now that one will.

### Fixed
- Open source licences now lists webgpuviewer, the renderer behind the high quality reader. It is
  fetched from a GitHub release rather than a Maven repository, so it came with none of the
  metadata the licence list is built from and was the one bundled library missing from it.

## [v1.7.1] - 2026-09-14
### Fixed
- Opening Data and storage no longer stalls while it measures the chapter and page preview caches,
  reads how much space each storage volume has, and checks the storage folder is still there. All
  of it ran on the main thread, and measuring a cache walks every file in it.
- Opening WebGPU settings no longer brings the renderer up on the main thread just to find out
  whether the device supports it.
- Opening a chapter with the WebGPU renderer on no longer freezes the screen the first time in a
  session. The reader asked whether WebGPU was available from the main thread while choosing a
  viewer, and the first time it is asked is when the renderer starts up.

## [v1.7.0] - 2026-09-14
### Added
- A check interval for app updates, under Advanced. The choices are every app launch, daily, every
  two days and weekly; every two days is what the app did before and stays the default.
- Skip this version, on the update prompt. The app stops raising that release on its own; checking
  by hand still reports it, and the release after it is offered as usual.

### Fixed
- An update the app had already found was not offered again at launch until the wait between
  checks had passed, so checking by hand bought two more days of silence about an update that was
  sitting there uninstalled. The version last found is now remembered and re-offered until it is.

## [v1.6.2] - 2026-09-14
### Fixed
- Setting HDR highlights to off left an HDR page with all of its headroom instead of reading it as
  SDR: the renderer treated a ceiling of one as "no limit asked for" rather than "no headroom".
  Verified on a 668 nit panel against a PQ image measuring 2.29 stops.

## [v1.6.1] - 2026-09-14
### Fixed
- The Retry button on a failed page in the WebGPU reader did nothing when tapped. Its hit test was
  in pixels while a tap is reported as a fraction of the screen, so it never matched.

## [v1.6.0] - 2026-09-14
### Added
- WebGPU now has its own entry in Settings, holding the renderer switch that used to sit under
  Advanced along with the settings that belong to it.
- A choice of upscaling for the WebGPU reader. Enhanced doubles a zoomed page through a small
  neural network before filtering, which sharpens line art for more work per page. The reader
  shipped with this and there was no way to turn it on, so every page used the standard one.
- A colour table for the WebGPU reader, from a `.cube` file, with a strength slider. A display
  profile, a warmer paper white or a film look all go through this.
- A ceiling on how far past white an HDR page's highlights may go, up to four stops, with off
  reading every page as SDR.
- The WebGPU reader splits a page too wide for the screen into two, and can turn one on its side
  to fit instead. Both were offered in the reader settings and did nothing under it before.
- A failed page in the WebGPU reader has a Retry button, and a page that fails to download now
  says so instead of showing a progress ring for the rest of the session.
- Onboarding asks whether to use the GPU renderer, rather than leaving it to be found in
  Settings later.

### Fixed
- Greyscale and inverted colours work in the WebGPU reader. They are applied to the reader's
  container as a layer paint, which cannot reach the surface the renderer draws into, so both
  switches did nothing there on Android 14 and above.
- The WebGPU reader's chapter transition is translated, warns when the source skips a run of
  chapters, and says when there is no next chapter. It printed two English lines before.
- The WebGPU reader took its double tap zoom, pinch zoom, page splitting and rotate-to-fit
  settings from the paged switches even while showing a long strip.
- Long-pressing a double page spread in the WebGPU reader offers both pages, not just one.
- Advanced no longer offers a custom display profile while the WebGPU renderer is drawing; only
  the legacy decoder applies one.
- An ordinary flick in the WebGPU reader now carries the page on the way a list would. The
  threshold for a fling was a fixed figure roughly three times what the platform calls one, so a
  gentle flick scrolled only as far as the finger dragged it and stopped dead.
- The WebGPU reader took its tap zones, tap inversion and border trimming from the paged settings
  even while showing a long strip, so the long strip settings did nothing and a paged preference
  applied where it did not belong.
- Changing the tap zone size did not reach the WebGPU reader until it was reopened.
- The reader settings offered page layout, page transitions, inverted double pages, the zoom-in
  switch and the centre margin while the WebGPU renderer was drawing, none of which it reads.
- Advanced offered a custom display profile while the WebGPU renderer was drawing. Only the legacy
  decoder applies one, so picking a file there did nothing. The colour table on the WebGPU screen
  is the equivalent.
- HDR is available again on Android 15. The reader asked the display for a value that only exists
  on Android 16, and treated the refusal as "this screen cannot show HDR".

## [v1.5.3] - 2026-09-14
### Fixed
- With a large local library, opening a local entry could hold up a backup or library update running
  at the same time: each title keyword listed the whole local folder at once, and those listings
  took every thread the backup and update needed. Searches that run together now share one listing.
- The app could crash while showing a large library if entries were added to it or removed from it
  at that moment. Android reads a large list in parts, and a change between two parts left rows
  missing. The list is now read again when that happens.
- The app closed if Android stopped the browser engine, for example to free memory, while the
  in-app browser, the Discord login or the E-Hentai login was open. That screen now closes instead.
- Every time the WebGPU reader opened, it started a new thread, and the graphics driver can keep
  memory for each thread after the reader closes (about 4 MB each on the Android emulator). Readers
  now reuse the same threads.
- Reading kept growing the app's memory and never gave it back, even after leaving the reader and
  after Android asked for memory. The reader freed the graphics memory behind each page, tile and
  transition, but not the handles to it, and nothing else ever released those. On the Android
  emulator, eight minutes of reading used to keep 15.5 MB after closing the reader and now keeps
  5.3 MB, and memory comes back down during reading instead of only going up.
- The list of search results kept five threads per global search for as long as the app ran.

## [v1.5.2] - 2026-09-14
### Fixed
- Every entry whose related titles failed to load after its screen was closed, as they do offline,
  stayed in memory until the app was closed. Browsing many entries in one session grew memory
  until the app ran out of it.
- Searching the local source, or opening a local entry with related titles on, could take over a
  minute with a large local library: since v1.5.0 every search read every entry's details at once.
  It now reads a few at a time and skips the read when the folder name already matches.
- Every time the WebGPU reader opened, it kept the Android window it drew into, so that window's
  buffers stayed allocated until the app closed (webgpuviewer 1.0.1).

## [v1.5.1] - 2026-09-14
### Fixed
- Creating or restoring a backup could fail at random with "Unsupported protobuf wire type". Reading
  a backup's categories and settings stopped short whenever they crossed a read buffer, which the
  streaming backups in v1.5.0 made possible.
- Refreshing a library selection of more than about 1,270 entries crashed the app, because the
  selection did not fit in the update job's input data.
- Work that was running when Android killed the app, such as a library update, a download or a
  backup restore, failed when the system restarted it. WorkManager started before the app had set
  up its dependencies and could not build the job.
- The app could crash when brought back to the foreground (NetworkOnMainThreadException). Since
  v1.4.0 it drops idle connections at that moment, and closing a secure connection sends data,
  which Android does not allow on the main thread.
- Coming back to the app after Android had closed it in the background crashed it if the About
  screen was open.

## [v1.5.0] - 2026-09-13
### Added
- Local source filters for author, artist, genre and publishing status, read from each entry's
  ComicInfo.xml or details.json. Genres take a comma-separated list that all have to match, and a
  search also matches those fields instead of only the folder name (mihonapp/mihon#3782).
- Onboarding offers all-files access for devices whose folder picker refuses every folder, and uses
  the default folder in shared storage once it is granted (mihonapp/mihon#3461).

### Fixed
- Restoring a backup could hang for good on its first entry. A database transaction nested three deep
  lost track of the one it was inside and waited on it forever, which the per-chunk restore made
  every restore do.
- An app update could not install when an earlier update's download was still in the cache: the
  new release was resumed onto the old file, which came out the right size but was not a valid APK.
  A download now only resumes an unfinished download of the same release.
- Losing the network during downloads failed the chapters in progress, and nothing started them
  again. They are paused instead and carry on once the connection is back; downloads set to Wi-Fi
  only wait for Wi-Fi the same way (mihonapp/mihon#3500).
- The saved download queue was read before extensions finished loading, which dropped every
  download from an extension that had not loaded yet. The queue, library updates and metadata
  updates now wait for sources to load (mihonapp/mihon#2984).
- Several requests to a Cloudflare-protected site that hit a challenge at once each opened a WebView
  to solve it. They now wait for the first and use its result. A failed challenge no longer leaves
  its cookie behind, a crashed WebView renderer no longer takes the app down with it, and the page
  can no longer see the app's script bridge (mihonapp/mihon#3858).
- Picking a storage folder the app could not write to replaced a working one. A file is written to
  the folder and read back first, and a folder that fails is refused with a message
  (mihonapp/mihon#3510).
- The Updates tab hid the last update time whenever its list was empty, and said nothing was recent
  when filters were hiding everything (mihonapp/mihon#3790).
- Leaving a CBZ or EPUB chapter while its pages were still loading could crash the app: pages went on
  reading the archive after it was unmapped, and a page load starting as the chapter closed threw. The
  archive now stays mapped until its last open page is done (mihonapp/mihon#3092).
- Global search skipped the local source unless the "other" language was enabled (mihonapp/mihon#3784).
- Deleting a category renumbered the Default category's position along with the others
  (mihonapp/mihon#3279).
- The duplicate check for an entry with a blank title matched the whole library (mihonapp/mihon#3308).
- A wide update badge pushed the Extensions tab title out of the Browse tab row; the title ellipsizes now
  (mihonapp/mihon#3424).
- Enter in a search field now closes the keyboard, and coming back to the results no longer reopens it
  (mihonapp/mihon#3131).
- Turning pages quickly with automatic background flashed the default background before each page's own
  was picked; a new page starts with the last one's (mihonapp/mihon#2827).

### Improved
- Entries outside the library open faster: their details show before the default chapter flags are
  written, and the write is skipped when the flags already match (mihonapp/mihon#3055).
- The downloader no longer keeps a CPU core busy for as long as downloads run (mihonapp/mihon#3500).
- Creating, checking and restoring a backup go through it one entry at a time instead of holding
  the whole library in memory, which large libraries could run out of (mihonapp/mihon#3850).

## [v1.4.0] - 2026-09-13
### Added
- WebGPU reader settings for the continuous modes: minimum page width, the gap between pages in
  continuous vertical, and disabling zoom out (mihonapp/mihon#3933). The width preference already
  existed but had no control.
- Settings -> Reader -> Paged: disable swiping between pages, for e-ink screens and edge gestures;
  taps still navigate (mihonapp/mihon#3902).
- Settings -> Library: open history entries at the last page read, on by default. Off restores
  jumping to the next chapter (mihonapp/mihon#3807).
- The WebGPU reader and cover viewer show HDR images with their headroom, gain-map images included
  (mihonapp/mihon#3933).

### Fixed
- Long reading sessions in the WebGPU reader grew memory until the GPU gave out and the app crashed.
  Every frame leaked the GPU objects it was drawn with, and every closed reader stayed in memory; both
  are released now. A 14-chapter test run ends at about 60 MB of native memory instead of 580 MB.
- Blank space in the WebGPU long strip modes shows the reader background instead of black
  (mpreg-ca/webgpuviewer).
- Losing the GPU device crashed the app from inside the WebGPU renderer's tile worker. The reader now
  switches to the standard viewer and says so; WebGPU stays off until the app restarts.
- The WebGPU reader's decode thread parked in `wait()` after the reader closed, keeping the activity
  alive (mihonapp/mihon#3933).
- An image replaced mid page turn was freed while the turn was still drawing it; its cleanup now waits
  for the turn to finish (mihonapp/mihon#3933).
- Every frame could start another 5 s poll for an adjacent chapter that was still loading
  (mihonapp/mihon#3933).
- Dual page mode reports the second page of a spread as the current page rather than the first, so
  progress reaches a chapter's last page (mihonapp/mihon#3933).
- Opening a chapter with an empty page list in the WebGPU reader indexed page -1
  (mihonapp/mihon#3933).
- Image decoders are closed as soon as their pixels are out instead of by the finalizer. Each holds
  the encoded image in native memory the garbage collector cannot see, which the decoder library
  warns turns a decode loop into an out-of-memory crash.
- Tap navigation stayed off after a reader button press ended by dragging off the button
  (mihonapp/mihon#3655).
- A page split kept for an adjacent chapter crashed the paged reader when that chapter was shorter
  (mihonapp/mihon#3486).
- Retry reloads a page that downloaded but failed to decode; it only re-queued pages already in an
  error state (mihonapp/mihon#3770).
- In long strip, an image request for a page a view had scrolled past could finish into the page now
  using that view. It is cancelled when the view is reused (mihonapp/mihon#3769).
- A page turn onto a chapter transition whose chapter had not loaded yet is carried out once it
  loads, instead of being dropped (mihonapp/mihon#3656).
- "Skip duplicate chapters" only treats adjacent chapters with the same number as duplicates, so
  series numbered per season no longer jump back (mihonapp/mihon#3653).
- Chapters hidden by a filter were counted as missing (mihonapp/mihon#3557).
- Split wide pages works for JPEG XL, whose dimensions the platform cannot read
  (mihonapp/mihon#3044).
- With app lock on, the last screen flashed up before the lock screen (mihonapp/mihon#3043).
- The tracker date picker blocked valid dates in timezones ahead of UTC (mihonapp/mihon#3129).
- Moving a tracked entry from planning to reading sets its start date when it had none
  (mihonapp/mihon#3930).
- Komga-tracked entries all looked like duplicates of one another: their remote id was never set
  (mihonapp/mihon#3031).
- A chapter the source stops listing keeps its download, and a queued download for it is cancelled
  instead of stalling the queue (mihonapp/mihon#3845).
- Downloads work on storage providers that cannot rename files, by copying instead
  (mihonapp/mihon#3446).
- An extension install sat at "Installing" forever when Shizuku died or the installer service
  stopped mid-install (mihonapp/mihon#3417).
- Requests hung after returning from the background or changing networks, on pooled connections that
  had died meanwhile. Idle connections are dropped on both (mihonapp/mihon#3733).
- The update check orders versions as semver: a pre-release no longer counts as newer than its release,
  and a version number of any size compares correctly.

### Improved
- Cancelling an extension install takes effect before the call returns, instead of on a later
  main-thread broadcast (mihonapp/mihon#3226).
- In dual page view the WebGPU reader scales the shorter page up to the taller one's height
  (mpreg-ca/webgpuviewer).
- Crash logs name the WebGPU viewer build next to the app version.

### Other
- webgpuviewer 1.0.0 (this fork's own release line), imagedecoder 13, Compose BOM 2026.09.00, material 1.14.0, markdown renderer 0.45.0,
  kim 0.40.0.
- imagedecoder 13 hands HDR sources back as half-floats; covers and fallback decodes outside the
  WebGPU renderer clip them to 8 bits rather than copying the bytes as if they were 8-bit.

## [v1.3.0] - 2026-09-11
### Added
- Filter the Updates tab by included and excluded categories, from a new Categories tab in the
  filter sheet. Exclusions win over inclusions, and "Default" covers uncategorised entries
  (mihonapp/mihon#3589).
- Filter the Upcoming calendar the same way, from a new filter action in its toolbar
  (mihonapp/mihon#3607). Both filter icons light up while a category filter is set
  (mihonapp/mihon#3772).
- Tokyo Night theme (mihonapp/mihon#3502).

### Fixed
- The reader leaked a GPU texture for every page that finished decoding after it had already been
  evicted or replaced (mihonapp/mihon#3872).
- Dragging the chapter navigator slider once stopped the paged reader from ever hiding its app bars
  on a tap again: the flag the slider raises was never lowered (mihonapp/mihon#3567).
- An expired AniList token was never recognised, because the stored expiry was multiplied by 1000 on
  every load and landed tens of thousands of years out. Every request went out with dead credentials
  and came back as an unexplained 401. The same path dereferenced a null token before checking for
  it (mihonapp/mihon#3888).
- Installing an extension through Shizuku never reported its result, so the install sat at
  "Installing" forever: the pending intent was built inside the Shizuku process, which has no
  context to broadcast back from. It is now created by the app and passed across the AIDL boundary
  (mihonapp/mihon#3630).
- Shizuku is detected through the permission it declares rather than a hardcoded package name, so
  it is found however it is installed (mihonapp/mihon#3565).
- A privately installed extension is now always updated by the private installer, whatever is
  selected under Advanced -> Installer; any other installer cannot replace it (mihonapp/mihon#3614).
- Restoring a backup invalidates the download cache, so restored entries show their downloads
  instead of appearing undownloaded until the next scan (mihonapp/mihon#3096).
- MyAnimeList sends partial dates ("2025" or "2025-11") for list entries that have them, and parsing
  one threw out of the whole tracker sync (mihonapp/mihon#3573).
- The extension list is no longer published before the extensions have finished loading, so nothing
  observing it sees the empty list the flow was seeded with (mihonapp/mihon#3841).

### Improved
- The WebView now reports `Sec-CH-UA` client hints matching the user agent it is told to send.
  Setting only the user agent left those hints advertising the real WebView brand and version, which
  contradicts the string. `X-Requested-With` spoofing also checked the main thread's stack rather
  than the calling thread's (mihonapp/mihon#3678).
- Crash log dumps include everything the app logged, not only errors, when extra logging is on
  (mihonapp/mihon#3682).
- MangaUpdates search results show scores, and authors and artists for `id:` lookups
  (mihonapp/mihon#3795). A MyAnimeList `id:` query is trimmed before lookup (mihonapp/mihon#3793).
- The divider in the global search toolbar is sized to the chip row instead of the full toolbar
  height (mihonapp/mihon#3839).

### Other
- AGP 9.4.0, Kotlin 2.4.20, glance 1.2.0, kim 0.39.1, richeditor 1.2.0, sqlite 2.7.1,
  firebase-bom 34.19.0, junit 6.1.3, spotless 8.10.2.
- composeGrid moved to its new `com.cheonjaeung.compose.grid` group id (mihonapp/mihon#3877).

## [v1.2.1] - 2026-09-07
### Fixed
- Global search, searching inside a source, and the source filter sheet crashed the instant they were
  opened. `androidx.compose.material3` was pinned to `1.5.0-alpha14`, while
  `org.jetbrains.compose.material3` - a runtime-only transitive of material-kolor, richeditor and
  aboutlibraries - dragged the runtime classpath up to `1.5.0-alpha22`. The app was therefore compiled
  against one material3 and shipped another, and in between those two versions the expressive
  `FilterChip` overload swapped its `Dp` parameter for an `Arrangement.Horizontal`, losing the mangled
  `FilterChip-Qi0uq5o` name the compiled call still asked for. Nothing could catch it at build time; it
  was a `NoSuchMethodError` at first paint. The Compose BOM was skewed the same way (2026.06.01
  compiling, 2026.08.00 packaged), which had additionally split `material-ripple`. Both are now pinned
  to the version the runtime classpath resolves to.

### Other
- `:app:check<Variant>ClasspathSkew` fails the build when a Compose module resolves to one version on
  the compile classpath and a different one on the runtime classpath. The APK is packaged from the
  runtime classpath, so such a split ships an API the code was never type-checked against and can only
  surface on device. Runs as part of `assemble<Variant>`.

## [v1.2.0] - 2026-09-07
### Improved
- Library, Updates, History, Extensions and Feed stop recomputing while their screen is off screen,
  and while the app is in the background. These tab screen models outlive the tab being selected, so
  every database write - every row a library update touches, every page of reading progress - re-ran
  the whole library filter, sort and search pipeline for screens nobody was looking at. The reader is
  its own activity, so this covers reading too. Verified on device both ways: zero emissions off
  screen where there had been one per write, and the gate closing on background and reopening on
  return.
- Backup restore commits a chunk of 100 entries per transaction instead of one transaction per
  entry, falling back to entry-by-entry if a chunk fails so one bad entry cannot drop the other 99.
- Update checks no longer re-run on every rotation or theme change (mihonapp/mihon#3708).

### Fixed
- Extension installation via Shizuku in release builds: R8 could not see the reflective calls and
  stripped the methods (mihonapp/mihon#3676).

### Other
- Voyager 1.1.0-beta03 -> 2.2.21-1.10.3.
- coil 3.6.2, okio 3.18.2, conscrypt 2.7.0, kim 0.38.1, materialKolor 5.0.1 (stable, off an alpha).
- Silenced the R8 warnings for `androidx.window` extension classes the OEM provides at runtime.

## [v1.1.0] - 2026-09-07
### Added
- Setting to trust every extension without prompting, under Advanced -> Extensions (off by default).

### Removed
- Sponsor button on the More screen.

### Fixed
- App could not start on a device with 16 KB memory pages: the bundled SQLite and image-decoder
  libraries were 4 KB-aligned, so the database failed to open. Both are now 16 KB clean.

### Improved
- Image format detection reads the file header directly instead of calling into the native decoder,
  on a path that runs for every page, cover and local file listed.
- Reader no longer blocks the UI thread on a database read when the chapter list opens, and changing
  reading mode no longer blocks the tap.
- Startup no longer opens the database, the source manager and the download manager on the main
  thread, and notification channels are registered in the background.
- Baseline profile regenerated; the previous one predated the WebGPU reader entirely.

### Other
- One APK per release (arm64-v8a) instead of five.
- One image decoder instead of two, cutting ~8 MB off the APK.
- Lint fails the build again, with existing warnings baselined.

## [Upstream Komikku]
### Added
- [Hikka](https://hikka.io/) tracker support ([@Lorg0n](https://github.com/Lorg0n)) ([#1386](https://github.com/mihonapp/mihon/pull/1386))
  - Fix Hikka not defaulting to "Plan to Read" for unread titles ([@MajorTanya](https://github.com/MajorTanya)) ([#3534](https://github.com/mihonapp/mihon/pull/3534))
  - Fix Hikka search throwing error due to unclosed response ([@MajorTanya](https://github.com/MajorTanya)) ([#3548](https://github.com/mihonapp/mihon/pull/3548))
- Add support for [MangaBaka](https://mangabaka.org) tracker ([@MajorTanya](https://github.com/MajorTanya)) ([#3047](https://github.com/mihonapp/mihon/pull/3047))
- Support resumable image downloads if supported by source ([@xMohnad](https://github.com/xMohnad)) ([#3167](https://github.com/mihonapp/mihon/pull/3167))
- Display authors and description in Shikimori search results ([@MajorTanya](https://github.com/MajorTanya)) ([#3499](https://github.com/mihonapp/mihon/pull/3499))
- Invalidate download cache after backup restore ([@leodyversemilla07](https://github.com/leodyversemilla07)) ([#3096](https://github.com/mihonapp/mihon/pull/3096))
- Add setting to control vertical chapter navigator height ([@AntsyLich](https://github.com/AntsyLich)) ([#3528](https://github.com/mihonapp/mihon/pull/3528))
- Add option to set which readers use vertical chapter navigator ([@AntsyLich](https://github.com/AntsyLich)) ([#3528](https://github.com/mihonapp/mihon/pull/3528))

### Changed
- Don't use GMS to detect if GMS is available ([@leodyversemilla07](https://github.com/leodyversemilla07)) ([#3525](https://github.com/mihonapp/mihon/pull/3525))

### Improved
- Show usernames in Tracking settings ([@MajorTanya](https://github.com/MajorTanya)) ([#3533](https://github.com/mihonapp/mihon/pull/3533))

### Fixed
- Fix Shikimori tracking not working ([@MajorTanya](https://github.com/MajorTanya)) ([#3497](https://github.com/mihonapp/mihon/pull/3497))
- Fix crash trying to select text in notes screen ([@AntsyLich](https://github.com/AntsyLich)) ([#3516](https://github.com/mihonapp/mihon/pull/3516))
- Fix crash when putting app in background ([@AntsyLich](https://github.com/AntsyLich)) ([#3523](https://github.com/mihonapp/mihon/pull/3523))
- Fix support for non-system SAF providers ([@AntsyLich](https://github.com/AntsyLich)) ([#3530](https://github.com/mihonapp/mihon/pull/3530))
- Fix chapter's `memo` field not being updated for existing chapters ([@cuong-tran](https://github.com/cuong-tran)) ([#3538](https://github.com/mihonapp/mihon/pull/3538))
- Fix app not reading `tachiyomix.extensionLib` extension metadata ([@AntsyLich](https://github.com/AntsyLich)) ([#3545](https://github.com/mihonapp/mihon/pull/3545), [#3559](https://github.com/mihonapp/mihon/pull/3559))
- Fix reader navigator slider steps not updating after changing chapter ([@AntsyLich](https://github.com/AntsyLich)) ([#3549](https://github.com/mihonapp/mihon/pull/3549))

## [v0.20.0] - 2026-06-27
### Added
- Add support for `tachiyomix` 1.6 extensions ([@AntsyLich](https://github.com/AntsyLich))
- Add support for `tachiyomix` extension index format ([@AntsyLich](https://github.com/AntsyLich)) ([#3349](https://github.com/mihonapp/mihon/pull/3349))
- Add vertical chapter navigator for long strip mode ([@AntsyLich](https://github.com/AntsyLich)) ([#3377](https://github.com/mihonapp/mihon/pull/3377))
- Add option to open app settings from system settings ([@JFronny](https://github.com/JFronny)) ([#3180](https://github.com/mihonapp/mihon/pull/3180))

### Changed
- Change the term "extension repo" to "extension store" ([@AntsyLich](https://github.com/AntsyLich)) ([#3349](https://github.com/mihonapp/mihon/pull/3349))
- Change the term "Obsolete" to "Orphaned" for extensions ([@AntsyLich](https://github.com/AntsyLich)) ([#3383](https://github.com/mihonapp/mihon/pull/3383))
- Remove text limit of manga notes ([@AntsyLich](https://github.com/AntsyLich)) ([#3410](https://github.com/mihonapp/mihon/pull/3410))
- Tweak Catppuccin color scheme for clarity ([@xenitane](https://github.com/xenitane)) ([#3436](https://github.com/mihonapp/mihon/pull/3436))
- Update app shortcuts to use app icon color scheme ([@NGB-Was-Taken](https://github.com/NGB-Was-Taken)) ([#2835](https://github.com/mihonapp/mihon/pull/2835))

### Improved
- Batch database operations during backup restore for improved performance ([@Lolle2000la](https://github.com/Lolle2000la)) ([#3267](https://github.com/mihonapp/mihon/pull/3267))

### Fixed
- Add missing `outlineVariant` color to Nord theme ([@CompileConnected](https://github.com/CompileConnected)) ([#3184](https://github.com/mihonapp/mihon/pull/3184))
- Continue reading button missing when unread filter is off ([@AntsyLich](https://github.com/AntsyLich)) ([#3382](https://github.com/mihonapp/mihon/pull/3382))
- Fix random `FileNotFoundException` when reading chapters ([@leodyversemilla07](https://github.com/leodyversemilla07)) ([#3154](https://github.com/mihonapp/mihon/pull/3154))

## [v0.19.9] - 2026-04-11
### Fixed
- Regression with installing/updating extension ([@AntsyLich](https://github.com/AntsyLich))

## [v0.19.8] - 2026-04-11
### Added
- Add dedicated "Support Us" screen ([@AntsyLich](https://github.com/AntsyLich)) ([#3200](https://github.com/mihonapp/mihon/pull/3200))
- Add a one time popup asking for donation from long time users ([@AntsyLich](https://github.com/AntsyLich)) ([#3203](https://github.com/mihonapp/mihon/pull/3203))

### Changed
- Don't prompt users to enable Google Play services if disabled or unavailable ([@leodyversemilla07](https://github.com/leodyversemilla07)) ([#3152](https://github.com/mihonapp/mihon/pull/3152))
- Make "Support Us" more prominent in More screen ([@AntsyLich](https://github.com/AntsyLich)) ([#3196](https://github.com/mihonapp/mihon/pull/3196))

### Improved
- Show informative error when trying to add unapproved titles to list on MAL ([@MajorTanya](https://github.com/MajorTanya)) ([#3155](https://github.com/mihonapp/mihon/pull/3155))
- Show AniList publishing type based on country of origin ([@zweimach](https://github.com/zweimach)) ([#3100](https://github.com/mihonapp/mihon/pull/3100))

### Fixed
- Fix app trying to split long strip when not needed ([@leodyversemilla07](https://github.com/leodyversemilla07)) ([#3121](https://github.com/mihonapp/mihon/pull/3121))

### Removed
- Remove the empty "Updated to X.Y.Z" popup after app update ([@AntsyLich](https://github.com/AntsyLich)) ([#3203](https://github.com/mihonapp/mihon/pull/3203))

## [v0.19.7] - 2026-03-23
Same as v0.19.6

## [v0.19.6] - 2026-03-23
### Fixed
- Fix app crashing when trying to add extension repo with existing signature ([@AntsyLich](https://github.com/AntsyLich)) ([`cb0e329`](https://github.com/mihonapp/mihon/commit/cb0e329))
- Potentially fix 'database is locked' crash ([@AntsyLich](https://github.com/AntsyLich)) ([`f8e82b9`](https://github.com/mihonapp/mihon/commit/f8e82b9))
- Fix occasional crash when mass installing/uninstalling extension using `PackageManager` ([@AntsyLich](https://github.com/AntsyLich)) ([`42daa3f`](https://github.com/mihonapp/mihon/commit/42daa3f))
- Fix app crash on startup on some Android TV ([@AntsyLich](https://github.com/AntsyLich)) ([`b40f1d3`](https://github.com/mihonapp/mihon/commit/b40f1d3))

## [v0.19.5] - 2026-03-20
### Changed
- Retry in reader now redownloads image ([@AntsyLich](https://github.com/AntsyLich)) ([#3089](https://github.com/mihonapp/mihon/pull/3089))

### Fixed
- Fix performance regression introduced in v0.19.4 ([@AntsyLich](https://github.com/AntsyLich)) ([#3082](https://github.com/mihonapp/mihon/pull/3082))
- Fix duplicate key crash in duplicate detection ([@leodyversemilla07](https://github.com/leodyversemilla07)) ([#3040](https://github.com/mihonapp/mihon/pull/3040))
- Fix MangaUpdates HTTP 4XX errors ([@leodyversemilla07](https://github.com/leodyversemilla07)) ([#3021](https://github.com/mihonapp/mihon/pull/3021))
- Fix WebView JavaScript dialogs popup after screen is closed ([@leodyversemilla07](https://github.com/leodyversemilla07)) ([#3041](https://github.com/mihonapp/mihon/pull/3041))
- Fix extension actions disappearing after installing and uninstalling in same session ([@leodyversemilla07](https://github.com/leodyversemilla07)) ([#3049](https://github.com/mihonapp/mihon/pull/3049))

## [v0.19.4] - 2026-02-25
### Added
- Automatically remove downloads on Suwayomi after reading, configurable via extension settings ([@cpiber](https://github.com/cpiber)) ([#2673](https://github.com/mihonapp/mihon/pull/2673))
- Display author & artist name in MAL search results ([@MajorTanya](https://github.com/MajorTanya)) ([#2833](https://github.com/mihonapp/mihon/pull/2833))
- Add filter options to Updates tab ([@MajorTanya](https://github.com/MajorTanya)) ([#2851](https://github.com/mihonapp/mihon/pull/2851))
- Add bookmarked chapters to chapter download options ([@NarwhalHorns](https://github.com/NarwhalHorns)) ([#2891](https://github.com/mihonapp/mihon/pull/2891))
- Add `src:` prefix to search the library by source ID ([@MajorTanya](https://github.com/MajorTanya)) ([#2927](https://github.com/mihonapp/mihon/pull/2927))
  - Add `src:local` as a way to search for Local Source entries ([@MajorTanya](https://github.com/MajorTanya)) ([#2928](https://github.com/mihonapp/mihon/pull/2928))

### Improved
- Minimize memory usage by reducing in-memory cover cache size ([@Lolle2000la](https://github.com/Lolle2000la)) ([#2266](https://github.com/mihonapp/mihon/pull/2266))
- Optimize MAL search queries ([@MajorTanya](https://github.com/MajorTanya)) ([#2832](https://github.com/mihonapp/mihon/pull/2832))
- Reword download reindexing message to avoid confusion ([@MajorTanya](https://github.com/MajorTanya)) ([#2874](https://github.com/mihonapp/mihon/pull/2874))
- Optimize tracked library filter ([@NarwhalHorns](https://github.com/NarwhalHorns)) ([#2977](https://github.com/mihonapp/mihon/pull/2977))
- Utilize tracker for library duplicate detection ([@NarwhalHorns](https://github.com/NarwhalHorns)) ([#2978](https://github.com/mihonapp/mihon/pull/2978))

### Changed
- Update tracker icons ([@AntsyLich](https://github.com/AntsyLich)) ([#2773](https://github.com/mihonapp/mihon/pull/2773))
- Add a small increment to chapter number before comparison to fix progress sync issues for Suwayomi ([@cpiber](https://github.com/cpiber)) ([#2657](https://github.com/mihonapp/mihon/pull/2675))
- Add all pages of adjacent chapters in the UI instead of only the first or last three ([@AntsyLich](https://github.com/AntsyLich)) ([#2995](https://github.com/mihonapp/mihon/pull/2995))
- Going back now first clears search query on browse extension tab ([@cuong-tran](https://github.com/cuong-tran)) ([#2906](https://github.com/mihonapp/mihon/pull/2906))
- Automatic library updates now run even when connected to a VPN ([@AntsyLich](https://github.com/AntsyLich)) ([#2773](https://github.com/mihonapp/mihon/pull/2773))

### Fixed
- Fix reader tap zones triggering after scrolling is stopped by tapping ([@NGB-Was-Taken](https://github.com/NGB-Was-Taken)) ([#2680](https://github.com/mihonapp/mihon/pull/2680))
- Fix shizuku installer not updating installed extensions ([@NGB-Was-Taken](https://github.com/NGB-Was-Taken)) ([#2697](https://github.com/mihonapp/mihon/pull/2697))
- Fix mass migration not using the same search queries as individual migration ([@AntsyLich](https://github.com/AntsyLich)) ([#2736](https://github.com/mihonapp/mihon/pull/2736))
- Fix reader not saving read duration when changing chapter ([@AntsyLich](https://github.com/AntsyLich), [@KotlinHero](https://github.com/KotlinHero)) ([#2784](https://github.com/mihonapp/mihon/pull/2784))
- Fix pre-1970 upload date display in chapter list ([@MajorTanya](https://github.com/MajorTanya)) ([#2779](https://github.com/mihonapp/mihon/pull/2779))
- Fix crash when trying to install/update extensions while shizuku is not running ([@NGB-Was-Taken](https://github.com/NGB-Was-Taken)) ([#2837](https://github.com/mihonapp/mihon/pull/2837))
- Fix Add Repo input not taking up the full dialog width ([@cuong-tran](https://github.com/cuong-tran)) ([#2816](https://github.com/mihonapp/mihon/pull/2816))
- Fix migration's selected sources order not preserved ([@AntsyLich](https://github.com/AntsyLich)) ([#2993](https://github.com/mihonapp/mihon/pull/2993))
- Fix migration dialog not showing for consecutive prompts from the same screen ([@AntsyLich](https://github.com/AntsyLich)) ([#2994](https://github.com/mihonapp/mihon/pull/2994))
- Fix extension install/update stuck at pending ([@AntsyLich](https://github.com/AntsyLich)) ([#3000](https://github.com/mihonapp/mihon/pull/3000))
- Fix crash when downloading multiple chapters with Arabic locale ([@MajorTanya](https://github.com/MajorTanya)) ([#2676](https://github.com/mihonapp/mihon/pull/2676))

### Other
- Enable logcat logging on stable and debug builds without enabling verbose logging ([@NGB-Was-Taken](https://github.com/NGB-Was-Taken)) ([#2836](https://github.com/mihonapp/mihon/pull/2836))

## [v0.19.3] - 2025-11-07
### Improved
- Improved various aspects of the WebView multi window support ([@TheUnlocked](https://github.com/TheUnlocked)) ([#2662](https://github.com/mihonapp/mihon/pull/2662))

### Removed
- Revert "Fix reader tap zones triggering after scrolling was stopped by the user" due to introduction of regression ([@AntsyLich](https://github.com/AntsyLich)) ([#2670](https://github.com/mihonapp/mihon/pull/2670))

### Fixed
- Fix WebView crash introduced in 0.19.2 ([@bapeey](https://github.com/bapeey)) ([#2649](https://github.com/mihonapp/mihon/pull/2649))
- Fix extra padding appearing in reader after user interactions ([@AntsyLich](https://github.com/AntsyLich)) ([#2669](https://github.com/mihonapp/mihon/pull/2669))
- Fix long strip reader not scrolling on consecutive taps ([@AntsyLich](https://github.com/AntsyLich)) ([#2670](https://github.com/mihonapp/mihon/pull/2670))

## [v0.19.2] - 2025-11-02
### Added
- Advanced setting to limit download filenames to ASCII characters. This is provided only as a workaround for OSes that do not properly handle standard Unicode filenames. This setting is generally not recommended and should only be used as a last resort ([@raxod502](https://github.com/radian-software)) ([#2305](https://github.com/mihonapp/mihon/pull/2305))
- Option to customize the number of concurrent source and page downloads ([@AntsyLich](https://github.com/AntsyLich)) ([#2637](https://github.com/mihonapp/mihon/pull/2637))

### Changed
- Increased default concurrent page downloads to 5 ([@AntsyLich](https://github.com/AntsyLich)) ([#2637](https://github.com/mihonapp/mihon/pull/2637))

### Improved
- Spoofing of `X-Requested-With` header to support newer WebView versions ([@Guzmazow](https://github.com/Guzmazow)) ([#2491](https://github.com/mihonapp/mihon/pull/2491))
- Download support for chapters with the same metadata. Now a hash based on chapter's url is appended to download filename to tell them apart, letting you download both. Existing downloaded chapters will continue to work normally ([@raxod502](https://github.com/radian-software)) ([#2305](https://github.com/mihonapp/mihon/pull/2305))
- Auto refresh extension list whenever a repository is added or removed ([@c2y5](https://github.com/c2y5)) ([#2483](https://github.com/mihonapp/mihon/pull/2483))
- Added proper multi window support in WebView instead of treating everything as a redirect ([@TheUnlocked](https://github.com/TheUnlocked)) ([#2584](https://github.com/mihonapp/mihon/pull/2584))

### Fixed
- Fix height of description not being calculated correctly if images are present ([@Secozzi](https://github.com/Secozzi)) ([#2382](https://github.com/mihonapp/mihon/pull/2382))
- Fix migration progress not updating after manual search ([@Secozzi](https://github.com/Secozzi)) ([#2484](https://github.com/mihonapp/mihon/pull/2484))
- Fix category migration flag being ignored due to incorrect check against chapter flag ([@Secozzi](https://github.com/Secozzi)) ([#2484](https://github.com/mihonapp/mihon/pull/2484))
- Fix disabling incognito mode from notification ([@NGB-Was-Taken](https://github.com/NGB-Was-Taken)) ([#2512](https://github.com/mihonapp/mihon/pull/2512))
- Fix mass migration advanced search query building ([@AntsyLich](https://github.com/AntsyLich)) ([#2629](https://github.com/mihonapp/mihon/pull/2629))
- Fix migration dialog migrating to wrong entry ([@AntsyLich](https://github.com/AntsyLich)) ([#2631](https://github.com/mihonapp/mihon/pull/2631))
- Fix migration "Attempt to invoke virtual method" crash ([@AntsyLich](https://github.com/AntsyLich)) ([#2632](https://github.com/mihonapp/mihon/pull/2632))
- Fix reader "Unable to edit key" error ([@AntsyLich](https://github.com/AntsyLich)) ([#2634](https://github.com/mihonapp/mihon/pull/2634))
- Fix extension download stuck in pending state in some cases ([@c2y5](https://github.com/c2y5)) ([#2483](https://github.com/mihonapp/mihon/pull/2483))
- Fix scrollbar not showing when animator duration scale animation is turned off ([@anirudhsnayak](https://github.com/anirudhsnayak)) ([#2398](https://github.com/mihonapp/mihon/pull/2398))
- Fix date picker not allowing the same start and finish date in negative time zones ([@AntsyLich](https://github.com/AntsyLich), [@kashish-aggarwal21](https://github.com/kashish-aggarwal21)) ([#2617](https://github.com/mihonapp/mihon/pull/2617))
- Fix reader tap zones triggering after scrolling was stopped by the user ([@Naputt1](https://github.com/Naputt1), [@AntsyLich](https://github.com/AntsyLich)) ([#2518](https://github.com/mihonapp/mihon/pull/2518))
- Fix reader page indicator being partially visible on some devices ([@AntsyLich](https://github.com/AntsyLich)) ([#1908](https://github.com/mihonapp/mihon/pull/1908))
- Fix inconsistent system bar and reader app bar background ([@AntsyLich](https://github.com/AntsyLich)) ([#1908](https://github.com/mihonapp/mihon/pull/1908))
- Fix transparent system bar background in reader on Android 15+ ([@AntsyLich](https://github.com/AntsyLich)) ([#1908](https://github.com/mihonapp/mihon/pull/1908))

### Other
- Delegate Suwayomi tracker authentication to extension ([@cpiber](https://github.com/cpiber)) ([#2476](https://github.com/mihonapp/mihon/pull/2476))
- Fix Kitsu tracker to conform to tracker data structure properly ([@cpiber](https://github.com/cpiber)) ([#2609](https://github.com/mihonapp/mihon/pull/2609))
- Update Suwayomi tracker to use GraphQL API instead of REST API ([@cpiber](https://github.com/cpiber)) ([#2585](https://github.com/mihonapp/mihon/pull/2585))

## [v0.19.1] - 2025-08-07
### Changed
- LocalSource now reads ComicInfo.xml file for chapter (if available) to display chapter title, number and scanlator ([@raxod502](https://github.com/radian-software)) ([#2332](https://github.com/mihonapp/mihon/pull/2332))

### Removed
- Predictive back support ([@AntsyLich](https://github.com/AntsyLich)) ([#2362](https://github.com/mihonapp/mihon/pull/2362))

### Fixed
- Fix scrollbar sometimes not showing during scroll or not reaching the bottom with few items ([@anirudhsnayak](https://github.com/anirudhsnayak)) ([#2304](https://github.com/mihonapp/mihon/pull/2304))
- Fix local source EPUB files not loading ([@AntsyLich](https://github.com/AntsyLich)) ([#2369](https://github.com/mihonapp/mihon/pull/2369))
- Fix title text color in light mode on mass migration list ([@AntsyLich](https://github.com/AntsyLich)) ([#2370](https://github.com/mihonapp/mihon/pull/2370))
- Fix 'Default' category showing in library with no user-added categories ([@AntsyLich](https://github.com/AntsyLich)) ([#2371](https://github.com/mihonapp/mihon/pull/2371))
- Fix crash when opening filter sheet with an empty library ([@krysanify](https://github.com/krysanify/)) ([#2355](https://github.com/mihonapp/mihon/pull/2355))
- Fix mark as read/unread not working for selected library items ([@krysanify](https://github.com/krysanify/)) ([#2355](https://github.com/mihonapp/mihon/pull/2355))

## [v0.19.0] - 2025-08-04
### Added
- Add more Kaomoji for empty/error screens ([@ianfhunter](https://github.com/ianfhunter/)) ([#1909](https://github.com/mihonapp/mihon/pull/1909))
- Add user manga notes ([@imkunet](https://github.com/imkunet), [@AntsyLich](https://github.com/AntsyLich)) ([#428](https://github.com/mihonapp/mihon/pull/428))
  - Fix user notes not restoring when manga doesn't exist in DB ([@AntsyLich](https://github.com/AntsyLich)) ([#1945](https://github.com/mihonapp/mihon/pull/1945))
- Add markdown support for manga descriptions ([@Secozzi](https://github.com/Secozzi)) ([#1948](https://github.com/mihonapp/mihon/pull/1948))
  - Use simpler markdown flavour ([@Secozzi](https://github.com/Secozzi)) ([#2000](https://github.com/mihonapp/mihon/pull/2000))
  - Use Github markdown flavour for Github releases & fix bullet list alignment ([@Secozzi](https://github.com/Secozzi)) ([#2024](https://github.com/mihonapp/mihon/pull/2024))
  - Add option to toggle image loading ([@Secozzi](https://github.com/Secozzi)) ([#2076](https://github.com/mihonapp/mihon/pull/2076))
- Add Nord Theme ([@Riztard](https://github.com/Riztard)) ([#1951](https://github.com/mihonapp/mihon/pull/1951))
- Option to keep read manga when clearing database ([@AwkwardPeak7](https://github.com/AwkwardPeak7)) ([#1979](https://github.com/mihonapp/mihon/pull/1979))
- Add advanced option to always update manga title from source ([@FlaminSarge](https://github.com/FlaminSarge)) ([#1182](https://github.com/mihonapp/mihon/pull/1182))
- Full predictive back support ([@AntsyLich](https://github.com/AntsyLich)) ([#2085](https://github.com/mihonapp/mihon/pull/2085))
- Add Catppuccin theme (mocha for dark and latte for light, mauve accent) ([@claymorwan](https://github.com/claymorwan/)) ([#2117](https://github.com/mihonapp/mihon/pull/2117))
- Manga mass migration ([@AntsyLich](https://github.com/AntsyLich), [@jobobby04](https://github.com/jobobby04)) ([#2110](https://github.com/mihonapp/mihon/pull/2110), [#2336](https://github.com/mihonapp/mihon/pull/2336), [#2338](https://github.com/mihonapp/mihon/pull/2338), [`f119386`](https://github.com/mihonapp/mihon/commit/f119386))

### Improved
- Significantly improve browsing speed (near instantaneous) ([@AntsyLich](https://github.com/AntsyLich)) ([#1946](https://github.com/mihonapp/mihon/pull/1946))
- Deduplicate entries when browsing ([@AntsyLich](https://github.com/AntsyLich)) ([#1957](https://github.com/mihonapp/mihon/pull/1957))
- Update non-library manga data when browsing ([@AntsyLich](https://github.com/AntsyLich)) ([#1967](https://github.com/mihonapp/mihon/pull/1967))
- Surface image loading error in Reader ([@AwkwardPeak7](https://github.com/AwkwardPeak7)) ([#1981](https://github.com/mihonapp/mihon/pull/1981))
- Include source headers when opening failed images from reader ([@AwkwardPeak7](https://github.com/AwkwardPeak7)) ([#2004](https://github.com/mihonapp/mihon/pull/2004))
- Added autofill support to tracker login dialog ([@AntsyLich](https://github.com/AntsyLich)) ([#2069](https://github.com/mihonapp/mihon/pull/2069))
- Added option to hide missing chapter count ([@User826](https://github.com/User826), [@AntsyLich](https://github.com/AntsyLich)) ([#2108](https://github.com/mihonapp/mihon/pull/2108))
- Use median to determine smart update interval, making it more resilient to long hiatuses ([@Kladki](https://github.com/Kladki)) ([#2251](https://github.com/mihonapp/mihon/pull/2251))
- Optimize library code to potentially better handle big user libraries ([@AntsyLich](https://github.com/AntsyLich)) ([#2329](https://github.com/mihonapp/mihon/pull/2329), [#2341](https://github.com/mihonapp/mihon/pull/2341))

### Changed
- Display all similarly named duplicates in duplicate manga dialogue ([@NarwhalHorns](https://github.com/NarwhalHorns), [@AntsyLich](https://github.com/AntsyLich)) ([#1861](https://github.com/mihonapp/mihon/pull/1861))
  - Display chapter count on items in duplicate manga dialogue ([@NarwhalHorns](https://github.com/NarwhalHorns)) ([#1963](https://github.com/mihonapp/mihon/pull/1963))
- Update Facebook and Reddit icons ([@Joehuu](https://github.com/Joehuu)) ([#1994](https://github.com/mihonapp/mihon/pull/1994))
- Switch default user agent to Android Chrome ([@AntsyLich](https://github.com/AntsyLich)) ([#2048](https://github.com/mihonapp/mihon/pull/2048))
- Changed log in button text when processing tracker login ([@AntsyLich](https://github.com/AntsyLich)) ([#2069](https://github.com/mihonapp/mihon/pull/2069))
- Disable reader's 'Keep screen on' setting by default ([@AntsyLich](https://github.com/AntsyLich)) ([#2095](https://github.com/mihonapp/mihon/pull/2095))
- Update manga without chapters even if restricted by source ([@AntsyLich](https://github.com/AntsyLich)) ([#2224](https://github.com/mihonapp/mihon/pull/224))
- Make local source default chapter sorting match file explorer behavior ([@AntsyLich](https://github.com/AntsyLich)) ([#2224](https://github.com/mihonapp/mihon/pull/224))
- Include Manga `initialized` status in backup ([@AwkwardPeak7](https://github.com/AwkwardPeak7)) ([#2285](https://github.com/mihonapp/mihon/pull/2285))

### Fixed
- Fix Bangumi search results including novels ([@MajorTanya](https://github.com/MajorTanya)) ([#1885](https://github.com/mihonapp/mihon/pull/1885))
- Fix next chapter button occasionally jumping to the last page of the current chapter ([@perokhe](https://github.com/perokhe)) ([#1920](https://github.com/mihonapp/mihon/pull/1920))
  - Fix page number not appearing when opening chapter ([@perokhe](https://github.com/perokhe)) ([#1936](https://github.com/mihonapp/mihon/pull/1936))
- Fix backup sharing from notifications not working when app is in background ([@JaymanR](https://github.com/JaymanR))([#1929](https://github.com/mihonapp/mihon/pull/1929))
- Fix mark existing duplicate read chapters as read option not working in some cases ([@AntsyLich](https://github.com/AntsyLich)) ([#1944](https://github.com/mihonapp/mihon/pull/1944))
- Fix app bar action tooltips blocking clicks ([@Bartuzen](https://github.com/Bartuzen)) ([#1928](https://github.com/mihonapp/mihon/pull/1928))
- Fix unintended app permissions due to Firebase misconfiguration ([@AntsyLich](https://github.com/AntsyLich)) ([#1960](https://github.com/mihonapp/mihon/pull/1960))
- Fix navigation issue after migrating a duplicated entry from History tab ([@cuong-tran](https://github.com/cuong-tran)) ([#1980](https://github.com/mihonapp/mihon/pull/1980))
- Fix duplicate requests in WebView due to empty reasonPhrase ([@AwkwardPeak7](https://github.com/AwkwardPeak7)) ([#2003](https://github.com/mihonapp/mihon/pull/2003))
- Fix content under source browse screen top appbar is interactable ([@AntsyLich](https://github.com/AntsyLich)) ([#2026](https://github.com/mihonapp/mihon/pull/2026))
- Fix crash when trying use source sort filter without a pre-selection ([@AntsyLich](https://github.com/AntsyLich)) ([#2036](https://github.com/mihonapp/mihon/pull/2036))
- Fix empty layout not appearing in browse source screen in some cases ([@NarwhalHorns](https://github.com/NarwhalHorns)) ([#2043](https://github.com/mihonapp/mihon/pull/2043))
- Fix Pill not following the local text style ([@AntsyLich](https://github.com/AntsyLich)) ([`f8cb506`](https://github.com/mihonapp/mihon/commit/f8cb506))
- Fix downloader stopping after failing to create download directory of a manga ([@AntsyLich](https://github.com/AntsyLich)) ([#2068](https://github.com/mihonapp/mihon/pull/2068))
- Fix pressing `Enter` while searching also triggering navigation back on physical keyboards ([@AwkwardPeak7](https://github.com/AwkwardPeak7)) ([#2077](https://github.com/mihonapp/mihon/pull/2077))
- Ensure app waits for Cloudflare challenge to complete before continuing ([@AwkwardPeak7](https://github.com/AwkwardPeak7)) ([#2200](https://github.com/mihonapp/mihon/pull/2200))

### Removed
- Remove Okhttp networking from WebView Screen ([@AwkwardPeak7](https://github.com/AwkwardPeak7)) ([#2020](https://github.com/mihonapp/mihon/pull/2020))

## [v0.18.0] - 2025-03-20
### Added
- Add option to always decode long strip images with SSIV ([@AntsyLich](https://github.com/AntsyLich)) ([`c5655e8`](https://github.com/mihonapp/mihon/commit/c5655e8803bc32d0931657f0b7bc6afeab70feaf))
  - Change option label ([@AntsyLich](https://github.com/AntsyLich)) ([#1835](https://github.com/mihonapp/mihon/pull/1835))
- Added option to enable incognito per extension ([@sdaqo](https://github.com/sdaqo), [@AntsyLich](https://github.com/AntsyLich)) ([#157](https://github.com/mihonapp/mihon/pull/157))
- Add button to favorite manga from history screen ([@Animeboynz](https://github.com/Animeboynz)) ([#1733](https://github.com/mihonapp/mihon/pull/1733))
- Add Monochrome theme (made with e-ink displays in mind) ([@MajorTanya](https://github.com/MajorTanya)) ([#1752](https://github.com/mihonapp/mihon/pull/1752))
- Support for private tracking with AniList and Bangumi ([@NarwhalHorns](https://github.com/NarwhalHorns)) ([#1736](https://github.com/mihonapp/mihon/pull/1736))
  - Add private tracking support for Kitsu ([@MajorTanya](https://github.com/MajorTanya)) ([#1774](https://github.com/mihonapp/mihon/pull/1774))
- Add option to export minimal library information to a CSV file ([@Animeboynz](https://github.com/Animeboynz), [@AntsyLich](https://github.com/AntsyLich)) ([#1161](https://github.com/mihonapp/mihon/pull/1161))
- Add back support for drag-and-drop category reordering ([@cuong-tran](https://github.com/cuong-tran)) ([#1427](https://github.com/mihonapp/mihon/pull/1427))
- Add option to mark duplicate read chapters as read after library update or while reading ([@AntsyLich](https://github.com/AntsyLich)) ([#1785](https://github.com/mihonapp/mihon/pull/1785), [#1791](https://github.com/mihonapp/mihon/pull/1791), [#1870](https://github.com/mihonapp/mihon/pull/1870))
- Display staff information on Anilist tracker search results ([@NarwhalHorns](https://github.com/NarwhalHorns)) ([#1810](https://github.com/mihonapp/mihon/pull/1810))
- Add `id:` prefix search to library to search by internal DB ID ([@MajorTanya](https://github.com/MajorTanya)) ([#1856](https://github.com/mihonapp/mihon/pull/1856))
- Add back option to disable unread chapter badge in library ([@AntsyLich](https://github.com/AntsyLich)) ([#1871](https://github.com/mihonapp/mihon/pull/1871))

### Changed
- Sliders UI ([@AntsyLich](https://github.com/AntsyLich)) ([#1840](https://github.com/mihonapp/mihon/pull/1840))
- Apply "Downloaded only" filter to all entries regardless of favourite status ([@NGB-Was-Taken](https://github.com/NGB-Was-Taken)) ([#1603](https://github.com/mihonapp/mihon/pull/1603))
- Ignore hidden files/folders for Local Source chapter list ([@BrutuZ](https://github.com/BrutuZ)) ([#1763](https://github.com/mihonapp/mihon/pull/1763))
- Migrate to newer Bangumi API ([@MajorTanya](https://github.com/MajorTanya)) ([#1748](https://github.com/mihonapp/mihon/pull/1748))
  - Now showing manga starting dates in search
  - Reduced request load by 2-4x in certain situations
- Bump default user agent ([@AntsyLich](https://github.com/AntsyLich)) ([#1833](https://github.com/mihonapp/mihon/pull/1833))
- Changed the label of chapter swipe settings and renamed the group to "Behavior" ([@AntsyLich](https://github.com/AntsyLich)) ([#1870](https://github.com/mihonapp/mihon/pull/1870))

### Fixed
- Fix MAL `main_picture` nullability breaking search if a result doesn't have a cover set ([@MajorTanya](https://github.com/MajorTanya)) ([#1618](https://github.com/mihonapp/mihon/pull/1618))
- Fix Bangumi and MAL tracking 401 errors due to Mihon sending expired credentials ([@MajorTanya](https://github.com/MajorTanya)) ([#1681](https://github.com/mihonapp/mihon/pull/1681), [#1682](https://github.com/mihonapp/mihon/pull/1682))
- Fix certain Infinix, Xiaomi devices being unable to use any "Open link in browser" actions, including tracker setup ([@MajorTanya](https://github.com/MajorTanya)) ([#1684](https://github.com/mihonapp/mihon/pull/1684)) ([#1776](https://github.com/mihonapp/mihon/pull/1776))
- Fix App's preferences referencing deleted categories ([@cuong-tran](https://github.com/cuong-tran)) ([#1734](https://github.com/mihonapp/mihon/pull/1734))
- Fix backup/restore of category related preferences ([@cuong-tran](https://github.com/cuong-tran)) ([#1726](https://github.com/mihonapp/mihon/pull/1726))
- Fix WebView sending app's package name in `X-Requested-With` header, which led to sources blocking access ([@AwkwardPeak7](https://github.com/AwkwardPeak7)) ([#1812](https://github.com/mihonapp/mihon/pull/1812))
- Fix an issue where tracker reading progress is changed to a lower value ([@Animeboynz](https://github.com/Animeboynz)) ([#1795](https://github.com/mihonapp/mihon/pull/1795))
- Attempt to fix crash when migrating or removing entries from library ([@FlaminSarge](https://github.com/FlaminSarge)) ([#1828](https://github.com/mihonapp/mihon/pull/1828))

### Removed
- Remove alphabetical category sort option ([@AntsyLich](https://github.com/AntsyLich)) ([#1781](https://github.com/mihonapp/mihon/pull/1781))

### Other
- Add zoned "Current time" to debug info and include year & timezone in logcat output ([@MajorTanya](https://github.com/MajorTanya)) ([#1672](https://github.com/mihonapp/mihon/pull/1672))
- Add application package ID to debug info ([@MajorTanya](https://github.com/MajorTanya)) ([#1847](https://github.com/mihonapp/mihon/pull/1847))

## [v0.17.1] - 2024-12-06
### Changed
- Bump default user agent ([@AntsyLich](https://github.com/AntsyLich)) ([`76dcf90`](https://github.com/mihonapp/mihon/commit/76dcf903403d565056f44c66d965c1ea8affffc3))

### Improved
- Bangumi search now shows the score and summary of a search result ([@MajorTanya](https://github.com/MajorTanya)) ([#1396](https://github.com/mihonapp/mihon/pull/1396))
- Extension repo URLs are now auto-formatted ([@AntsyLich](https://github.com/AntsyLich), [@MajorTanya](https://github.com/MajorTanya)) ([`22d8aad`](https://github.com/mihonapp/mihon/commit/22d8aad598bea8f00f2831779e45a6645392ca0f))

### Fixed
- Fix "currentTab was used multiple times" ([@AntsyLich](https://github.com/AntsyLich)) ([`371c143`](https://github.com/mihonapp/mihon/commit/371c1432e218f6dcf129f05405dceb2cd351c647))
- Fix a rare crash when invoking "Mark previous as read" action ([@AntsyLich](https://github.com/AntsyLich)) ([`f508d10`](https://github.com/mihonapp/mihon/commit/f508d10ad13560d7316df8642bc93fe66c05b9a8))
- Fix long strip images not loading in some old devices ([@AntsyLich](https://github.com/AntsyLich)) ([`06efc3b`](https://github.com/mihonapp/mihon/commit/06efc3b25c5af51f42448af27a269ee459d9093d))
  - Switch to hardware bitmap in reader only if device can handle it ([@AntsyLich](https://github.com/AntsyLich)) ([`e6d96bd`](https://github.com/mihonapp/mihon/commit/e6d96bd348ea5d18a005d6465222ad5f5123103e))
  - Add option to lower the threshold for hardware bitmaps ([@AntsyLich](https://github.com/AntsyLich)) ([`dcddac5`](https://github.com/mihonapp/mihon/commit/dcddac5daaff3ec89c8507c35dc13d345ffdb6d7))
    - Improve hardware bitmap threshold option ([@AntsyLich](https://github.com/AntsyLich)) ([`d6dfd24`](https://github.com/mihonapp/mihon/commit/d6dfd24548eaa05a8c3e478068fe2e08f2ee4473))
  - Always use software bitmap on certain devices ([@MajorTanya](https://github.com/MajorTanya)) ([#1543](https://github.com/mihonapp/mihon/pull/1543))
- Fix crash after removing last category while it's active in library ([@cuong-tran](https://github.com/cuong-tran)) ([#1450](https://github.com/mihonapp/mihon/pull/1450))
- Fix reader transition color scheme in auto background mode ([@cuong-tran](https://github.com/cuong-tran)) ([#1487](https://github.com/mihonapp/mihon/pull/1487))
- Fix app update error notification disappearing ([@cuong-tran](https://github.com/cuong-tran)) ([#1476](https://github.com/mihonapp/mihon/pull/1476))
- Fix browser not opening in some cases in Honor devices ([@AntsyLich](https://github.com/AntsyLich), [@MajorTanya](https://github.com/MajorTanya)) ([#1520](https://github.com/mihonapp/mihon/pull/1520))

## [v0.17.0] - 2024-10-26
### Added
- Option to disable reader zoom out ([@Splintorien](https://github.com/Splintorien)) ([#302](https://github.com/mihonapp/mihon/pull/302))
- Source name and tracker urls to app generated `ComicInfo.xml` file ([@Shamicen](https://github.com/Shamicen)) ([#459](https://github.com/mihonapp/mihon/pull/459))
- Option to migrate in Duplicate entry dialog ([@sirlag](https://github.com/sirlag)) ([#492](https://github.com/mihonapp/mihon/pull/492))
- Upcoming screen to visualize expected update dates ([@sirlag](https://github.com/sirlag)) ([#420](https://github.com/mihonapp/mihon/pull/420))
  - Only show upcoming updates in the future ([@sirlag](https://github.com/sirlag)) ([#606](https://github.com/mihonapp/mihon/pull/606))
  - Add Quantity Badge to Upcoming Screen ([@Animeboynz](https://github.com/Animeboynz), [@AntsyLich](https://github.com/AntsyLich)) ([#1250](https://github.com/mihonapp/mihon/pull/1250))
- Crash screen error message to the top of the crash log generated from that screen ([@FooIbar](https://github.com/FooIbar)) ([#742](https://github.com/mihonapp/mihon/pull/742))
- Support for 7Zip and RAR5 archives ([@FooIbar](https://github.com/FooIbar)) ([#949](https://github.com/mihonapp/mihon/pull/949))
- Extra configuration options to e-ink page flashes ([@sirlag](https://github.com/sirlag)) ([#625](https://github.com/mihonapp/mihon/pull/625))
- 8-bit+ AVIF image support ([@WerctFourth](https://github.com/WerctFourth)) ([#971](https://github.com/mihonapp/mihon/pull/971))
- Smart update dialog message when no predicted released date exists ([@Animeboynz](https://github.com/Animeboynz)) ([#977](https://github.com/mihonapp/mihon/pull/977))
- Option to copy reader panel to clipboard ([@Animeboynz](https://github.com/Animeboynz)) ([#1003](https://github.com/mihonapp/mihon/pull/1003))
- Copy Tracker URL option to tracker sheet ([@mm12](https://github.com/mm12)) ([#1101](https://github.com/mihonapp/mihon/pull/1101))
- A button to exclude all scanlators in exclude scanlators dialog ([@AntsyLich](https://github.com/AntsyLich)) ([`84b2164`](https://github.com/mihonapp/mihon/commit/84b2164787a795f3fd757c325cbfb6ef660ac3a3))
- Open in browser option to reader menu ([@mm12](https://github.com/mm12)) ([#1110](https://github.com/mihonapp/mihon/pull/1110))
  - Reorder reader menu overflow items ([@AntsyLich](https://github.com/AntsyLich)) ([`788235f`](https://github.com/mihonapp/mihon/commit/788235feeca241228eac0561339dd07b5ea0b77d))
- Option to skip downloading duplicate read chapters ([@shabnix](https://github.com/shabnix)) ([#1125](https://github.com/mihonapp/mihon/pull/1125))
- Add confirmation dialog when adding repo via URI ([@Animeboynz](https://github.com/Animeboynz)) ([#1158](https://github.com/mihonapp/mihon/pull/1158))
- Add "show entry" action to download notifications ([@mm12](https://github.com/mm12), [@AntsyLich](https://github.com/AntsyLich)) ([#1159](https://github.com/mihonapp/mihon/pull/1159))
- Option to update trackers when chapter marked as read ([@Animeboynz](https://github.com/Animeboynz), [@AntsyLich](https://github.com/AntsyLich)) ([#1177](https://github.com/mihonapp/mihon/pull/1177), [#1365](https://github.com/mihonapp/mihon/pull/1365), [#1374](https://github.com/mihonapp/mihon/pull/1374))
- Toast to restart app when User-Agent is changed ([@NGB-Was-Taken](https://github.com/NGB-Was-Taken)) ([#1204](https://github.com/mihonapp/mihon/pull/1204))
- Added more profile compilation status (p) ([`c8bb78d`](https://github.com/mihonapp/mihon/commit/c8bb78d91afc2824baaca999f0095559c49d1306))
- Add option to opt out of Analytics and Crashlytics ([@Animeboynz](https://github.com/Animeboynz)) ([#1237](https://github.com/mihonapp/mihon/pull/1237))
  - Rework Firebase setup ([@AntsyLich](https://github.com/AntsyLich)) ([`15e3f28`](https://github.com/mihonapp/mihon/commit/15e3f28aa36bec3c31f212c572ab57ce960cc862))
- Added random library sort ([@jackhamilton](https://github.com/jackhamilton)) ([#1317](https://github.com/mihonapp/mihon/pull/1317))
  - Make sure random library sort is at the bottom ([@AntsyLich](https://github.com/AntsyLich)) ([`2e2c8d3`](https://github.com/mihonapp/mihon/commit/2e2c8d36c1e23bf274c7c19f1242e14b0c7afbc1))
- Confirmation dialog when removing privately installed extensions ([@Animeboynz](https://github.com/Animeboynz), [@AntsyLich](https://github.com/AntsyLich)) ([#1320](https://github.com/mihonapp/mihon/pull/1320))
- Option to backup non-library read entries ([@Animeboynz](https://github.com/Animeboynz), [@jobobby04](https://github.com/jobobby04), [@AntsyLich](https://github.com/AntsyLich)) ([#1324](https://github.com/mihonapp/mihon/pull/1324))

### Changed
- Read archive files from memory instead of temporarily extracting to internal storage ([@FooIbar](https://github.com/FooIbar)) ([#326](https://github.com/mihonapp/mihon/pull/326))
  - Fix dual page split ([@FooIbar](https://github.com/FooIbar)) ([#485](https://github.com/mihonapp/mihon/pull/485))
- Bump default user agent ([@AntsyLich](https://github.com/AntsyLich)) ([`8160b47`](https://github.com/mihonapp/mihon/commit/8160b47ff5fbbd9b32caeb462b5be881fabd3449))
- Wait for sources to be initialized before performing source related tasks ([@jobobby04](https://github.com/jobobby04)) ([`a08e03f`](https://github.com/mihonapp/mihon/commit/a08e03f5cbf3f4e6be1de35f97ef8ebb26a1210e))
- Duplicate entry dialog UI ([@sirlag](https://github.com/sirlag)) ([#492](https://github.com/mihonapp/mihon/pull/492))
- Extension trust system
  - Store extension repo details from `repo.json` in database ([@sirlag](https://github.com/sirlag)) ([#506](https://github.com/mihonapp/mihon/pull/506))
    - Fix extension repo migration not triggering ([@AntsyLich](https://github.com/AntsyLich)) ([`9672ea8`](https://github.com/mihonapp/mihon/commit/9672ea8b1b06f464800e310c96e060ead182f7ca))
    - Refactor the ExtensionRepoService to use DTOs ([@MajorTanya](https://github.com/MajorTanya)) ([#573](https://github.com/mihonapp/mihon/pull/573))
    - Fix extension repo name is used to construct URL instead of baseUrl ([@MajorTanya](https://github.com/MajorTanya)) ([#572](https://github.com/mihonapp/mihon/pull/572))
    - Fix crash with `TypeReference` issue when creating extension repo ([@AntsyLich](https://github.com/AntsyLich)) ([#574](https://github.com/mihonapp/mihon/pull/574), [`e020ae5`](https://github.com/mihonapp/mihon/commit/e020ae5ed558e80742ef0ad8bfa0f69af0959d5a))
      - Fix mishap in [`e020ae5`](https://github.com/mihonapp/mihon/commit/e020ae5ed558e80742ef0ad8bfa0f69af0959d5a) ([@AntsyLich](https://github.com/AntsyLich)) ([`6965e59`](https://github.com/mihonapp/mihon/commit/6965e59a643c67a2bf81b3c69ec70268e5da5797))
    - Backup and Restore ([@Animeboynz](https://github.com/Animeboynz)) ([#1057](https://github.com/mihonapp/mihon/pull/1057))
  - Trust extension by repo ([@AntsyLich](https://github.com/AntsyLich)) ([#570](https://github.com/mihonapp/mihon/pull/570))
- From M2 ripple to M3 ([@FooIbar](https://github.com/FooIbar)) ([#675](https://github.com/mihonapp/mihon/pull/675))
- Increased continue reading button size ([@AntsyLich](https://github.com/AntsyLich), [@Animeboynz](https://github.com/Animeboynz)) ([`e17f70f`](https://github.com/mihonapp/mihon/commit/e17f70f7226ea031fc1f962c9dfea3e404ba53ad))
- Global search "Has result" choice is now sticky ([@AntsyLich](https://github.com/AntsyLich)) ([`5a61ca5`](https://github.com/mihonapp/mihon/commit/5a61ca5535fe0d9e8e7bcb9e665ba2f9cb0cf649))
- Make category backup/restore not dependant on library backup ([@AntsyLich](https://github.com/AntsyLich)) ([`56fb4f6`](https://github.com/mihonapp/mihon/commit/56fb4f62a152e87a71892aa68c78cac51a2c8596))
- Rename backup restore error log file ([@AntsyLich](https://github.com/AntsyLich)) ([`2858ef8`](https://github.com/mihonapp/mihon/commit/2858ef835fec8d7278b1d0cad1b5664104d1e4b0))
- Keyboard type in add extension repo dialog ([@xbjfk](https://github.com/xbjfk)) ([#764](https://github.com/mihonapp/mihon/pull/764))
- Adjust collapse/open animation on manga description ([@AntsyLich](https://github.com/AntsyLich), [@ivaniskandar](https://github.com/ivaniskandar)) ([`1c16fc7`](https://github.com/mihonapp/mihon/commit/1c16fc79c2ac4c4be30308fed84ffb371dab5902))
- Kitsu domain to `kitsu.app` ([@MajorTanya](https://github.com/MajorTanya)) ([#1106](https://github.com/mihonapp/mihon/pull/1106))
- Respect privacy settings in extension update notification ([@Animeboynz](https://github.com/Animeboynz)) ([#1156](https://github.com/mihonapp/mihon/pull/1156))
- Hide keyboard when a Tracker SearchResultItem is clicked ([@Animeboynz](https://github.com/Animeboynz)) ([#1168](https://github.com/mihonapp/mihon/pull/1168))
- Enable 'Split Tall Images' by default ([@Smol-Ame](https://github.com/Smol-Ame)) ([#1185](https://github.com/mihonapp/mihon/pull/1185))
- Ignore "intent://" urls on webview ([@bapeey](https://github.com/bapeey)) ([#1193](https://github.com/mihonapp/mihon/pull/1193))
- Make reader chapter navigator slightly wider on small screens (p) ([#1202](https://github.com/mihonapp/mihon/pull/1202))
- Re-enable fetching chapters list for entries with licenced status ([@Animeboynz](https://github.com/Animeboynz)) ([#1230](https://github.com/mihonapp/mihon/pull/1230))
- Change casing for Extention Repos String ([@Animeboynz](https://github.com/Animeboynz)) ([#1248](https://github.com/mihonapp/mihon/pull/1248))
- Retain remote last chapter read if it's higher than the local one for EnhancedTracker ([@brewkunz](https://github.com/brewkunz)) ([#1301](https://github.com/mihonapp/mihon/pull/1301))
- Adjust expandable fab animation (p) ([`eb6092b`](https://github.com/mihonapp/mihon/commit/eb6092bd0cfa09694985a8bafdd8bbf2815190a1))
- "Invalidate downloads index" to "Reindex downloads" ([@AntsyLich](https://github.com/AntsyLich)) ([`d2afbfe`](https://github.com/mihonapp/mihon/commit/d2afbfe4ede283076aae40633c79c3f90b4390e7))

### Improved
- Reader performance
  - Avoid unnecessary copying when processing reader image ([@FooIbar](https://github.com/FooIbar)) ([#691](https://github.com/mihonapp/mihon/pull/691))
  - Significantly improve performance when loading extremely long images in long strip mode ([@FooIbar](https://github.com/FooIbar)) ([#692](https://github.com/mihonapp/mihon/pull/692))
  - Use `Bitmap.Config.HARDWARE` if possible to improve image loading speed ([@wwww-wwww](https://github.com/wwww-wwww)) ([#687](https://github.com/mihonapp/mihon/pull/687))
  - Improve preloading in long strip mode ([@FooIbar](https://github.com/FooIbar)) ([#1076](https://github.com/mihonapp/mihon/pull/1076))
- Performance when looking up specific files ([@raxod502](https://github.com/raxod502)) ([#728](https://github.com/mihonapp/mihon/pull/728))
- Chapter number parsing ([@Naputt1](https://github.com/Naputt1)) ([`6a80305`](https://github.com/mihonapp/mihon/commit/6a80305d6c572da6c08c0c69f5c25ff26ecf7383))
- Error message on restoring if backup decoding fails ([@vetleledaal](https://github.com/vetleledaal)) ([#1056](https://github.com/mihonapp/mihon/pull/1056))

### Removed
- Legacy download folder names no longer supported ([@AntsyLich](https://github.com/AntsyLich)) ([`e55e5f6`](https://github.com/mihonapp/mihon/commit/e55e5f6f64f872475d370d6ce0c186e2601776e4))
- Remove legacy broken source and history backup ([@AntsyLich](https://github.com/AntsyLich)) ([`518abf0`](https://github.com/mihonapp/mihon/commit/518abf032ccb9bb45d197927be2a5faca4167d29))
- Remove more unnecessary permissions from Firebase dependency ([@AntsyLich](https://github.com/AntsyLich)) ([`02af9b1`](https://github.com/mihonapp/mihon/commit/02af9b1acf9f590d29560bc3fc90d206e8e6e1af))
  - Fix mishap in `02af9b1` ([@AntsyLich](https://github.com/AntsyLich)) ([`f22767d`](https://github.com/mihonapp/mihon/commit/f22767d863a0fa001f93f24092cd5ade87350502))

### Fixed
- Extracting `ComicInfo.xml` from local source archives ([@FooIbar](https://github.com/FooIbar)) ([#325](https://github.com/mihonapp/mihon/pull/325))
- Chapter download indicator ([@ivaniskandar](https://github.com/ivaniskandar)) ([`d8b9a9f`](https://github.com/mihonapp/mihon/commit/d8b9a9f593911569ff2bceb49b4f020978d0d2e1))
- Issues with shizuku in a multi user setup ([@Redjard](https://github.com/Redjard)) ([#494](https://github.com/mihonapp/mihon/pull/494))
- Fix reader page image not being decoded until it's visible ([@FooIbar](https://github.com/FooIbar)) ([#563](https://github.com/mihonapp/mihon/pull/563))
- Reader chapter progress slider visuals ([@FooIbar](https://github.com/FooIbar)) ([#674](https://github.com/mihonapp/mihon/pull/674))
- Extension being marked as not installed instead of untrusted after updating with private installer ([@AntsyLich](https://github.com/AntsyLich)) ([`2114514`](https://github.com/mihonapp/mihon/commit/21145144cdf550aa775047603e06e261951ebc42))
- Extension update counter not updating due to extension being marked as untrusted ([@AntsyLich](https://github.com/AntsyLich)) ([`2114514`](https://github.com/mihonapp/mihon/commit/21145144cdf550aa775047603e06e261951ebc42))
- `Key "extension-XXX-YYY" was already used` crash ([@AntsyLich](https://github.com/AntsyLich)) ([`2114514`](https://github.com/mihonapp/mihon/commit/21145144cdf550aa775047603e06e261951ebc42))
- Navigation layout tap zones shifting after zooming out in webtoon readers ([@FooIbar](https://github.com/FooIbar)) ([#767](https://github.com/mihonapp/mihon/pull/767))
- Some extension not loading due to missing classes ([@AwkwardPeak7](https://github.com/AwkwardPeak7)) ([#783](https://github.com/mihonapp/mihon/pull/783))
- Theme colors in accordance to upstream changes ([@CrepeTF](https://github.com/CrepeTF), [@AntsyLich](https://github.com/AntsyLich)) ([#766](https://github.com/mihonapp/mihon/pull/766), [#963](https://github.com/mihonapp/mihon/pull/963), [#976](https://github.com/mihonapp/mihon/pull/976), [9a34ace](https://github.com/mihonapp/mihon/commit/9a34ace09c66274e6c2b3f9446058a0fa99d4bd0))
- Crash when requesting folder access on non-conforming devices ([@mainrs](https://github.com/mainrs)) ([#726](https://github.com/mihonapp/mihon/pull/726))
- Fix unexpected skips in strong skipping mode ([@FooIbar](https://github.com/FooIbar)) ([#940](https://github.com/mihonapp/mihon/pull/940))
- Bugged color for Date/Scanlator in chapter list for read chapters ([@ivaniskandar](https://github.com/ivaniskandar)) ([`15d9992`](https://github.com/mihonapp/mihon/commit/15d999229fcce865001d5fa77d0163e6e80e38db))
- Categories having same `order` after restoring backup ([@Cologler](https://github.com/Cologler)) ([`119bcbf`](https://github.com/mihonapp/mihon/commit/119bcbf8ed2415664922ea77fadf0da1165d1732))
- Filter by "Tracking" temporarily stuck after signing out of tracker ([@AntsyLich](https://github.com/AntsyLich)) ([#987](https://github.com/mihonapp/mihon/pull/987))
  - Fix login prompts despite being logged in to trackers in Manga screen ([@AntsyLich](https://github.com/AntsyLich)) ([`cbcd8bd`](https://github.com/mihonapp/mihon/commit/cbcd8bd6682023f728568f2b44da26124618aed7))
- JXL image downloading and loading ([@FooIbar](https://github.com/FooIbar)) ([#993](https://github.com/mihonapp/mihon/pull/993))
- Crash when using `%` in category name ([@Animeboynz](https://github.com/Animeboynz), [@FooIbar](https://github.com/FooIbar)) ([#1030](https://github.com/mihonapp/mihon/pull/1030))
- Fix item disappearing when fast scrolling ([@cuong-tran](https://github.com/cuong-tran)) ([#1035](https://github.com/mihonapp/mihon/pull/1035))
- Library is backed up while being disabled ([@AntsyLich](https://github.com/AntsyLich)) ([`56fb4f6`](https://github.com/mihonapp/mihon/commit/56fb4f62a152e87a71892aa68c78cac51a2c8596))
- Crash on list with only sticky header ([@cuong-tran](https://github.com/cuong-tran)) ([#1083](https://github.com/mihonapp/mihon/pull/1083))
- Crash when trying to clear cookies of some source ([@FooIbar](https://github.com/FooIbar)) ([#1084](https://github.com/mihonapp/mihon/pull/1084))
- MAL search results not showing start dates ([@MajorTanya](https://github.com/MajorTanya)) ([#1098](https://github.com/mihonapp/mihon/pull/1098))
- Android SDK 35 API collision ([@AntsyLich](https://github.com/AntsyLich)) ([`fdb9617`](https://github.com/mihonapp/mihon/commit/fdb96179c6373eb0a8e7d6daea671a315d5ce5f0))
- Manga next update calculation when considering custom fetch interval ([@cuong-tran](https://github.com/cuong-tran)) ([#1206](https://github.com/mihonapp/mihon/pull/1206))
- WheelPicker Manual Input ([@Animeboynz](https://github.com/Animeboynz)) ([#1209](https://github.com/mihonapp/mihon/pull/1209))
- EnhancedTracker not auto binding when adding manga to library ([@brewkunz](https://github.com/brewkunz)) ([#1298](https://github.com/mihonapp/mihon/pull/1298))
- Step count in settings slider ([@abdurisaq](https://github.com/abdurisaq)) ([#1356](https://github.com/mihonapp/mihon/pull/1356))
- Freezing in some screens due to blocking call ([@cuong-tran](https://github.com/cuong-tran)) ([#1364](https://github.com/mihonapp/mihon/pull/1364))
- Crash when removing non-existent tracked entry from tracker ([@cuong-tran](https://github.com/cuong-tran)) ([#1380](https://github.com/mihonapp/mihon/pull/1380))

### Other
- Code cleanup
  - Minor refactor of theming when expressions ([@MajorTanya](https://github.com/MajorTanya)) ([#396](https://github.com/mihonapp/mihon/pull/396))
  - Inside `WorkerInfoScreen` ([@AntsyLich](https://github.com/AntsyLich)) ([`5aec8f8`](https://github.com/mihonapp/mihon/commit/5aec8f8018236a38106483da08f9cbc28261ac9b))
  - Inside `ChapterDownloadIndicator`, `MangaChapterListItem` ([@AntsyLich](https://github.com/AntsyLich)) ([`b7e091d`](https://github.com/mihonapp/mihon/commit/b7e091d5d039e00cababc7daf555280df6cf9c03))
  - MangaCoverFetcher ([@ivaniskandar](https://github.com/ivaniskandar)) ([`1365695`](https://github.com/mihonapp/mihon/commit/13656959ae0606736f6ca9eb62699dc23e467c2f))
- Cleanup `LibraryScreenModel` `LibraryMap.applySort` and some more ([@AntsyLich](https://github.com/AntsyLich)) ([`2beb89d`](https://github.com/mihonapp/mihon/commit/2beb89d53163a6d288f8acdebe0f5d26fea8ab3e))
- Address `overridePendingTransition` deprecation ([@MajorTanya](https://github.com/MajorTanya)) ([#410](https://github.com/mihonapp/mihon/pull/410))
- Prioritize extension classes and files over app ([@beer-psi](https://github.com/beer-psi)) ([#433](https://github.com/mihonapp/mihon/pull/433))
- Use compose pager implementation ([@ivaniskandar](https://github.com/ivaniskandar)) ([`84984ef`](https://github.com/mihonapp/mihon/commit/84984ef7e1d7242924120cd2f171cb9dd75bc916))
- Switch to coil3 from coil2 ([@ivaniskandar](https://github.com/ivaniskandar)) ([`f72b6e4`](https://github.com/mihonapp/mihon/commit/f72b6e4d7c1f2f93d705402e4d80c94160bef54d))
  - Fix GIF not playing ([@jobobby04](https://github.com/jobobby04)) ([`59bedb3`](https://github.com/mihonapp/mihon/commit/59bedb33ff59ad5db1df2e93567a2266fb63eacc))
- Accommodate db for sync support ([@kaiserbh](https://github.com/kaiserbh)) ([#450](https://github.com/mihonapp/mihon/pull/450))
- Fix webtoon last visible item position calculation ([@FooIbar](https://github.com/FooIbar)) ([#562](https://github.com/mihonapp/mihon/pull/562))
- Migrate from `com.google.accompanist:accompanist-webview` to `io.github.kevinnzou:compose-webview` ([@sirlag](https://github.com/sirlag)) ([#569](https://github.com/mihonapp/mihon/pull/569))
- Rewrite migrations ([@ghostbear](https://github.com/ghostbear)) ([#577](https://github.com/mihonapp/mihon/pull/577))
  - Further improve migration ([@ghostbear](https://github.com/ghostbear)) ([#588](https://github.com/mihonapp/mihon/pull/588))
  - Fix migrations not running ([@ghostbear](https://github.com/ghostbear)) ([#604](https://github.com/mihonapp/mihon/pull/604))
  - Fix MigratorTest after updating to Kotlin 2 ([@cuong-tran](https://github.com/cuong-tran)) ([#896](https://github.com/mihonapp/mihon/pull/896))
  - Add MigratorTest to build script ([@cuong-tran](https://github.com/cuong-tran)) ([#896](https://github.com/mihonapp/mihon/pull/896))
  - Fix UI freeze after migration ([@AntsyLich](https://github.com/AntsyLich)) ([`3f1d28c`](https://github.com/mihonapp/mihon/commit/3f1d28c3833e6b868152149ed02b3fb8c54eccef))
  - Fix some migrations never running ([@MajorTanya](https://github.com/MajorTanya), [@AntsyLich](https://github.com/AntsyLich)) ([#1030](https://github.com/mihonapp/mihon/pull/1030))
- Add ProGuard rule to keep `mihon` namespace classes ([@MajorTanya](https://github.com/MajorTanya)) ([#605](https://github.com/mihonapp/mihon/pull/605))
- Use gradle plugins to share build configuration instead of subprojects ([@AntsyLich](https://github.com/AntsyLich)) ([`e448e40`](https://github.com/mihonapp/mihon/commit/e448e40406e8d9916120a278e42829a6f1b25a7a))
- Remove dependency on compose material 2 components ([@AntsyLich](https://github.com/AntsyLich)) ([`fb94230`](https://github.com/mihonapp/mihon/commit/fb9423028eb017c110cb805f2d0601e5b02e50f9))
- Upload PR build artifacts to GitHub ([@FooIbar](https://github.com/FooIbar)) ([#941](https://github.com/mihonapp/mihon/pull/941))
- Refactor archive support with libarchive ([@FooIbar](https://github.com/FooIbar)) ([#949](https://github.com/mihonapp/mihon/pull/949))
  - Add safeguard to prevent ArchiveInputStream from being closed twice ([@null2264](https://github.com/null2264)) ([#967](https://github.com/mihonapp/mihon/pull/967))
  - Move archive related code to :core:archive ([@AntsyLich](https://github.com/AntsyLich)) ([`bd7b354`](https://github.com/mihonapp/mihon/commit/bd7b35419861df6d426d6ec0a188391910d0f615))
- Replace detekt with ktlint via spotless ([@AntsyLich](https://github.com/AntsyLich)) ([#1130](https://github.com/mihonapp/mihon/pull/1130), [#1136](https://github.com/mihonapp/mihon/pull/1136), [#1138](https://github.com/mihonapp/mihon/pull/1138))
  - Refrain from running spotless on weblate files ([@AntsyLich](https://github.com/AntsyLich)) ([`32d2c2a`](https://github.com/mihonapp/mihon/commit/32d2c2ac1bc224cbda2f09a4023d7d120ea0e954))
- Use feature flags in compose compiler plugin ([@AntsyLich](https://github.com/AntsyLich)) ([`8f9a325`](https://github.com/mihonapp/mihon/commit/8f9a325895bb7b94c2ec92dd969094fc30b3b5e2))
- PagerPageHolder: lazy init loading indicator ([@AntsyLich](https://github.com/AntsyLich), [@ivaniskandar](https://github.com/ivaniskandar)) ([`a45eb5e`](https://github.com/mihonapp/mihon/commit/a45eb5e5288159dbbbbb5f92140ce0dd32a8f3ab))
- Collect MangaScreen state with lifecycle ([@AntsyLich](https://github.com/AntsyLich), [@ivaniskandar](https://github.com/ivaniskandar)) ([`03eb756`](https://github.com/mihonapp/mihon/commit/03eb756ecba0692d88d3a76254afc4c157fa225b))
- Add stable marker to Manga data class ([@AntsyLich](https://github.com/AntsyLich), [@ivaniskandar](https://github.com/ivaniskandar)) ([`03eb756`](https://github.com/mihonapp/mihon/commit/03eb756ecba0692d88d3a76254afc4c157fa225b))
- Use DTOs to parse tracking API responses ([@MajorTanya](https://github.com/MajorTanya)) ([#1103](https://github.com/mihonapp/mihon/pull/1103))
  - Fix Kitsu ratingTwenty being typed as String ([@MajorTanya](https://github.com/MajorTanya)) ([#1191](https://github.com/mihonapp/mihon/pull/1191))
  - Fix Kitsu `synopsis` nullability ([@MajorTanya](https://github.com/MajorTanya)) ([#1233](https://github.com/mihonapp/mihon/pull/1233))
  - Fix AniList `ALSearchItem.status` nullibility ([@Secozzi](https://github.com/Secozzi)) ([#1297](https://github.com/mihonapp/mihon/pull/1297))
- Migrate some classpaths to gradle plugins ([@AntsyLich](https://github.com/AntsyLich)) ([`fc1c804`](https://github.com/mihonapp/mihon/commit/fc1c804bfda1d76c0399bbb6214e75b3def951cc))
- Add crashlytics to standard builds ([@AntsyLich](https://github.com/AntsyLich)) ([`3c611b9`](https://github.com/mihonapp/mihon/commit/3c611b95fb79e5ac972019b76c7b24f46a3087fd))
- Switch to stable compose ([@AntsyLich](https://github.com/AntsyLich)) ([`2baffa6`](https://github.com/mihonapp/mihon/commit/2baffa62cade1abd978d5fd03151b47fc87fd31e))
- Switch from inorichi injekt to kohesive Injekt ([@AntsyLich](https://github.com/AntsyLich)) ([#1205](https://github.com/mihonapp/mihon/pull/1205))
  - Use custom injekt register with inorichi patch ([@AntsyLich](https://github.com/AntsyLich)) ([`83fd474`](https://github.com/mihonapp/mihon/commit/83fd4746eda1b99f35292b0c2211e606a421b3eb))
- Use TextFieldState in BasicTextField where applicable (p) ([#1201](https://github.com/mihonapp/mihon/pull/1201))
- Bump NDK version ([@AntsyLich](https://github.com/AntsyLich)) ([#1203](https://github.com/mihonapp/mihon/pull/1203))
- Move firebase permission removal to standard flavor ([@AntsyLich](https://github.com/AntsyLich)) ([`be671b4`](https://github.com/mihonapp/mihon/commit/be671b42cefd70180644e01bb065a18cb7701bf9))
- Adjust distinct checker in WidgetManager and run on default dispatcher (p) ([`9b8ab6a`](https://github.com/mihonapp/mihon/commit/9b8ab6acc25a5f99c9c5eebf9cc250975931c57c))
- Update resources exclusion rules (p) ([`481cfed`](https://github.com/mihonapp/mihon/commit/481cfedf08576cecfbb35616837bd8f627d8f959))
- Bump compile sdk to 35 (p) ([`37419cd`](https://github.com/mihonapp/mihon/commit/37419cdc26c2b5c4f8583fc2ba439b08fab42856))
- ChapterNavigator: dispatch page change only when needed (p) ([`f84d9a0`](https://github.com/mihonapp/mihon/commit/f84d9a08b4af768b1e9920c43cc445c86f5427fc))
- Remove usage of deprecated accompanist SystemUiController ([@AntsyLich](https://github.com/AntsyLich)) ([`2ba3f06`](https://github.com/mihonapp/mihon/commit/2ba3f0612c08c7021fed2f6d96cd538da2f34a13))
- Run PR check when base strings are changed ([@AntsyLich](https://github.com/AntsyLich)) ([`4051f18`](https://github.com/mihonapp/mihon/commit/4051f180a2e36e8a2cde6c55f0bea7952fdc4704))
  - Fix PR build check ([@AntsyLich](https://github.com/AntsyLich)) ([`9503082`](https://github.com/mihonapp/mihon/commit/9503082d44b5bd868ee1bfc42741dc978d1d9047))
- Cleanup .gitignore files ([@AntsyLich](https://github.com/AntsyLich)) ([`afa5002`](https://github.com/mihonapp/mihon/commit/afa50029882655af8d5eea40aed7644fce4564d8))
- Pass uncaught exception to default handler in GlobalExceptionHandler (so it's reported to crashlytics) ([@AntsyLich](https://github.com/AntsyLich)) ([`f3a2f56`](https://github.com/mihonapp/mihon/commit/f3a2f566c8a09ab862758ae69b43da2a2cd8f1db))

## [v0.16.5] - 2024-04-09
### Added
- Relative date for up to a week in the future ([@sirlag](https://github.com/sirlag)) ([#415](https://github.com/mihonapp/mihon/pull/415))
- Advance setting to install custom color profiles ([@wwww-wwww](https://github.com/wwww-wwww)) ([#523](https://github.com/mihonapp/mihon/pull/523))

### Changed
- Permanently enable 32-bit color mode ([@wwww-wwww](https://github.com/wwww-wwww)) ([#523](https://github.com/mihonapp/mihon/pull/523))

### Fixed
- Wrong dates in Updates and History tab due to time zone issues ([@sirlag](https://github.com/sirlag)) ([#402](https://github.com/mihonapp/mihon/pull/402))
  - Fix extra date header introduced by parent PR ([@sirlag](https://github.com/sirlag)) ([#415](https://github.com/mihonapp/mihon/pull/415))
  - Fix build time in about screen displayed in UTC ([@AntsyLich](https://github.com/AntsyLich)) ([`aed53d3`](https://github.com/mihonapp/mihon/commit/aed53d3bdc85ce0e899fbb90b9f9cad0f1b86480))
- App infinitely retries tracker update instead of failing after 3 tries ([@MajorTanya](https://github.com/MajorTanya)) ([#411](https://github.com/mihonapp/mihon/pull/411))
- Crash on Pixel devices (was introduced due to compose update) ([@AntsyLich](https://github.com/AntsyLich)) ([`ab06720`](https://github.com/mihonapp/mihon/commit/ab067209661eceefc04c65f6bdbfcaa8a1264651))
- Crash when opening some heif/heic images ([@az4521](https://github.com/az4521)) ([#466](https://github.com/mihonapp/mihon/pull/466))
- Crash when putting app in background while track date selection dialog is open ([@ivaniskandar](https://github.com/ivaniskandar)) ([`c348fac`](https://github.com/mihonapp/mihon/commit/c348fac78fac479fb123bd617c01c78b9ca851d5))
- Dates for saved images not following the specification (fixes date issue mainly on Samsung devices) ([@MajorTanya](https://github.com/MajorTanya)) ([#552](https://github.com/mihonapp/mihon/pull/552))
- Colors getting distorted when opening CMYK jpeg images ([@wwww-wwww](https://github.com/wwww-wwww)) ([#523](https://github.com/mihonapp/mihon/pull/523))

## [v0.16.4] - 2024-02-27
### Changed
- Don't include custom user agent for MAL (circumvents MAL block) ([@AntsyLich](https://github.com/AntsyLich)) ([`085ad8d`](https://github.com/mihonapp/mihon/commit/085ad8d44637c375a8ed24aba3a6f75f5b0cc9ee))

## [v0.16.3] - 2024-01-30
### Added
- Copy extension debug info when clicking logo or name in the extension details screen ([@MajorTanya](https://github.com/MajorTanya)) ([#271](https://github.com/mihonapp/mihon/pull/271))

### Changed
- Hide display cutoff setting in reader settings sheet if fullscreen is disabled ([@Riztard](https://github.com/Riztard)) ([#241](https://github.com/mihonapp/mihon/pull/241))
- Library update error filename to `mihon_update_errors.txt` from `tachiyomi_update_errors.txt` ([@mjishnu](https://github.com/mjishnu)) ([#253](https://github.com/mihonapp/mihon/pull/253))

### Fixed
- Bottom sheet UI issues on non-tablet devices ([@theolm](https://github.com/theolm)) ([#182](https://github.com/mihonapp/mihon/pull/182))
- Crash when switching screen while a list is scrolling ([@theolm](https://github.com/theolm)) ([#272](https://github.com/mihonapp/mihon/pull/272))
- Newly installed extensions not being recognized by Mihon ([@AwkwardPeak7](https://github.com/AwkwardPeak7)) ([#275](https://github.com/mihonapp/mihon/pull/275))
- Failing to refresh MAL token being inferred as token expiration ([@AntsyLich](https://github.com/AntsyLich)) ([`0f4de03`](https://github.com/mihonapp/mihon/commit/0f4de03d7a77b52490dc9a95e96a308b93b26e4f))

### Other
- Add `detekt` (kotlin code analyzer) to the project ([@theolm](https://github.com/theolm)) ([#216](https://github.com/mihonapp/mihon/pull/216))

## [v0.16.2] - 2024-01-28
### Changed
- Backup now contains scanlator filter of a series ([@jobobby04](https://github.com/jobobby04)) ([#166](https://github.com/mihonapp/mihon/pull/166))
- App icon scaling ([@AntsyLich](https://github.com/AntsyLich)) ([`26815c7`](https://github.com/mihonapp/mihon/commit/26815c7356111394665467c1e81255ac9ee33c1a))
- Tracker OAuth client to Mihon's (fixes login issue for Shikimori tracker) ([@AntsyLich](https://github.com/AntsyLich)) ([`e3f33e2`](https://github.com/mihonapp/mihon/commit/e3f33e24f5e928ac8a85d1f500fd42d4715fc6b5))
- Tracker user agents ([@AntsyLich](https://github.com/AntsyLich), [@kitsumed](https://github.com/kitsumed)) ([`e3f33e2`](https://github.com/mihonapp/mihon/commit/e3f33e24f5e928ac8a85d1f500fd42d4715fc6b5))
- Crash log filename to `mihon_crash_logs.txt` from `tachiyomi_crash_logs.txt` ([@MajorTanya](https://github.com/MajorTanya)) ([#234](https://github.com/mihonapp/mihon/pull/234))
- Don't try to refresh MAL token after refresh token expires ([@AntsyLich](https://github.com/AntsyLich)) ([`32188f9`](https://github.com/mihonapp/mihon/commit/32188f9f65009a18250674ef1bd6e57d351c1fba))

### Fixed
- "Flash screen on page change" making the screen full black ([@AntsyLich](https://github.com/AntsyLich)) ([`38d6ab8`](https://github.com/mihonapp/mihon/commit/38d6ab80ce868707829dbc81de4170afe3c2f2a5))
- Faulty MangaUpdates score in database ([@AntsyLich](https://github.com/AntsyLich)) ([`a024218`](https://github.com/mihonapp/mihon/commit/a024218410953a389b8af4880fa7ae6cc30124a2))
- Updating extension not reflecting correctly ([@AntsyLich](https://github.com/AntsyLich)) ([`cb06898`](https://github.com/mihonapp/mihon/commit/cb068984303f811692531bf6f14902ae118d8ac7))
- Inconsistent button height in "Data and storage" for some languages ([@theolm](https://github.com/theolm)) ([#202](https://github.com/mihonapp/mihon/pull/202))
- Chapter not being marked as read locally when refreshing Enhanced Trackers ([@Secozzi](https://github.com/Secozzi)) ([#219](https://github.com/mihonapp/mihon/pull/219))

### Other
- Make `last_modified_at` field in database be `0` on insert ([@kaiserbh](https://github.com/kaiserbh)) ([#113](https://github.com/mihonapp/mihon/pull/113))
- Remove usage of `.not()` where possible in code ([@AntsyLich](https://github.com/AntsyLich)) ([`3940740`](https://github.com/mihonapp/mihon/commit/39407407f282dbb7fa972b12053c26b3e3bd66d8))
- Use type-safe project accessors ([@theolm](https://github.com/theolm)) ([#194](https://github.com/mihonapp/mihon/pull/194))
- Legacy tracker model properties now has the same type as the domain ones ([@AntsyLich](https://github.com/AntsyLich)) ([#245](https://github.com/mihonapp/mihon/pull/245))

## [v0.16.1] - 2024-01-18
### Changed
- Branding to Mihon (for references we missed) ([@AntsyLich](https://github.com/AntsyLich)) ([`6539406`](https://github.com/mihonapp/mihon/commit/653940613d661eb371aab3b3c3a8181e4e308c43))
- Preview builds are now called Beta builds ([@AntsyLich](https://github.com/AntsyLich)) ([`3c3a1cd`](https://github.com/mihonapp/mihon/commit/3c3a1cd448ab1f653ddd12b2afe0cba38968d1b9))

### Fixed
- App icon not following the [specification](https://developer.android.com/develop/ui/views/launch/icon_design_adaptive) ([@AntsyLich](https://github.com/AntsyLich)) ([`1849715`](https://github.com/mihonapp/mihon/commit/18497154183356bb0d469b27827f9f7d6b7a3130))
- MangaUpdates default score being set to -1.0 ([@AntsyLich](https://github.com/AntsyLich)) ([`99fd273`](https://github.com/mihonapp/mihon/commit/99fd2731f5d9d374700e89fa67d4d5bf611bbafa))

## [v0.16.0] - 2024-01-16
### Changed
- Branding to Mihon ([@AntsyLich](https://github.com/AntsyLich))
- Minimum supported Android version to 8 ([@AntsyLich](https://github.com/AntsyLich)) ([`dfb3091`](https://github.com/mihonapp/mihon/commit/dfb3091e380dda3e9bfb64bf5c9a685cf3a03d0e))

[unreleased]: https://github.com/mihonapp/mihon/compare/v0.20.0...main
[v0.20.0]: https://github.com/mihonapp/mihon/compare/v0.19.9...v0.20.0
[v0.19.9]: https://github.com/mihonapp/mihon/compare/v0.19.8...v0.19.9
[v0.19.8]: https://github.com/mihonapp/mihon/compare/v0.19.7...v0.19.8
[v0.19.7]: https://github.com/mihonapp/mihon/compare/v0.19.6...v0.19.7
[v0.19.6]: https://github.com/mihonapp/mihon/compare/v0.19.5...v0.19.6
[v0.19.5]: https://github.com/mihonapp/mihon/compare/v0.19.4...v0.19.5
[v0.19.4]: https://github.com/mihonapp/mihon/compare/v0.19.3...v0.19.4
[v0.19.3]: https://github.com/mihonapp/mihon/compare/v0.19.2...v0.19.3
[v0.19.2]: https://github.com/mihonapp/mihon/compare/v0.19.1...v0.19.2
[v0.19.1]: https://github.com/mihonapp/mihon/compare/v0.19.0...v0.19.1
[v0.19.0]: https://github.com/mihonapp/mihon/compare/v0.18.0...v0.19.0
[v0.18.0]: https://github.com/mihonapp/mihon/compare/v0.17.1...v0.18.0
[v0.17.1]: https://github.com/mihonapp/mihon/compare/v0.17.0...v0.17.1
[v0.17.0]: https://github.com/mihonapp/mihon/compare/v0.16.5...v0.17.0
[v0.16.5]: https://github.com/mihonapp/mihon/compare/v0.16.4...v0.16.5
[v0.16.4]: https://github.com/mihonapp/mihon/compare/v0.16.3...v0.16.4
[v0.16.3]: https://github.com/mihonapp/mihon/compare/v0.16.2...v0.16.3
[v0.16.2]: https://github.com/mihonapp/mihon/compare/v0.16.1...v0.16.2
[v0.16.1]: https://github.com/mihonapp/mihon/compare/v0.16.0...v0.16.1
[v0.16.0]: https://github.com/mihonapp/mihon/compare/a9c7cbf...v0.16.0
