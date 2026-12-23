package com.hanguyen.snapkyc.feature.scan.domain

class FrameToViewMapper(val imageW: Float, val imageH: Float, val viewW: Float, val viewH: Float) {
    private val scale = maxOf(viewW / imageW, viewH / imageH)
    private val dx = (viewW - imageW * scale) / 2
    private val dy = (viewH - imageH * scale) / 2
    fun map(box: TextBox): TextBox {
        val screenLeft = box.left * scale + dx
        val screenRight = box.right * scale + dx
        val screenTop = box.top * scale + dy
        val screenBottom = box.bottom * scale + dy
        return TextBox(screenLeft, screenTop, screenRight, screenBottom)
    }
}
