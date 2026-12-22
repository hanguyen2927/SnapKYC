package com.hanguyen.snapkyc.feature.scan.camera

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class FpsCounterTest {

    private lateinit var counter: FpsCounter

    @BeforeEach
    fun setUp() {
        counter = FpsCounter()
    }

    /**
     * Gửi [count] frame vào counter, cách nhau [intervalNanos], bắt đầu từ [startNanos].
     * Trả về fps của frame cuối cùng.
     */
    private fun feedFrames(count: Int, intervalNanos: Long, startNanos: Long = 0L): Float {
        var fps = 0f
        repeat(count) { i ->
            fps = counter.onFrame(startNanos + i * intervalNanos)
        }
        return fps
    }

    @Test
    fun `first frame returns zero`() {
        val result = feedFrames(1, 33_333_333, 98_765_432_100_000)
        assertEquals(0f, result)
    }

    @Test
    fun `steady 30 fps returns about 30`() {
        val result = feedFrames(31, INTERVAL_30_FPS)
        assertEquals(30f, result, TOLERANCE)
    }

    @Test
    fun `steady 10 fps returns exactly 10`() {
        val result = feedFrames(4, INTERVAL_10_FPS)
        assertEquals(10f, result, TOLERANCE)
        // TODO: feedFrames 4 frame với INTERVAL_10_FPS
        //       kiểm tra = 10f (test này bắt lỗi off-by-one "size - 1")
    }

    @Test
    fun `long gap returns zero because old frames leave the window`() {
        val count = 5
        feedFrames(5, INTERVAL_30_FPS)
        val lastFrame = counter.onFrame((count - 1) * INTERVAL_30_FPS + 2 * ONE_SECOND)
        assertEquals(0f, lastFrame)
    }

    @Test
    fun `speed change from 30 to 10 fps ends near 10`() {
        val count = 31
        feedFrames(count, INTERVAL_30_FPS)
        val startNanos = (count - 1) * INTERVAL_30_FPS + INTERVAL_10_FPS
        val frame10 = feedFrames(10, INTERVAL_10_FPS, startNanos)
        assertEquals(10f, frame10, TOLERANCE)
    }

    private companion object {
        const val ONE_SECOND = 1_000_000_000L
        const val INTERVAL_30_FPS = 33_333_333L   // 1s / 30
        const val INTERVAL_10_FPS = 100_000_000L  // 1s / 10
        const val TOLERANCE = 0.5f
    }
}
