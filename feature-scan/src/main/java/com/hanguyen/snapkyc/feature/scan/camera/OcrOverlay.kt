package com.hanguyen.snapkyc.feature.scan.camera

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.hanguyen.snapkyc.feature.scan.domain.FrameToViewMapper
import com.hanguyen.snapkyc.feature.scan.domain.OcrResult

@Composable
internal fun OcrOverlay(ocr: OcrResult, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val mapper = FrameToViewMapper(
            imageW = ocr.imageWidth.toFloat(),
            imageH = ocr.imageHeight.toFloat(),
            viewW = size.width,
            viewH = size.height,
        )
        val stroke = Stroke(width = 2.dp.toPx())

        ocr.lines.forEach { line ->
            val box = mapper.map(line.box)
            drawRect(
                color = Color.Green,
                topLeft = Offset(box.left, box.top),
                size = Size(box.right - box.left, box.bottom - box.top),
                style = stroke,
            )
        }
    }
}
