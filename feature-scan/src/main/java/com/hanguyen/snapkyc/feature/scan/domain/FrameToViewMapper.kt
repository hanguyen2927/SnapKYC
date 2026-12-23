package com.hanguyen.snapkyc.feature.scan.domain

class FrameToViewMapper(val imageW: Float, val imageH: Float, val viewW: Float, val viewH: Float) {
    fun map(box: TextBox): TextBox {
        val scale = maxOf(viewW / imageW, viewH / imageH)
        val dx = (viewW - imageW * scale) / 2
        val dy = (viewH - imageH * scale) / 2

        val screenLeft = box.left * scale + dx
        val screenRight = box.right * scale + dx
        val screenTop = box.top * scale + dy
        val screenBottom = box.bottom * scale + dy
        return TextBox(screenLeft, screenTop, screenRight, screenBottom)
    }
}