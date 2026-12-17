# T-400 – Rewinding a live channel through a "shift" archive falls back to live

Fork task (numbered T-400 so it does not collide with upstream task numbers). Status: implemented, unit tested, not device tested.

## Problem
On an HLS live channel there is no local buffer (`TapLogic.tappable` is false for `.m3u8`), so "10 seconds back" goes through the archive (T-062, `rewindLive`). `playArchive` built the archive address from the **start of the show** and asked the player to jump to the offset inside it (`PlayReq.startMs`).

Providers with `catchup-type="shift"` (seen with antifriz, Flussonic behind `?utc=`) answer `…/video.m3u8?utc=START&lutc=NOW` with a master playlist pointing to `timeshift_abs-START.ts.m3u8`. That media playlist holds only about 4 segments (~20 s), has no `#EXT-X-ENDLIST` and moves on in real time (checked with curl on 17 Dec 2026: `MEDIA-SEQUENCE` 0 → 2 within 8 s, `PROGRAM-DATE-TIME` two hours behind live). Media3 treats it as a live window, so a start position minutes into the show lies beyond the window: the player stays in buffering, the stall watchdog shows "Connection stalled – retrying (1/2)", "(2/2)", and playback ends on the live picture.

Playing a past show from its start (TV guide, offset 0) was not affected.

## Change
| File | Change |
|---|---|
| `CatchupLogic.kt` | `startsAtUtc()` (SHIFT, APPEND, DEFAULT without a template on a non-Xtream address) and `startAt()`: for those kinds the offset is added to `utc` and the player starts at 0; for the others (Xtream timeshift, Flussonic ranges, templates) the address keeps the show start and the player jumps as before |
| `Catchup.kt` | `startAt(item, e, offsetSec)` wrapper (same checks as `urlFor`) |
| `PlayerScreen.kt` | `playArchive` uses `Catchup.startAt` and remembers the offset that went into the address (`archBaseMs`) |

### Part 2: seeking inside a "shift" archive show
The same window problem breaks every seek during archive playback (Left/Right steps, fast forward/rewind keys, OK after seeking, digit keys 0–9, touch on the timeline): `player.seekTo` lands outside the ~20 s window. Also `player.duration`/`currentPosition` only describe that window, so the timeline was meaningless.

| File | Change |
|---|---|
| `CatchupLogic.kt` | `showPosMs()`: position in the show from the stream's wall clock (`Timeline.Window.windowStartTimeMs`, from `EXT-X-PROGRAM-DATE-TIME`) plus the player position; without a wall clock it counts from `archBaseMs`; clamped to the show |
| `Catchup.kt` | `seeksByAddress(item)` |
| `PlayerScreen.kt` | `playPos()`/`playDur()` (show time for such archives, the player's values otherwise) feed the timeline loop and `stepSeek`; `seekPos(t)` replaces `player.seekTo` at the four seek sites and reopens the archive (`playArchive(…, seek = true)`, which keeps the screen as it is) for such archives. The once-started position loop reads them through `rememberUpdatedState` |

Not changed: seeking in movies, episodes, Xtream/Flussonic archives (still `player.seekTo`); intro/credits skipping (not used for archive items).

## Tests
- `CatchupStartLogicTest` (11 tests, JVM): shift/append put the offset into the address, Xtream/Flussonic keep the player offset, offset 0, clamping to the show, kinds, show position from the stream clock / from the address offset / clamped. Run locally with `./gradlew testDebugUnitTest --tests 'com.ipvio.stream.Catchup*'`: 24/24 passed (CatchupLogicTest 8, CatchupStartLogicTest 11, CatchupSeekLogicTest 5). `assembleDebug` builds; `behaviour-check.sh`: 94 markers, 0 missing.
- Provider check (curl, 17 Dec 2026): `utc` 24 h and 30 h back return segments with the expected `PROGRAM-DATE-TIME`.
- Emulator (Android TV 14, debug build): old behaviour reproduced (rewind → "Connection stalled – retrying (2/2)"); archive from the guide at offset 0 plays. The fixed build could not be confirmed on the emulator: the debug build's `PlayerScreen` exceeds the ART compiler limit and runs interpreted, so the UI lagged by up to 43 s and the overlay state could not be read reliably. **Not device tested.**

## Device test steps
1. Antifriz (or any `catchup-type="shift"`) playlist, live HLS channel, Live buffer off.
2. Open the controls, press "10 seconds back" several minutes into a show: the archive plays within a few seconds at about 10 s behind live, the "Archive" chip shows, no "Connection stalled".
3. Back returns to live.
4. TV guide → a past show → OK: plays from its start (unchanged).
5. Regression: an Xtream channel with archive: "10 seconds back" still plays the show at the offset.
6. TV guide → a show from yesterday → OK. The timeline shows the show length (e.g. 1:25:00), not ~20 s.
7. Press Right a few times (or hold it), then wait: playback continues at the new point, the timeline matches, no "Connection stalled".
8. Digit key 5: jumps to the middle of the show. Left steps back the same way.
9. Regression: seeking in a movie and in an episode works as before.

## Risks
- Player/IPTV core (CLAUDE.md section 5): small change in the archive start only.
- Providers declared as "shift" whose archive *is* a closed recording now get the later start in the address instead of a seek; the content is the same.
