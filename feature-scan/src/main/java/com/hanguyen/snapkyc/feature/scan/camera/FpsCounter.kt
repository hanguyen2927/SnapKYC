package com.hanguyen.snapkyc.feature.scan.camera

/**
 * Measures how many frames per second arrive, over a sliding time window.
 *
 * Not thread-safe: call it from one thread only (the analyzer's single-thread executor).
 */
class FpsCounter(private val windowNanos: Long = 1_000_000_000L) { // 1 second

    init {
        require(windowNanos > 0) { "windowNanos must be > 0" }
    }

    private val timestamps = ArrayDeque<Long>()

    fun onFrame(timestampNanos: Long): Float {
        timestamps.addLast(timestampNanos)

        val cutoff = timestampNanos - windowNanos
        while (timestamps.first() < cutoff) {
            timestamps.removeFirst()
        }

        if (timestamps.size < 2) return 0f

        val spanNanos = timestamps.last() - timestamps.first()
        if (spanNanos <= 0) return 0f
        val intervals = timestamps.size - 1
        return (intervals * 1_000_000_000.0 / spanNanos).toFloat()
    }

    fun reset() = timestamps.clear()
}
