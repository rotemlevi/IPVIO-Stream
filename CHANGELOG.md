# Changelog

## Unreleased

- Live TV: "10 seconds back" on a channel without a local buffer now plays the archive from the right moment on providers with a "shift" archive (`?utc=`). Before, the show was opened at its start and the player then jumped to the offset, which these servers cannot do (their archive is a short moving window, like live): playback hung on "Connection stalled – retrying" and ended on the live picture. The start time now goes into the archive address instead. Seeking inside a show from such an archive (Left/Right, fast forward/rewind keys, digit keys, the timeline) now reopens the archive at the target time, and the timeline shows the position in the show instead of the server's short window. Xtream and Flussonic archives are unchanged (T-400). Old behaviour reproduced on an Android TV 14 emulator; the fixed build is not device tested yet
- Live TV (HLS): channels whose stream has no IDR frames (common for broadcast channels relayed by IPTV providers) now start playing. Before, the picture never appeared, "Connection stalled – retrying" repeated and the channel finally showed "This channel no longer exists at the provider". The player now also accepts I-frames that are not IDR frames as a starting point. Other streams start as before (T-109, B-046). Device tested on NVIDIA SHIELD (Android 11) and an Android TV 14 emulator

## 1.5.5 (versionCode 21)

- New app icon and TV banner: a remote with a play button and colour keys in a neon frame, with calmer keys and no glow around the remote. The banner shows the logo with "IPVIO". The same logo now also appears inside the app (sidebar, home screen, loading screen) (T-108). Not built, not device tested yet

## 1.5.4 (versionCode 20)

- Home (Big preview): the start page now opens like the reference picture: big picture with a smaller title, and the Live TV row directly under the buttons (the quick tiles are gone in this mode). While a trailer plays on the home screen and no key is pressed for 3 seconds, everything fades out except "Watch now" and "Stop trailer"; any key brings it back. The home trailer fills the screen, centred; Back stops it. Poster cards are smaller (8 per row), sit lower with a gap to the bottom, and the cover fills the whole screen. Classic is unchanged (T-107, B-045). Not built, not device tested yet
- Settings > View: "Start page" can be set to "Big preview" (default, the new home screen) or "Classic" (the home screen as before: bigger titles, no preview in Continue watching, My list, Recently watched and Live TV, no live preview). Translated into all app languages (drafted, not reviewed by native speakers) (T-106, B-044). Not built, not device tested yet
- Home "Live TV" cards show the last picture you saw of the channel (taken while it plays), with a LIVE badge; the big preview shows it until the channel preview plays. Without a picture the logo is shown as before. The pictures are kept in the app's cache, at most 200 (T-105, B-043). Not built, not device tested yet
- Home: Live TV channels in the big preview. Selecting a channel in the "Live TV" row shows what is on now (time, progress, next show), and after a short rest the channel plays without sound in the big picture. The preview stops before the player starts, when you leave the home screen and when the app goes to the background; not with "Weak device" (T-104, B-042). Not built, not device tested yet
- Home, Movies and Series: the big preview of the selected title stays while you move through any title row (also Continue watching, My list and Recently watched), with a smaller title and up to three lines of description. Titles without TMDB pictures show the provider's cover instead of a dark area. "Trailer on the home screen" is now on unless you switched it off (T-103, B-041). Not built, not device tested yet
- Removed: the "Reload playlist" button in Settings > Diagnostics. It did the same as "Reload active playlist" in Settings > Playlists, which stays. Diagnostics still shows the status of a running load (maintainer decision, T-102). Not built, not device tested yet
- Sports Hub: games find their channel more often. The TV guide of every channel is now compared with the games (before: only the first channels of the list), team names also match in other languages and spellings (for example "Köln" for "Cologne", "Man Utd", "Muenchen"), and a show at the kick-off time that names one team is enough (T-101, B-040). Not built, not device tested yet
- The same movie or series in several languages is now one card: rows, "Popular", genres, Top lists, categories and search show it once, in the app language when it exists. The other languages are on the detail page ("Source" for movies, "Language" for series), and the "Language" filter in Movies and Series shows the version in that language. Playback never changes the language by itself. History, progress and "My list" keep working (T-099, B-038). Not built, not device tested yet
- Movies and Series categories page: "Playlist" choice with a checkbox per playlist, the same as on the Movies and Series home screen (T-098, B-037). Not built, not device tested yet
- Settings > Playlists and Settings > Diagnostics: "Reload" shows a live status below the buttons ("Loading playlist", step, progress, then "Done") (T-100, B-039). Not built, not device tested yet
- Settings > General > Device performance: picking "Weak device" by hand also switches Movies and Series to the Grid view; it can be switched back. "Automatic" never changes the view (T-097, B-036). Not built, not device tested yet
- Smoother menus: background work (genre detection, search index, TV guide download, update check, Trakt sync, sports alerts, other playlists) waits while the remote is in use and runs in short calm moments; the start jobs run one after the other in a fixed order. The home screen takes new genre data over only after 8 s without a key, so rows no longer change while you move through them. On weak devices the genre detection makes fewer requests at once. Cards, category tiles, the Movies and Series screens, the loading skeleton and the player screen redraw less (T-096, B-035). Not built, not device tested yet
- Fixed: 1.5.3 could close by itself right after the playlist had loaded (Fire TV and Android). The diagnostics log was written by the playlist load and, at the same moment, by the download engine started while the sidebar was drawn. The log is now written on the main thread only, and the sidebar no longer starts the download engine while it is drawn (T-095, B-034). Not built, not device tested yet
- Internal: guided full app audit in stages (`/app-audit`). T-094. No app change.
- TV guide: the guide is stored on the device and shown right after a start; the guide file is downloaded again only when the stored copy is older than 12 hours, the guide address or the channels changed, or "Reload" is pressed in Settings > Live TV & guide. Before, the whole file was downloaded and read again at every start. A failed download keeps the shown guide (T-093, B-031). Not built, not device tested yet
- Live TV: short drop-outs are retried at once and quietly (only the loading circle); "Connection lost – retrying" appears from the third try. Falling behind the live picture jumps back without a message. A channel whose provider ends the stream regularly keeps reconnecting in long sessions (before: it stopped after 30 ends). A frozen live picture reconnects after 10 s instead of 15 s. Movies and episodes are unchanged (T-093, B-032). Not built, not device tested yet
- Start: covers, ratings and genre rows from the stored movie and series data appear a few seconds after the start instead of after up to a minute (T-093, B-033). Not built, not device tested yet
- Screens: a new screen is visible from its first frame with a short settle instead of fading in from black (T-093, B-033). Not built, not device tested yet
- Smoother use while loading: the playlist refresh at the start, the TV guide, the genre detection, the search index and the archive list run at a lower priority, and genres, search index and movie sources wait for a running playlist refresh instead of running twice. An error in such background work is written to Settings > Diagnostics instead of closing the app; a TV guide too large for the memory no longer closes the app (T-093). Not built, not device tested yet
- Google Drive: the stored sign-in is checked off the main thread at the start (T-093). Not built, not device tested yet
- Internal: project documentation brought in line with the code (feature register version, measured file sizes, next task ID). T-091. No app change.
- Internal: pre-release check (`/pre-release-check`): translations of new texts, signing digests, documentation, menu paths in the release notes. T-092. No app change.

## 1.5.3 (versionCode 19)
- Translations: the texts added after 1.5.2 (editing playlists on the phone, download location and moving the downloads, the year filter, the Stalker fields) only repeated the English text in every language except German and English; they now have real translations in all other languages (Turkish, Bosnian, Croatian, Serbian, Spanish, French, Italian, Dutch, Arabic, Polish, Chinese, Portuguese). Two texts had no row at all and showed German in every language (the "file is missing" label of a download and the instruction on the phone-edit screen). "Device ID 2 (optional)" showed English since the Stalker edit window was added because a draft row replaced its translations; the draft row is removed. Drafts, not checked by a native speaker
- Movies and Series (Cinema view): title, counter and filters now sit together in one card, and the filters are tiles (value with the setting name below) instead of round pills, and active filters appear as chips that can be removed with OK, the cover row is a little smaller so the detail area below has more room. The detail area itself is unchanged. Test branch, not device tested yet (T-079)
- Movies and Series: the Year filter popup is compact (300 dp, smaller buttons). After "From" or "To" the focus returns to that button. Confirming "To" applies the range and closes the popup. "To" can no longer be earlier than "From". Not device tested yet
- Movies: a category opened from the category page shows its name in a "Category" pill. Picking another category there replaces the list (it no longer narrows the first one). The Genre pill is unchanged (#27). Not device tested yet
- Live TV and Settings: "Combine seasons" is on for new installs; existing installs keep their setting (#151). Not device tested yet
- Diagnostics: the playlist load report has a second line with the memory side of the size check (Java heap, budget, size per language). Numbers only. Helps with "content too large" reports (#73). Not device tested yet
- Downloads: finished downloads stay in the Downloads list after an app restart, can be played and deleted. The app keeps its own list of finished downloads; a download whose file is gone is marked as missing (T-086, B-027). Not device tested yet
- Settings: holding Down at the end of a settings page stops there (B-014 fixed for remotes without a repeat count). Not device tested yet
- Downloads page: one row per series with its episodes below ("Show episodes"), and movies play from the row. Pausing and resuming is one button, so the focus stays on it and the label changes at once (B-025, T-085). Not device tested yet
- Series: back from the player opens the season and episode that played last (B-026, T-085). Not device tested yet
- Phone page: the content modes are in English (B-022). Not device tested yet
- Downloads: Settings > Storage > "Download location" chooses where the downloads are stored: internal storage or an SD card / USB stick, with the free space shown. Moving the downloads copies them, then the app restarts; if the copy fails, they stay where they were. Refused while something plays or downloads (T-084, B-024). Not device tested yet
- Playlists: a Stalker playlist is edited with its portal address, MAC address, serial number and device IDs in the edit window (T-083). Not device tested yet
- Diagnostics log: the playlist load steps (cache, parsed, stored list, load failed) are written to Settings > Diagnostics > Log, not only to the system log (T-083). Not device tested yet
- Stalker portals: after a load, the app asks the portal once for its programme guide and writes the answer shape to the diagnostics log. The guide is not shown yet (T-083). Not device tested yet
- Playlists: the main server (address, Xtream login) can be changed in the playlist edit window. The new address is checked first; the content mode, refresh plan, backup servers and other settings move with it. If the new address does not load, nothing changes (T-082). Not device tested yet
- Playlists: "Edit with phone" (Settings > Playlists, below "Reload active playlist" and "Reload playlist from scratch") opens a phone page with all playlists: name, address, backup servers and content can be changed with the four-digit code shown on the TV. The phone page is in English (T-082, B-021, B-022). Not device tested yet
- Phone page: a Stalker portal (portal address, MAC address, optional serial number and device IDs) can be sent from the phone, and Stalker playlists can be edited there (T-082). Not device tested yet
- Detail pages of movies and series: the page no longer moves to keep the focused button or episode in the middle (the T-074 centring is switched off there; lists elsewhere are unchanged). Not device tested yet (B-007)
- Movies and Series, list view: going back from the titles grid to the category list no longer makes the list jump once when the category is on screen (B-001). Not device tested yet
- Settings: holding Down at the last control stops there instead of jumping to the top; a new press of Down goes to the Back arrow (B-014). Not device tested yet
- Trakt sign-in on the phone (T-090): a failed try no longer ends the sign-in. A typing mistake, a busy Trakt or a lost connection can be retried with "Try again" without starting on the TV again; a second tap on "Send to TV" after a successful sign-in says "Signed in" instead of "not accepted"; the pasted text may have spaces or quotes or be the whole address of the helper page; the page names the reason (no open sign-in, ran out after 10 minutes, text from an older sign-in, Trakt refused or busy) and the log in Settings > Diagnostics shows the Trakt answer number. Not built, not device tested yet

## 1.5.2 (versionCode 18)
- Profiles: "Add profile" asks for an optional 4-digit PIN (entered twice). A profile with a PIN is locked: its PIN is asked when it is opened, and adult content is hidden there (B-018, T-078). Not device tested yet
- Sports Hub: the games of each league appear as soon as that league answers, instead of waiting for all leagues (B-017, T-077). Not device tested yet
- Live TV: genre rows (Sport, Movies, Documentaries, Kids, News, Music) can be moved up and down like the provider categories; the default order is unchanged (B-015, T-077). Not device tested yet
- Playlist lists opened from the top bar (Home, Movies, Series) close with Left or Right as well as Back (B-016). Not device tested yet
- Settings: the page moves only when a control is cut off; Down at the last control goes to the Back arrow next to the title (B-014). Not device tested yet
- Search: Up on the number row goes to the first recent search; search results show no "Movie"/"Series" word on the covers (B-013). Not device tested yet
- Movies: the same film from several provider entries (e.g. German and English title) is shown once in a category grid and in "Top rated" when the provider sends its TMDB id (or the title is already in the metadata cache). The playlist cache is rewritten once in the new format (version 7); the old cache still loads. Series not yet. Not device tested yet (B-012, T-076)
- Live TV categories: Up on the first category goes to the last one, and Down on the last goes to the first (before, Up did nothing and Down did not wrap). Same as the channel list. Not device tested yet (B-003)
- Movies and Series: Left from the titles grid goes back to the category you came from, not to a neighbouring category (regression fixed; same as Live TV). Not device tested yet (B-001)
- Trakt: new setting "Automatically sync" in the Trakt panel: at every app start, every 6 hours (the default, as before), every 12 hours, daily, weekly, or only when you tap "Sync now". The check runs when the app starts; if the app is not opened, nothing is read (T-075). Not device tested yet
- Sports Hub settings: "Live results" was listed twice; now once
- Trakt sign-in on the phone: the Trakt login opens in its own tab, so the code page stays open for the paste (the sign-in no longer fails with "not accepted" when the login ran in the same tab)
- Search placeholder is the short "Search..." (translated in each language)
- Search: picking a recent search keeps the focus in the search screen (it no longer jumps to the sidebar); on an empty category, Down from the category tiles reaches "Show all hits"
- Movie and series covers and hero: the kind word is gone, only the picture quality (FHD, 2K, SD) stays above the title, and nothing is shown when the quality is unknown
- Top rated: each TMDB title is shown once, the best-rated copy (T-073). Titles without a TMDB match are unchanged
- Focus scrolling: the focused row stays in the middle of the screen while you move through a list; at the start or end of a list the scroll stops and the focus moves to the edge (T-074). Not device tested yet
- New setting Settings > General > "Device performance" (T-070): "Automatic" (default) looks as before and on devices with little memory only starts invisible background work later; "Weak device" switches off animations, the background picture behind the home rows, the running slideshow bar, the poster preview and the focus shadow, uses smaller card images and builds the search index only when the search opens; "Strong device" switches everything on, also with little memory. The player buffer is not affected. Translations are drafts. Not measured, not device tested yet
- Speed (T-069): typing in the search no longer stalls with large playlists. The search for running shows ran over every channel and its TV guide on the main thread after each typing pause; it now runs in the background, and opening the search no longer builds a table of the whole playlist first. Not measured, not device tested yet
- Speed (T-069): Live TV, its start view, the player's channel list (Left), movie and series lists and category pages open without repeating work done on the last visit. Live TV with a playlist filter or private categories no longer recomputes its genre rows each time it opens. The "Language" filter of a title list is counted in the background. Not measured, not device tested yet
- Speed (T-069d): screen changes and focus steps are quicker. A new screen fades in for 160 ms with "Animations" set to "Normal" (before 380 ms) and 110 ms with "Subtle" (before 220 ms); scrolling to the focused element takes 200 to 260 ms (before 280 to 380 ms). After a menu switch or Back, the focus lands on its element as soon as the screen is laid out instead of after a fixed wait. In Live TV the channel list and the info follow the focus sooner. Not measured, not device tested yet
- Player (T-069e): the picture starts sooner after Play and when changing channels: playback begins with 1 to 1.5 s in the buffer (before 1.5 to 2.5 s). With "Buffer (for slow internet)" set to "Automatic", a larger buffer learned after stutter now steps down again after 5 playbacks of at least 2 minutes without stutter; before, it stayed for good and every start waited 2 or 4 s longer. Not measured, not device tested yet
- Speed (T-069b): Back from a detail or person page shows the home screen at once (Home, Movies, Series, Favorites, My list): it stays in memory under the page instead of being built again, with the same rows, scroll position and focused title, and without the fade-in. When memory is short it is built again as before. After the player, a title list or the search, the tile images and the "Because you watched" row are there at once instead of appearing late. Not measured, not device tested yet
- Speed (T-069c): pressing Play on a movie no longer compares every title of the playlist to find the other qualities of the same movie; a small index built in the background gives the same sources. Not measured, not device tested yet
- Start (T-069): the search index is built 3 seconds after the list is shown, so the home rows and the first scrolling get the processor first, and more settings files are read in parallel at start. Not measured, not device tested yet
- Detail page: the trailer plays behind the header after 2 seconds, like Prime Video ("Play trailers automatically", Settings > General, on by default). With a remote it runs while the top buttons have focus, on a touch screen while the header is on screen; moving down, starting playback or leaving the app stops it. Tested on a phone, a Fire TV Stick and an NVIDIA Shield
- Home screen: "Trailer on the home screen" (off by default): the trailer of the selected title plays behind the big picture
- Trailers: TMDB's trailer in the app language is chosen first, then English, then any; the player shows its interface in the app language and switches on subtitles (app language preferred) when the trailer is in another language
- Why the trailer works now on TV devices (T-032): inside Compose the YouTube WebView plays sound but shows a black picture on Fire TV and Shield (decoding runs, the frames never reach the screen; translucent windows and forced H.264 did not help). A plain Android WebView placed in the activity's content frame under the Compose view shows the picture on all three devices. While it plays, the app's backgrounds leave a hole at its place (`TrailerHole`, `holeBackground`), so the page's gradients, text and buttons stay on top. The WebView is taller than the visible place, so YouTube's title bar, logo and "More videos" stay hidden
- Polish: every dictionary text now has a Polish translation (178 texts of 1.4.8 – 1.5.1 that showed in English, among them private categories, playlist editing, Sports Hub, DNS, VPN, downloads, search, people, multi view, Trakt, player buttons and "What's new"), and "Import & Trakt" replaces the old "Import lists" title
- Phone pages and a few settings texts ("Default sorting", the sorting hint, "Titles", "Start") had no dictionary row, so every language except German showed English or German there. They now have one (English, Polish; the other languages fall back to English as before)
- Sound levelling: its texts (T-028) were never loaded into the dictionary and showed in German in every language. Now English, the other dictionary languages, Dutch and Polish show
- Movies: the message about the limit for automatic genres stayed German in every language when the library size was shown with a space as thousands separator. Fixed

## 1.5.1 (versionCode 17)
- "What's new" after the update: Trakt first, then the most important changes and fixes of 1.5.0 and 1.5.1 (1.5.0 had no notes)
- Release build: the Trakt client ID (repository secret TRAKT_CLIENT_ID) is passed to the build, and the release stops if it is missing, so no version goes out with a "Connect Trakt" that cannot start
- Trakt sync (T-031 steps 4 and 5, read only): after "Connect Trakt", at app start (at most every 6 hours) and with "Sync now", the app reads your watched movies and episodes and your watchlist from Trakt. Watched titles in your playlist get their check mark (only added: progress you already have is never changed, and no other title is pushed out of the progress store); history and watchlist appear as the categories "Trakt · Watched" and "Trakt · Watchlist" in Movies and Series. Nothing is written to your Trakt account. "Disconnect Trakt" ends the sign-in and removes the two categories; check marks stay. Not device tested yet
- Trakt sign-in: the code exchange now sends JSON, as the Trakt clients do, and the access token is renewed automatically when it expires
- Player: new option "Tunneled playback (Live TV)" (Settings > Player > Source & quality, off by default). It lets picture and sound run through one hardware path of the device, which can help on channels where the picture stutters while the sound plays normally. It only works if the device supports it; if the picture stays black or the sound is out of sync, switch it off (#146, T-066). Not measured, not device tested yet
- Series: new option Settings > Playlists > Series > "Combine seasons" (off by default). For Xtream providers that list every season as its own series ("Show S01", "Show S02"), the seasons appear as one series. The history and "My list" entries of those series start again while the option is on; the old ones come back when you switch it off (#151, T-065). Not device tested yet
- Live TV: new switch "Genre categories in Live TV" (Settings > Live TV). Off = the provider's own categories follow "All channels" and the automatic Sport, Movies, Documentaries, Kids, News and Music rows are gone. On by default, as before (#96, T-063). Not device tested yet
- Playlists (M3U): categories written as `tvg-group`, in other letter case, with single quotes or on a `#EXTGRP:` line are now found; before, such channels all landed in "Other" (#145, T-064; cause not confirmed). Not device tested yet
- Live TV player: fewer buttons. "Channel list" and "TV guide" are no longer buttons (Left opens the channel list, Right opens the TV guide, as before). Aspect ratio, second picture and "Open externally" are not shown by default; they stay in the player menu "Settings" (T-062). Not device tested yet
- Live TV player: on channels with an archive (catch-up) there is a rewind button that goes back by the seek step from Settings; with the local buffer there are rewind and forward buttons (T-062). Not device tested yet
- Settings > Live TV > Player buttons: choose which buttons the Live TV player shows and in which order (T-062). Not device tested yet
- Search: with the filter "Persons" (or when only people match), Down now reaches the people results. Before, the focus got stuck and you had to switch to "All" first (T-061). Not device tested yet
- Player: MKV files without a seek index can be skipped and resumed again; before, skip, number-key jump and "Resume" restarted the movie at 0:00. Files with an index and other formats are not touched (#10, T-060, taken over from the closed pull request #40). Not device tested yet
- Player on phones and tablets: tapping or dragging on the timeline jumps to that position (#25, T-060). Not device tested yet
- Movies and Series: when you open an automatic genre category, the Genre filter now shows that genre instead of "All". Picking another genre in the filter still narrows the opened list. Switching to another category through the filter is not done yet (#27, T-059). Not device tested yet
- Movies and Series start view: the row "Recently added" now shows the same titles in the same order as the "Recently added" page. Before, it took the last entries of the playlist, which differs when the provider does not list titles by date (#125, T-058). Not device tested yet
- Sports alerts: the delay can be set up to 120 s (before: 60 s), so an alert does not spoil a goal on a stream that runs behind (#130, T-057). The switch to turn alerts off is Settings > Sports Hub. Not device tested yet
- Playlists: the app no longer creates a new secure key when the old one cannot be read for a moment (seen on some boxes after a restart). Before, this could make saved logins unreadable for good, so a playlist seemed to vanish (#112, T-056). Cause not confirmed on a device. If a saved playlist still cannot be read, the empty home screen now says so and asks you to add it again. Not device tested yet
- Live TV on phones: tapping a category or "Search channels" now opens it. Before, a tap did nothing without a remote (#152, T-055). Not device tested yet
- Playlists: switching "Movies & series" back on in a playlist's content mode now brings them back even while the list is being loaded; before, the change was dropped until the next reload. Not device tested yet
- Phone page: the import section is titled "Import & Trakt" (was "Import lists"). Arabic, Dutch and Polish show the English title until they are translated.
- Settings: "Import lists" is renamed "Import & Trakt" (Arabic, Dutch and Polish still show the old translation until they are updated). Not device tested
- Settings > Import & Trakt: the Trakt sign-in has its own button "Connect Trakt", next to "Start import over Wi-Fi". It opens the phone sign-in page (/trakt) with a QR code and the same code. Shows whether the TV is connected to Trakt. Texts in English for now. Not device tested
- Trakt (T-031, step 3): phone page at /trakt (4-digit code, link to Trakt, paste "code|state"); the TV checks the state and exchanges the code. Phone page texts are English only for now. No entry point on the TV yet. Not device tested
- Trakt (T-031, step 2): code-to-token exchange (PKCE, no client secret) and encrypted token storage without a plain-text fallback. Not wired to a screen yet. Not device tested
- Trakt (T-031, step 1): build field for the Trakt API client ID (`secrets.properties` or environment variable), pure login logic (`TraktLogic`) with JVM tests. No login screen and no sync yet. Not device tested

## 1.5.0 (versionCode 16)
- Lists import: Trakt export files (JSON) can no longer be imported; Letterboxd and MyAnimeList stay. Lists imported from Trakt before stay visible
- Live TV: the remote's channel keys P+ and P- switch to the next and the previous channel in the player (the "Up goes to the next channel" setting only affects Up and Down). Not device tested yet
- Sound: new "Sound levelling" in Settings > Audio & subtitles, off by default. Live channels are mixed to broadcast loudness (about −23 LUFS) and sounded 7–9 dB quieter than YouTube or Netflix; "Default" raises them to about −16 LUFS with a limiter (no clipping), evens out loud and quiet parts and lifts dialogue a little. Modes: Off, Standard, Clear speech, Night mode, Custom (maximum boost, levelling strength, dialogue lift). Off is bit-identical to before; passthrough to a receiver is not processed (T-028)
- Phone page: "Upload" for a playlist file, a list or a VPN configuration did nothing. The page script missed a closing brace, so the upload function was never defined. A rejected upload (wrong code) now shows the reply instead of a bare "Error"
- Playlists: the "Edit" window never gets taller than the screen; "Apply" and "Cancel" stay visible on a phone in landscape and on a 1080p TV. Not device tested on a TV yet
- Load errors: an unexpected error names the place in the app (file and line), so a screenshot is enough for a bug report
- Fix: many series were missing on Xtream and Stalker playlists. Series with the same name were merged into one: the same series in two categories (for example a German and an English category), "The Office (US)" and "(UK)", or two series of different years. Each is its own series now and appears in its own category. A series you watched before keeps its progress and its place in My list. Plain M3U lists are unchanged (T-067). Not device tested yet
- Fix: Xtream playlists whose M3U link delivers only part of the movies or series are now loaded completely through the provider's API (before, only when the link had no movie or series at all). Press "Reload" on the playlist once (T-067). Not device tested yet
- TV guide: channels without a guide ID, or with an ID that differs only slightly from the guide's, now get their programme by a similar ID or by the channel name. Names used by several channels in the guide are only matched when the language fits (T-067). Not device tested yet
- Settings > Diagnostics > Log: after loading a playlist, one line shows how many entries the provider's list has and how many were left out, and why (divider lines, language filter, content mode, parental control, ignored categories, broken titles) (T-067). Not device tested yet
- Switching playlists: when there is enough memory, the current screen stays and the list changes in place, instead of showing the loading screen (T-068). Not device tested yet
- Faster reading of large playlists (about 30 % in a test on a computer, not measured on a TV device) (T-068)

## 1.4.9
- Series: "Download season" is shown on every series, also before the first play (before, it was only shown after a series had been started). Not device tested yet
- Series: "Pick episodes" opens the episode list of the shown season with a check box per episode. The checked episodes are queued together, with one notice about the provider terms before the first download. Not device tested yet
- Series with several seasons: one "Watched" button opens a choice, "this season" or "whole series". Series with one season keep the single season button. Not device tested yet
- Downloads: one short message when episodes are queued (not one pop-up per episode); a single episode started with the menu key shows its own short message. Not device tested yet
- Downloads tab: the content keeps a distance from the sidebar. Not device tested yet
- Known limit: a provider whose stream server presents a certificate for another host name makes the download fail at once. The app does not skip the certificate check.
- Live TV: new setting "Up goes to the next channel" (Settings > Live TV, Channel keys). Off by default: Up = previous channel, Down = next channel, as before. Not device tested yet
- Live TV: the player now stops the sound when it closes or the second picture is closed, before it releases the player (T-051, analysis only, cause not confirmed). Not device tested yet
- Live TV: when zapping, only one channel buffer is filled at a time, and the cache folder is no longer deleted on the UI thread for every channel change (T-054; freeze not reproduced, cause not confirmed). Not device tested yet
- Home: "Because you watched" shows once 2 similar titles are in your playlist (was 4) (T-053). Not device tested yet
- Sports Hub: Back from a channel started in the hub returns to the hub (same tab and page), not to the Live TV channel list. Not device tested yet
- Sports Hub, "Channels" tab, tidier: date stepper and one "Settings" button (notifications, delay, live results) instead of eleven buttons; the mini score settings are settings rows (window, position, size, display, game clock); leagues and teams show a check or star icon instead of a text symbol. Not device tested yet
- Sports Hub, fewer buttons: the tabs have icons; "Live" has one row with a "Sport" button, a "Competition" button (each opens a list) and a star for favorites only, instead of two rows of pills; the schedule shows the date and the "Sport" button; the score overlay is a small icon at the end of the tab row. Not device tested yet
- Playlist menu (Live TV, Movies, Series): every playlist can be unticked, also the last one. "All playlists" pressed while all are ticked unticks all, so you can then tick only the one you want. With no playlist ticked the section shows nothing and the button reads "No playlist". Not device tested yet
- Sports Hub, tidier: the schedule has one row for date and sport instead of two (previous day, the chosen day as text, next day, "Today" only on other days), the sport filter shows only sports with games, and "Score overlay" moved from the front of the tab row to its end. Not device tested yet
- Sports Hub: OK on a running game with a matching channel starts the channel (Live, Schedule and the live cards of the Overview); every other game opens its Match Center. Before, every game opened the Match Center. Not device tested yet
- Settings > Genres & categories > "Reset this page" now switches everything on again: ignored groups, categories hidden in the categories view and every content language (the playlist is read again). Before, only the ignored groups were cleared. Private categories stay private. Not device tested yet
- Header (Movies, Series, home): Left on the search field goes into the sidebar (before, the focus jumped to the profile circle on the right). A long playlist name no longer squeezes the profile circle: the playlist button is at most 280 design pixels wide, and the tabs on the left give way first. Not device tested yet
- Settings > Playlists: each playlist shows its type (Xtream, M3U or Stalker) and its content mode when it is not "Live TV + movies & series". A playlist set to "Live TV only" or "Movies & series only" gets a "Show all content" button that sets it back and reloads it. Settings > Diagnostics > Log now says how movies and series were loaded (list with or without them, provider's API used or failed). Not device tested yet
- Search: the keyboard sits at the bottom of the left panel; a focused card brings its whole row into view, so the row heading with "Show all" is no longer hidden under the category tiles. Not device tested yet
- Fix (test build 23 Nov): Movies and Series missing on an Xtream playlist. Some providers send only live channels through their M3U link, while their API has movies and series. When the downloaded list has no movie or series but the provider lists movie or series categories, the app now loads the whole list through the API. If that fails, the live channels are kept. Press "Reload" on the playlist once to get the movies and series. Not device tested yet
- Fix (test build 23 Nov): the "Playlist" menu in Live TV, Movies and Series. Ticking a playlist that is not loaded now loads it next to the main list (before, it replaced the main list). "All playlists" ticks and loads every playlist that fits the section. The menu gets the focus when it opens, so the remote can use it, and in Movies and Series it opens below its button. A device without enough memory shows a notice in the menu instead of loading more. Not device tested yet
- Fix (test build 23 Nov): the playlist edit window gets the focus when it opens, and scrolls at once instead of trailing behind the cursor. "Shown additionally" can be switched on again there. Not device tested yet
- Search screen (TV): layout rebuilt from the maintainer's sketch (1920 x 1080). Left panel with its own background: heading, search field, hit count, up to four suggestion rows with a category badge (or the last searches as chips with "Clear history"), and the keyboard in the sketch's layout (QWERTY in every language, backspace at the end of the "a" row, "Clear all" key). Right side: kind badge, large title, details, description, "Details" and "Watchlist" buttons, category tiles (the selected one filled light), rows with a count and "Show all" on the right, and a dashed notice when a category has no hits. All sizes follow the sketch's proportions on every screen width. As decided before, there is no "Watch" button, no "Best match" label and no magnifier icon; "People" stays as the sixth tile. The keyboards of the TV guide and channel searches are unchanged. Not device tested yet
- Playlists per section (T-051): the playlist choice of Live TV, Movies and Series is a list of checkboxes now, with "All playlists" at the top. Pick any number of the shown playlists for each section. A playlist that does not fit the section (Live TV only, or movies and series only) is greyed out with the reason. Start page and search are unchanged. The choice is kept after a restart. Only playlists that are already shown are filtered, nothing is loaded extra. Not device tested yet
- Docs: README gets an install troubleshooting pointer, a "Privacy and security" section (API keys, backup servers, phone remote over plain HTTP, VPN without kill switch, own DNS), a "Known limitations" section and a link to the test documentation. No app change
- Search: new category "People" next to Live TV, Movies and Series. It finds actors and directors (TMDB search, needs your TMDB key) and a tap opens their page. Not device tested yet
- Person page: new layout. Profile column (photo, name, facts, biography) and tabs on the right: Overview and Filmography. Filmography shows all titles of the person, newest first, with a filter for all, movies or series. Titles that are not in your playlist are dimmed and marked "Not in your playlist". Not device tested yet
- The Downloads entry in the sidebar appears only when at least one download exists. Downloads tab: "Play" for finished downloads (plays from the device, also offline). Not device tested yet
- New sidebar tab "Downloads": all downloads with status and the queue actions (pause, resume, retry, delete). It is shown by default; existing menu orders get it automatically. Not device tested yet
- Downloads: queue actions per download in Settings > Storage > Downloads (pause, resume, retry after a failure, delete). Series: "Download season" queues every episode of the shown season. Not device tested yet
- Downloads: series episodes (menu key on an episode starts its download in the best quality; the episode shows "Downloaded" or the progress), DASH (.mpd) streams, a separate download folder per profile, automatic deletion of downloads not used for 14, 30 or 90 days (off by default). Not device tested yet
- Settings > Storage > Downloads: new switch "Download only on Wi-Fi" (off by default). When it is on, downloads wait until an unmetered network is available. Not device tested yet
- Movies: HLS streams (.m3u8) can be downloaded too. The download button first lists the qualities of the stream (for example 1080p or 720p with the bitrate) and downloads the chosen one. Finished downloads play offline. Not device tested yet
- Settings > Storage > Downloads (new tab): all movie downloads with title, status, size and total, and a delete button per download. Not device tested yet
- Downloaded movies play from the download when the same address is played, also without a network connection. Every other stream is played as before. Not device tested yet
- Movies: "Download" button on the detail page (single files only; HLS and DASH come later). A notice about the provider terms is shown once before the first download. Downloads are stored in the app folder on external storage and need at least 2 GB free. Not played back from the download yet, and no download list yet. Not device tested yet
- Live TV multi view: four streams at once in a 2x2 grid (new layout "Four in a grid"). Each tile starts a little after the previous one, the muted tiles use lower picture sizes and bitrates. Many providers allow only one or two connections per login, and weak devices may not decode four streams smoothly. Not device tested yet
- Search (TV): the Live TV row also finds channels whose running show matches the search (for example a documentary about a team), with the show and a progress bar. New Sport row: sport shows running now or in the next 24 hours, with league, event, time and channel. The hero has no "Watch" button any more: OK on a marked title opens its details. Not device tested yet
- Phone: new "TV guide" tab on the phone search page. Type a programme title, for example "Formula 1", and see which channel shows it now ("Live now") or next ("Upcoming", next 24 hours). Tapping a result starts that channel on the TV. Uses the TV guide of your playlist: the XMLTV guide and the short guide of Xtream channels (at most 40 channels are fetched per search, so the first search can be partial). Not device tested yet
- Texts of the new search screen and the VPN import now have English entries, so they no longer show German in other languages. Not device tested yet
- Settings > General > VPN: the WireGuard file can now be sent from your phone over the Wi-Fi, like the playlist import (the file contains a private key, so send it only over your own Wi-Fi). Not device tested yet
- Settings > General > VPN: the file picker no longer closes the app on devices without a file picker (for example some Fire TV sticks); a note explains the Wi-Fi import instead. Not device tested yet
- Settings hub: the settings areas are smaller and shown four per row, so more of them are visible at once. Their descriptions may take two lines. Not device tested yet
- Search (TV): new layout. Search field with clear button, suggestions from the matching titles, last searches, the on-screen keyboard at the bottom. On the right, the hero of the focused title with Watch, Details and Watchlist buttons, then five category tiles with hit counts and the result rows. Search results are unchanged. Not device tested yet

## 1.4.8 (versionCode 14)
- Settings > General > VPN (new): connect the device through WireGuard. Choose the `.conf` file of your VPN provider, then connect and disconnect there. The video stream goes through the VPN as well. The key is stored encrypted and never shown. There is no kill switch yet. Not device tested yet, and not checked on Fire TV
- Sports: on a kick-off or score popup of your teams, "OK: go to the game" opens a channel that shows the game (switch off in Settings > Sports Hub). Not device tested yet
- Settings > Sports Hub (new page): choose the sports and competitions you follow (switched-off ones are not queried), alerts and delay, the tabs of the Sports Hub and the tab it opens on. 26 more competitions were added (English divisions and cups, Scottish, Dutch, Portuguese, Turkish and Belgian leagues, national cups, Nations League, Euro, World Cup, Libertadores, NWSL, WNBA, college basketball, LPGA, DP World Tour); they start switched off and their ESPN addresses are not verified. Not device tested yet
- Settings > General > DNS server (new): use Cloudflare, Google, Quad9 or an own DNS server (an IP address or an https address) for the app's connections. If the server does not answer, the device's DNS is used. It does not apply to the video stream itself. Not device tested yet
- Settings > Playlists: every playlist row now has only "Reload" and "Edit". "Edit" opens a window with the settings of that playlist (name, content mode, backup servers, Make main list, Delete). Changes count only when you choose "Apply". "Reload" on a playlist that is not the main list now reloads it in the background and does not make it the main list. Not device tested yet
- Settings > Playlists > Edit: every playlist has its own "Update playlist" plan (At every start, Every few hours, Daily, Weekly, By hand only). By default a playlist follows the general setting, so nothing changes until you pick one. A playlist that is not the main list is refreshed in the background only if it has its own plan. Not device tested yet
- Faster start: the texts of the chosen language (English and all other languages except German) are prepared in the background while the first screen is built, and the silent playlist refresh and the catch-up request wait a few seconds after the stored list is shown. The stored playlist is also read in the background during the start. Nothing changes in what you see. Not measured, not device tested yet
- Stalker portal messages about a portal that does not respond (with the address and MAC check hint) now show in English. For German they are unchanged. Not device tested yet
- The new English texts of the last changes (search, portal, Live TV and player messages) are translated into Turkish, Bosnian, Croatian, Serbian, Spanish, French, Italian, Dutch, Arabic and Polish. German is unchanged. Not device tested yet
- The "What's new" list and some player and settings hints (wishbox round 2) were not loaded before: they showed German in English and other languages. They are translated now. German and the existing translations are unchanged. Not device tested yet
- Some status and error lines with numbers or names (for example "OpenSubtitles: error 500", "Loading categories (2/9) …", "Search „…“ · Movies") now show in English. For German they are unchanged. Not device tested yet
- Some messages and hints that had no translation before (for example the portal, provider list and subtitle search messages, the first-start hints of the playlist import) now show in English. For German they are unchanged. For the other languages they used to show German and now show English. Not device tested yet

## 1.4.7 (versionCode 13)
- Live TV: playback over a connection without encryption (certificate does not match the address, you agreed) is repaired. The agreed host now goes straight to http instead of failing over https first before every request and every video segment, and addresses with characters such as "%", "|" or spaces are no longer re-encoded or rejected when switching to http. Reload the channel once if it still shows "connection stalled". Not device tested yet
- Playlist switch: switching back to a playlist shown before replaces the list at once from memory (no empty screen, no loading, no disk read). If the system needed the memory, or the playlist, its languages or its content mode changed, the normal switch runs. Not measured, not device tested yet
- Live TV categories: the channel column switches only after the focus rested for 0.22 s (was 0.15 s), so scrolling through the categories rebuilds the channel list less often
- Diagnostics: all messages in Settings > Diagnostics are English now (certificate, backup server, playback, memory, trailer, screen-on log)

## 1.4.6 (versionCode 12)
- Live TV: channels of providers whose live address has no "/live/" part ("http://host/user/pass/12345", also ".ts" or ".m3u8" at the end) stay in Live TV, even when their category is called "Sky Cinema", "Film" or "Movies". Before they showed up in Movies. Movie and series addresses ("/movie/", "/series/", video files) are not affected. Reload the playlist once after the update so it is sorted again. Not device tested yet
- Settings > Playlists: the refresh option "Every few hours" was shown in German in every language (it had no translation); it is now translated in all languages
- Settings > Playlists: every playlist has its own "Reload" button. On the main list it reloads it; on another list it makes that list the main list and downloads it again from the provider. Not device tested yet
- Settings: long pages now have tabs at the top, so you reach a setting without scrolling a long page. Design & color: Color theme, Background, Animations, Display size, Adjust screen, Font. Player: Playback, Intro and next episode, Clock, Network and frame rate, Second picture, Source & quality. Storage: Cache, History, Backup. Not device tested yet
- Settings > Genres & categories: all filters of the playlist are on this page now, in tabs: Content languages (what is loaded at all), Ignore groups (hide whole provider tags such as "TR |"), Show and hide categories (single categories), Automatic genres. Each tab says what it does. The language filter is no longer repeated on Settings > Playlists, which has a button to this page instead. Also fixed: the button "Open content languages" on the filter page opened Live TV & Guide

## 1.4.5 (versionCode 11)
- Live TV: scrolling through the category list is smooth. The highlight follows the focus at once, but the channel column switches to a category only after the focus has rested on it for 0.15 s. Before, holding Down rebuilt the channel list (grouping, quality bundling, all rows) for every category passed. Right or OK on a category still opens its channels at once. Not measured, not device tested yet
- Settings: the "Sublists" page (per-playlist sublist filter) is removed (T-035). Saved sublist definitions stay on the device. An active sublist filter is switched off once after the update, so playlists show all channels again. Categories can still be hidden under "Genres & categories". Not device tested yet
- Settings: the profile circle on the home screen opens the Profiles page again (it opened the sublist page). "About", "Reset all" and "Donate" each open their own page (they were shifted by one) (T-035). Not device tested yet
- Performance (T-034, slow 1.4.4): the age rating is asked for only when a title is opened (detail page). In 1.4.4 it was asked for every title that got the focus (home slideshow, billboard, rows, search, list preview), and every TMDB detail stored before counted as outdated, so each focus started new TMDB and OMDb requests. Browsing no longer fetches it, also not for new titles; the info lines show it once the title was opened. Not device tested, nothing measured
- Performance (T-034): Xtream movies and series are loaded again in parallel with the channels (as in 1.2 to 1.4.3; 1.4.4 loaded the three lists one after the other). A part the provider refuses in parallel (error code or error answer instead of the list) is fetched again on its own, so providers that refuse parallel requests still load completely; the completeness checks of 1.4.4 stay. Not device tested, nothing measured
- Performance (T-034): the stream check on the detail page (T-033) starts only after 1.5 s on the page: a quick look or an immediate Play no longer opens a second connection to the provider
- Performance (T-034): no language is read at start any more. A language is read the first time it is shown, and only that language; German needs no dictionary at all. Before, all twelve languages (about 2,300 rows each) were read at every start
- Player: a pause now keeps the screen on, so the screensaver no longer starts while a video is paused. The sleep timer still releases the screen, so the TV can go to sleep
- Diagnostics: after the stored playlist is loaded, Settings > Diagnostics > Log shows a "Start:" line with the time to read the stored list, to build the screens and to load the translations, to find out what makes the app start slowly on large playlists. Diagnostics only, nothing else changes
- Playlist setup (Xtream): live channels, movies and series load at the same time again, as before 1.4.4 (the sublist change had made them load one after the other, which slowed the first setup). If a provider refuses parallel requests (errors such as 884/885) or a part fails, only that part is fetched again, one by one, after the others have finished. Not measured, not device tested yet

## 1.4.4 (versionCode 10)
- Trailer (T-032): the Trailer button now opens YouTube at once (the app or the browser), without the in-app player: on test devices the in-app trailer showed no picture and the cause was not found. YouTube starts in the app's own task, so Back should return to the detail page (the trailer id is now checked before it goes into the address). The in-app player code (`TrailerDialog.kt`) stays in the repository, unused. Not device tested yet
- Trailer (T-032): Settings > Diagnostics shows the player's own values (playing time, volume, muted, quality) at the first "playing" and 4 s and 9 s later, to see why a trailer with player state "playing" shows no picture or sound. At the first "playing" the player is also told to unmute and set the volume to 100. Not device tested yet
- Diagnostics: Settings > Diagnostics now has a "Log" row with the last 25 messages and their time (before, each message replaced the previous one, so only the last was visible). It is part of the copied report. Not device tested yet
- Trailer (T-032): Settings > Diagnostics now shows the WebView version and which video decoders the device has (H.264, VP9, AV1, HEVC; hardware or software), because on one test device the trailer plays sound but the picture stays black. Diagnostics only, playback unchanged. Not device tested yet
- Trailer (T-032): if the in-app trailer shows no playback within 10 s, the dialog tries two more ways to load the YouTube player (other page origin, other embed host) and writes the result of each to Settings > Diagnostics ("Trailer: way N …"). If none plays, or YouTube says the video cannot be embedded, the trailer opens outside the app instead of staying black. Cause of the black picture is still unverified. Not device tested yet
- Trailer (T-032): Settings > Diagnostics now also lists load errors of the YouTube frame, SSL errors and "iframe loaded", to see why the player never starts (20 Nov: only "no playback after 15 s" was reported). Diagnostics only, playback unchanged. Not device tested yet
- Trailer (T-032): the trailer page now also reports the YouTube player's own error code, state and a 15 s no-playback timeout to Settings > Diagnostics ("Trailer: player error …"). Diagnostics only, playback unchanged. Not device tested yet
- Trailer (T-032): WebView errors are written to Settings > Diagnostics (error codes only), to find the cause of black trailers. Not device tested yet
- Playlist import (19 Nov feedback): when the playlist is too big for the device's memory, the add screen now shows a "Choose languages" button next to "Add". It opens the language selection directly, so no second press of "Add" is needed. Not device tested yet
- Trailer (#15, 19 Nov feedback): the "Open in YouTube" button gets focus when the trailer opens and the WebView no longer takes the remote's focus, so the button can be reached and pressed on Android TV. Black picture on some titles is not fixed yet (cause unverified). Not device tested yet
- Security (#69): if a provider's HTTPS certificate does not match its address, the app no longer switches to an unencrypted connection on its own. It asks once per server ("Unencrypted connection?"); only after you agree is that server reached over http, and the choice is remembered on the device. Not device tested yet
- Playlist import (#90): new button "Identifier: VLC / IPVIO" in the add screen. Some providers reject the VLC user-agent (HTTP 403); with IPVIO the playlist sends the app's own identifier. Default stays VLC. Not device tested yet
- Playlists (#111): each playlist shows its channel, movie and series counts in Settings > Playlists (after it was loaded once). Not device tested yet
- Detail page (#15): the Trailer button plays the TMDB trailer inside the app (WebView), instead of opening YouTube. Without a trailer it still searches YouTube. Not device tested yet
- Settings (#95): new option "Keep the screen awake while browsing" (default off): the screen stays awake while the app is open. Not device tested yet
- Live TV (#102): live channels whose group name says "Movies" stay in Live TV (movie groups no longer catch live addresses). Not device tested yet
- Playlists (#112): a saved playlist list that cannot be decrypted is no longer overwritten by the next save; it is kept under a separate key and the app reports it. Not device tested yet
- Donate: the Ko-fi link now points to https://ko-fi.com/ipviodev (app page and README)
- Docs: README rewritten. Free and open-source notice and a developer note at the top, quick start with the Downloader code, key features, a "Cool features" section (live sync, API keys, subtitle search, Boomer mode, dual and multi view, list import, favourites order, demo mode), remote-control tips, Reddit community link. Screenshots still the old ones (T-026)
- Docs: new `docs/SUBTITLES.md` with step-by-step keys for SubDL and OpenSubtitles (T-026)
- Docs: `docs/FAQ.md` extended (free, installing, playlists, subtitles, live sync, troubleshooting); Stalker series now described as loaded when opened (T-026)
- Docs: `docs/GOOGLE_DRIVE.md` corrected: since 1.4.3 the release APK shows the Google Drive section (T-026)
- Docs: new `docs/PHONE.md` (phone search, quick playlist setup by QR code, phone control, categories, sport, imports, troubleshooting); README and FAQ link it (T-027)
- Live sync (Google Drive) is confirmed working on the devices by the maintainer
- Detail page: a new line shows the technical data of the stream before playback – resolution, video codec, HDR10/HLG, Dolby Vision, audio tracks with language, format and channels (incl. Atmos) and subtitle languages (issue #24). The app reads only the header of the file with Media3 (`media3-inspector`, new dependency); it stops when the page closes. Can be switched off in Settings > Player > Source & quality (T-033)
- Movies and series: the info line shows the age rating, e.g. "FSK 12" (from TMDB for the country of the app language; otherwise the US rating marked "(US)"). Needs your own TMDB key; with only an OMDb key, Xtream titles show the US rating. Titles opened before load it once more (T-032)
- Release notes: every release gets user-facing notes in `docs/release-notes/vX.Y.md` (template, rule in `CLAUDE.md` section 18). `release.yml` uses the file as the GitHub release text and puts its four highlights into `update.json` `notes`, so the update dialog shows what is new; without the file it falls back to GitHub's pull request list. Notes written for 1.4.3, covering 1.4.2 (T-027)
- Live TV: channels with a live address stay in Live TV even when their category is called "Movies", "Kino", "VOD" and so on (e.g. "EU | DE | Movies and Series"); before they were sorted into Movies and hidden with "Live TV only" (T-026)
- Playlist loading: a download without a known size whose end looks cut off is no longer stored as the playlist; Xtream lists from get.php are also checked against the provider's live categories and loaded through the API when most are missing (T-026)
- Settings > Playlists: a failed refresh is shown instead of staying silent, and the new button "Reload playlist from scratch" deletes everything stored for the active playlist and downloads it again (T-026)
- Diagnostics: logcat tag `IPVIO-PL` with counts per step of playlist loading (no addresses or passwords) (T-026)
- Live TV channel list: Up on the first channel jumps to the last channel, Down on the last channel jumps to the first (issue #107). Held keys keep scrolling normally
- TV guide: Up on the first channel jumps to the last channel, Down on the last channel jumps to the first (issue #107). Held keys keep scrolling normally
- Movies and series filter: the language filter has its own icon (speech bubble) instead of the country globe (issue #26)
- Private categories (T-028): press the menu key (or hold OK) on a category in Live TV, Movies or Series and choose "Make private". Titles from a private category show only inside that category: they are not added to Recently watched, Continue watching or the resume position, and they do not appear in "All channels" / "All movies", genre lists, search (TV and phone), the home rows, Multi view or Boomer mode. Marking a category removes its titles from history and Continue watching. Settings > Parental controls lists the private categories ("No longer private") and has an option to treat parental-flagged categories as private (off by default). Part of the backup. Not device tested yet

## 1.4.3 (versionCode 9)
- Live sync (Google Drive): favorites and history follow your devices automatically. Switch it on in Settings > Storage > Google Drive on each device; it is off by default. Upload a few seconds after a change, download when the app is in front (about every minute). Merged on the device, a safety copy is kept before each merge. Not device tested yet
- Live TV: a provider category can float like in Movies and Series ("Mit Hoch/Runter verschieben"): Up/Down move it, OK or Back puts it down; new menu entry "Ans Ende verschieben" (move to the end)
- Live TV: BACK in the channel list goes to the chosen category, like Left; BACK from a stream returns to the channel list with the last channel and category; OK and Right enter the channel list again after returning to the categories (Fire TV focus fix)
- Search: the background image is darker behind the info text, and the results column lines up with the search field (including the Sports Hub button)
- Update card: smaller, placed at the bottom right so it does not cover the content
- Build: the release build receives the Google client keys from the GitHub secrets GOOGLE_CLIENT_ID and GOOGLE_CLIENT_SECRET

## 1.4.1
- Fix: 1.4 did not open after the update on user devices. R8 over the whole app (T-024) is switched off again (`enable = false` in app/build.gradle.kts, the rollback from ADR 0005); versionCode 6. Cause not confirmed by a crash log (unverified). Install 1.4.1 over 1.4; data is kept (same signature)

## 1.4
- Sport: the tab no longer matches games to channels on the main thread; the channels of a game appear shortly after the page. Not measured (T-023)
- Performance (not measured): home poster cards no longer compute their screen position on every scroll frame (T-020); small devices decode two images at a time instead of four (T-021); the settings files needed at start are loaded in parallel (T-022)
- Live TV: moving the focus through the channel list no longer rebuilds the content of the rows (guide times, status icons); only the highlight frame changes. Not measured (T-019)
>- Settings > Playlists: switching the content mode no longer jumps back to the first settings page. When the switch re-read the stored playlist copy, the loading screen briefly replaced the settings; it now stays on the settings tab unless a language choice is waiting
- Remote: a long OK (menu on channels, categories and favorites, marking an episode as seen) now triggers after 0.35 s instead of the system long press (about 0.5 s or more)
- Playlist refresh: existing installs that still use "at every start" switch once to "daily"; choosing "at every start" again later is kept
- Donate page and README: new support text, Ko-fi and PayPal links in the README
- Settings: the reset button at the bottom of each settings page (General, Language & region, View, Design, Menu, Player, Sound & subtitles, Genres, Live TV) now resets only that page. Before, every page ran the same global reset, so resetting for example Genres also reset the design. The design page's own "Design zurücksetzen" button is replaced by the page reset, which also covers font, text size, clock and screen margin
- Settings: new page "Alles zurücksetzen" (Reset all) with a confirmation dialog; it resets all settings at once and replaces the reset button in "Über IPVIO Stream". Playlists, favorites, history, resume positions, API keys, the parental-control PIN, the custom XMLTV address and the reminder list are not touched
- Favorites: sort your favorite channels, movies and series by hand. In Favorites (and in Live TV > Favorites) press the menu key or hold OK on an entry and choose Move up / Move down / Move to top; the focus follows the entry. In the Favorites tab this menu also holds "Remove from favorites" (before, the menu key removed it at once). The order is saved with the favorites, part of the backup, and used for zapping (T-018)
- Onboarding: "Weiter ohne Playlist" now opens a demo mode with sample channels, movies and series so the UI can be explored without connecting anything; artwork is replaced by neutral placeholder blocks, no images or metadata are requested, playback is disabled, and nothing is saved (leaves when a playlist is added)
- App update: the app reads `update.json` from the latest release first (GitHub API as fallback; a custom address still works). Before the installer opens it checks the SHA-256, the package name, the version number and that the new APK is signed with the same key as the installed app, and shows a clear message instead of Android's "App not installed". `update.json` can mark an update as required (T-015, not device tested yet)
- First start: a small card at the bottom checks for an app update once and shows the result (checking / up to date / update available / error with "Retry"), with the switch for the automatic check. It appears only once and only on a start without a playlist, never takes the focus from the add-playlist screen, and works with the TV remote (T-014)
- First start: the update check card now closes by itself as soon as a playlist is added (loading starts) or "Weiter ohne Playlist" is chosen; it no longer stays on top of the home screen. (T-025)
- Favorites: sort your favorite channels, movies and series by hand. In Favorites (and in Live TV > Favorites) press the menu key or hold OK on an entry and choose Move up / Move down / Move to top; the focus follows the entry. In the Favorites tab this menu also holds "Remove from favorites" (before, the menu key removed it at once). The order is saved with the favorites, part of the backup, and used for zapping (T-014)
- Onboarding: "Weiter ohne Playlist" now opens a demo mode with sample channels, movies and series so the UI can be explored without connecting anything; artwork is replaced by neutral placeholder blocks, no images or metadata are requested, playback is disabled, and nothing is saved (leaves when a playlist is added)
>- Internal: player helper code split from Media3 (no user-visible change).
- Build: the release build uses R8 again, now over the whole app, with the app's own code kept unchanged and no renaming or repackaging of classes. Expected: smoother UI and a smaller APK. Rollback is `enable = false` in `app/build.gradle.kts` (T-024)
- Search: the query box above the app keyboard can now be selected; OK or a tap opens the device keyboard for typing
- TV guide in the player: a playback error box (for example "check username, password or subscription") no longer sits on top of the guide
- TV guide search: channel hits show the show running right now with its times (also for providers without XMLTV, via the guide query)
- Live TV: when a playlist has no live channels, the empty list points to Settings > Playlists (content mode)
- Movies, series and home: when a playlist has none (content mode "live TV only"), the empty page points to Settings > Playlists
- Live TV: the tab always opens on "Start" (home) instead of the last category or "Alle Sender"; the hint above also shows there
- Search: Back from a selected result goes to the input (keyboard); Back again opens the sidebar, also when the Search entry is hidden in the menu (the default) (T-013)
- Backup: dual view, new-episode marks, imported lists and the resume log are now part of the backup export and restore (T-006)
- Playlist refresh defaults to "daily" instead of "at every start" for users who never chose a mode; the first start still loads once (T-009, refresh default)
- Live TV, movies and series: sort categories by provider order, A-Z or an own order; move categories with the menu key or a long OK (T-011)
- Player: search subtitles online (OpenSubtitles and SubDL) under Audio & subtitles; the chosen subtitle is attached while playing and remembered per title. Needs your own API keys (Settings > API keys) (PR #9)
- Settings > Playlists: switching the content mode (live TV only / movies & series only) keeps the settings page open instead of showing the empty-list screen, and cancelling the add-playlist screen no longer reloads a playlist that is only empty because of the mode
**Playlists (T-009)**
- Xtream: any number of backup server addresses per login (same username and password). If the main server stops answering, the app switches to the next one by itself, for the playlist, TV guide, catch-up and streams
- Each server shows whether it is reachable or since when it is not; the playlist row in Settings > Playlists lists servers that are down
- Backup servers are included in the backup export and import
**Playlists (Stalker)**
- Stalker/Ministra portals load movie and series categories on demand: the first load fetches all channels plus the newest page of each category, further titles come when a category is opened, previewed or scrolled (PR #7)
- Stalker: movies with their own files (`has_files`) play, relative covers are shown, channels in movie-named genres stay in Live TV (PR #7)
- Stalker: a portal that only echoes the requested command no longer yields a broken play address, and a portal that ignores `movie_id` no longer plays the first movie of a category instead; movie and series categories with the same name keep separate title counts (follow-up to PR #7)
- Stalker: movies and episodes play on more portals: several `create_link` request forms, addresses from `url`, relative paths or `play_token`, file lookup for episodes, a new login when the portal rejects the session, a short wait on HTTP 429; when nothing plays, the error shows a masked summary of the portal's answer (Stalker part of PR #19)
- Stalker: a `create_link` answer with an error (e.g. `nothing_to_play`) or a bare video club command no longer counts as a play address, so the file lookup still runs; a file list that is really a whole category no longer starts another title; after a timeout, "429 Too Many Requests" or the account's stream limit no further request forms are sent; live channels log in again once after a failed start, as before PR #19 (follow-up to PR #19)

**Playlists (T-008)**
- Xtream logins loaded via the API: the loading screen now counts movies and series while they download. Before, it stood still at the size of the channel list (often "256 KB") until everything was there

## 1.3
**Playlists and loading**
- Large playlists load faster: reading, unpacking and parsing now overlap, and the category and quality checks are cheaper
- Providers whose certificate does not match their address ("certificate is for ...") no longer fail: for this one error the app tries the same address over http once and remembers the host. Every other certificate error is still refused
- Stalker portals: optional serial number and device IDs (as in TiviMate or STB Emu) for providers that ask for them; empty means the old behaviour
- The setup screen is more compact (everything visible at once, no animated scrolling) and offers "Continue without playlist" on the first start

**Playback**
- Short network drops are retried up to 6 times with a growing pause before an error is shown (no retries where they cannot help: wrong login, subscription or address)
- After a stall, playback resumes only with a few seconds in the buffer, so it does not stall again right away

**Watched marks and search**
- Mark a movie, season or whole series as watched or unwatched (also per episode: hold OK or the menu key); single titles can be removed from "Recently watched"
- Option "Device keyboard in search" in the settings (other languages, voice input, paste)

**Updates**
- "Update available" dialog at app start with one button to download and install, also on the "add playlist" screen. "Later" hides it until the next start

## 1.2
**Removed**
- Optional backup to Google Drive (sign-in with a code). Planned again for 1.4 as LiveSync. The old code is in tag V1.1

**Stalker portals**
- More robust login (several portal address variants, tolerant JSON), fallback paging for channel lists, clearer error messages
- Series support (own series area and series inside VOD); the second stream can play Stalker channels

**Sports hub (rebuilt)**
- Sports sidebar, day tabs, game cards with scores (unofficial ESPN data, can be switched off), matching of games to your channels, leagues on and off
- Favourite teams, alerts when a favourite team plays or scores (with optional delay), mini scoreboard in a corner (position, size, logos or names, game time)
- Long press a channel to correct which channel belongs to a game

**Live TV**
- New info bar when zapping (logo, LIVE, number, channel, quality, show, time left, progress, next)
- Genre filters (Sport, Movies, Documentaries, Kids, News, Music) and a "Start" page
- Quality and frame rate shown in the channel list (learned while watching)
- Hide live categories (favourite key in Live TV, "Hidden" at the bottom of the list)
- Ignore groups by country or language tag (Settings > Genres & categories), effective at once

**Interface**
- Seven ready-made designs, one click each
- Clock next to the profile icon (can be switched off)
- "Fit to your screen": margin for sides and top/bottom (0-10 %)
- Own on-screen keyboard in search with live results while typing
- Switch the playlist from the header when there are two or more
- On phones the app stays in landscape; the "add playlist" screen and the player button row can be swiped

**Boomer mode**
- Mode for older relatives, set up by someone else (Settings > Boomer Mode, PIN of the parental control): big channel tiles, only left/right zaps in the player, hidden exit (hold Back for 10 seconds, then PIN), start after boot
- Look is adjustable with a live preview (card size, text size, highlight colour, border, animations, logos) and the tiles can be chosen by hand

**Backup and search**
- Backup can be saved to and loaded from a file (Settings > Backup); more settings are included
- Phone search shows "Continue watching" when the search is empty
- Playlist download identifies itself as a common player (some providers slowed unknown clients)

## 1.1
**Updates and your data**
- In-app updates from GitHub Releases: the app checks once a day and shows "Update available" in the bell; one click downloads and installs
- Release signing via `keystore.properties` (see docs/RELEASE.md) so updates install over the old version and keep history, favorites and settings

**Playlists**
- Xtream: if `get.php` fails or returns no playlist (e.g. custom error codes like 884), the app loads the account through `player_api.php` automatically
- Several playlists at the same time: "Also show" in Settings > Playlists; movies and series merged (duplicate movies once, same series as one series with several sources), "Source" filter in Movies/Series, source switch in Live TV
- Stalker/Ministra portals (portal address + MAC): live channels and movies
- M3U file from the device (file picker) or uploaded from the phone page

**Live TV**
- Rewind live TV (optional on-device buffer, 256 MB – 2 GB), pause without missing anything, "Back to live"
- Record the current show (from the buffer, no second connection), storage internal or USB, recordings list in Live TV
- Endless reconnect for live streams, automatic reconnect when the server ends a stream
- New "Sports" section: sports live now and coming up (from the TV guide), all sports channels

**Player**
- MPEG-DASH (.mpd) streams; unsupported formats show a message instead of crashing

**Interface**
- View options moved from the header to Settings > View, with a live preview of card size and artwork
- Sidebar on the left, right or top; icons only or always with text
- Phones: landscape by default, tap for controls, double-tap left/right to skip

**Sports, playlists, second stream**
- Sports hub with filters: sport (football, basketball, tennis, F1, MMA, ...) and time (now, today, tomorrow, next 48 h)
- In the Live TV list you can switch the playlist (or "All playlists") without going into the settings
- Second stream in the live player: picture-in-picture or split screen, sound from either stream, swap streams. Arrangement, window size (4 sizes) and corner are saved (Settings > Player > Second stream)

**Phone search**
- New button at the bottom of the sidebar: shows a QR code. Scan it and search movies, series and live channels on your phone (a web page served by the TV, same Wi-Fi, nothing to install). Tap a result to play it on the TV; pause, skip, stop and volume buttons included

**Languages**
- Dutch (Nederlands) is the 10th language

**Metadata**
- Own API keys for TMDB and OMDb in Settings > API keys
- Without keys: description, cover, rating, genres, running time and trailer straight from the Xtream provider
- OMDb ratings also without TMDB (lookup by title and year)
- Rating order for sorting and "Top rated": IMDb, Rotten Tomatoes, TMDB, provider

**Interface (new)**
- Settings > View rebuilt: 5 tabs (cards, sidebar, grid, home, categories) with a live preview of every option
- New "Donate" card in the settings (PayPal link and QR code)

**Transfer**
- Transfer history, favorites and settings to another device over Wi-Fi (optionally with playlists)
- QR codes: scan instead of typing the address (add playlist from phone, Wi-Fi transfer, Google sign-in)
- Settings > About: optional donation link (PayPal) with QR code
- Much faster loading of large Xtream accounts: series episodes are fetched when a series is opened instead of 50,000 requests while loading
- Optional backup to Google Drive (sign-in with a code, see docs/GOOGLE_DRIVE.md)
- Read the last crash report on the phone (no clipboard needed)

## 1.0 - first open-source release
- Android TV / Google TV / Fire TV IPTV player for Xtream Codes and M3U playlists
- Home, Movies, Series, Live TV with TV guide and catch-up
- Cinema and grid browse views, filters, search with typo tolerance
- Player with audio/subtitle selection, FFmpeg audio decoder, skip intro/credits, source fallback
- Profiles, parental controls, history, my list, favourites, backup and restore
- 9 languages, 12 colour themes
- Licensed under GPL-3.0
