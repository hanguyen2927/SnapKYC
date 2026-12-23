package com.hanguyen.snapkyc.feature.scan.domain

data class RecognizedLine(val text: String, val box: TextBox, val confidence: Float)
