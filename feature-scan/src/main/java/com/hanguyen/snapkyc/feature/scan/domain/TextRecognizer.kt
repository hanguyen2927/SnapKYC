package com.hanguyen.snapkyc.feature.scan.domain

interface TextRecognizer<T> : AutoCloseable {
    fun recognize(frame: T, onResult: (Result<OcrResult>) -> Unit)
}
