package com.hanguyen.snapkyc.feature.scan.domain

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class FrameToViewMapperTest {

    /** All tests use an upright 720x1280 image; only the view size changes. */
    private fun mapperFor(viewW: Float, viewH: Float) =
        FrameToViewMapper(imageW = 720f, imageH = 1280f, viewW = viewW, viewH = viewH)

    /** Maps a single point by using a box with zero width and height. */
    private fun FrameToViewMapper.mapPoint(x: Float, y: Float): TextBox =
        map(TextBox(left = x, top = y, right = x, bottom = y))

    private fun assertPoint(expectedX: Float, expectedY: Float, actual: TextBox) {
        assertEquals(expectedX, actual.left, TOLERANCE, "x")
        assertEquals(expectedY, actual.top, TOLERANCE, "y")
    }

    @Test
    fun `same aspect ratio only scales`() {
        // view 1080x1920, point (360, 640) -> (540, 960)
        val mapper = mapperFor(1080f, 1920f)
        val actual = mapper.mapPoint(360f, 640f)
        assertPoint(540f, 960f, actual)
    }

    @Test
    fun `image center maps to view center when sides are cropped`() {
        // view 1080x2340, point (360, 640) -> (540, 1170)
        val mapper = mapperFor(1080f, 2340f)
        val actual = mapper.mapPoint(360f, 640f)
        assertPoint(540f, 1170f, actual)
    }

    @Test
    fun `taller view crops left and right`() {
        // view 1080x2340, point (100, 200) -> (64.7, 365.6)
        val mapper = mapperFor(1080f, 2340f)
        val actual = mapper.mapPoint(100f, 200f)
        assertPoint(64.7f, 365.6f, actual)
    }

    @Test
    fun `wider view crops top and bottom`() {
        // view 1080x1600, point (0, 0) -> (0, -160)
        val mapper = mapperFor(1080f, 1600f)
        val actual = mapper.mapPoint(0f, 0f)
        assertPoint(0f, -160f, actual)
    }

    @Test
    fun `full box test`() {
        // view 1080x1920, TextBox(100f, 200f, 500f, 300f) becomes TextBox(150f, 300f, 750f, 450f)
        val mapper = mapperFor(1080f, 1920f)
        val actual = mapper.map(TextBox(100f, 200f, 500f, 300f))
        val expectedPoint = TextBox(150f, 300f, 750f, 450f)
        assertEquals(expectedPoint, actual)
    }

    private companion object {
        const val TOLERANCE = 0.1f
    }
}
