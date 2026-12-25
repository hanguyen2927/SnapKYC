package com.hanguyen.snapkyc.feature.scan.domain

data class OcrResult(val lines: List<RecognizedLine>, val imageWidth: Int, val imageHeight: Int)
