package com.ipvio.stream

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.TimeZone

/** T-400: starting an archive show at an offset (rewind on a live channel). */
class CatchupStartLogicTest {
    private val utc = TimeZone.getTimeZone("UTC")
    private val start = 1714587300L
    private val end = start + 45 * 60
    private val now = start + 3 * 3600
    private val live = "http://x.tv/s/key/ch/video.m3u8"

    @Test fun shiftPutsTheOffsetIntoTheAddress() {
        val s = CatchupLogic.startAt(CatchupInfo(CatchupLogic.SHIFT, 7), live, start, end, now, utc, 1780)
        assertEquals("$live?utc=${start + 1780}&lutc=$now", s?.url)
        assertEquals(0L, s?.playerMs)
    }

    @Test fun appendPutsTheOffsetIntoTheAddress() {
        val s = CatchupLogic.startAt(CatchupInfo(CatchupLogic.APPEND, 7), live, start, end, now, utc, 60)
        assertEquals("$live?utc=${start + 60}&lutc=$now", s?.url)
        assertEquals(0L, s?.playerMs)
    }

    @Test fun xtreamKeepsTheShowStartAndSeeksInThePlayer() {
        val x = "http://h.tv:8080/live/u/p/123.ts"
        val s = CatchupLogic.startAt(CatchupInfo(CatchupLogic.XC, 7), x, start, end, now, utc, 600)
        assertEquals(CatchupLogic.url(CatchupInfo(CatchupLogic.XC, 7), x, start, end, now, utc), s?.url)
        assertEquals(600_000L, s?.playerMs)
    }

    @Test fun flussonicKeepsTheShowStartAndSeeksInThePlayer() {
        val f = "http://f.tv/ch/index.m3u8"
        val s = CatchupLogic.startAt(CatchupInfo(CatchupLogic.FLUSSONIC, 7), f, start, end, now, utc, 600)
        assertEquals("http://f.tv/ch/index-$start-${end - start}.m3u8", s?.url)
        assertEquals(600_000L, s?.playerMs)
    }

    @Test fun noOffsetIsTheShowFromItsStart() {
        val i = CatchupInfo(CatchupLogic.SHIFT, 7)
        val s = CatchupLogic.startAt(i, live, start, end, now, utc, 0)
        assertEquals(CatchupLogic.url(i, live, start, end, now, utc), s?.url)
        assertEquals(0L, s?.playerMs)
    }

    @Test fun offsetIsClampedToTheShow() {
        val s = CatchupLogic.startAt(CatchupInfo(CatchupLogic.SHIFT, 7), live, start, end, now, utc, 99_999)
        assertEquals("$live?utc=$end&lutc=$now", s?.url)
        val neg = CatchupLogic.startAt(CatchupInfo(CatchupLogic.SHIFT, 7), live, start, end, now, utc, -5)
        assertEquals("$live?utc=$start&lutc=$now", neg?.url)
    }

    @Test fun whichKindsStartAtUtc() {
        assertTrue(CatchupLogic.startsAtUtc(CatchupInfo(CatchupLogic.SHIFT, 1), live))
        assertTrue(CatchupLogic.startsAtUtc(CatchupInfo(CatchupLogic.DEFAULT, 1), live))
        assertFalse(CatchupLogic.startsAtUtc(CatchupInfo(CatchupLogic.DEFAULT, 1, "http://a/{utc}/{duration}"), live))
        assertFalse(CatchupLogic.startsAtUtc(CatchupInfo(CatchupLogic.XC, 1), "http://h.tv/live/u/p/1.ts"))
        assertFalse(CatchupLogic.startsAtUtc(CatchupInfo(CatchupLogic.FLUSSONIC, 1), live))
    }

    @Test fun showPositionFromTheStreamClock() {
        // Window starts 10 min into the show, player 30 s into the window
        val ws = (start + 600) * 1000L
        assertEquals(630_000L, CatchupLogic.showPosMs(start, end, ws, 30_000L, baseMs = 0L))
    }

    @Test fun showPositionWithoutStreamClockCountsFromTheAddressOffset() {
        assertEquals(330_000L, CatchupLogic.showPosMs(start, end, Long.MIN_VALUE + 1, 30_000L, baseMs = 300_000L))
        assertEquals(330_000L, CatchupLogic.showPosMs(start, end, 0L, 30_000L, baseMs = 300_000L))
    }

    @Test fun showPositionStaysInsideTheShow() {
        assertEquals((end - start) * 1000L, CatchupLogic.showPosMs(start, end, (end + 60) * 1000L, 0L, 0L))
        assertEquals(0L, CatchupLogic.showPosMs(start, end, (start - 60) * 1000L, 0L, 0L))
        assertEquals(300_000L, CatchupLogic.showPosMs(start, end, 0L, -5L, 300_000L))
    }

    @Test fun unknownKindHasNoAddress() {
        assertNull(CatchupLogic.startAt(CatchupInfo(-1, 1), live, start, end, now, utc, 60))
    }
}
