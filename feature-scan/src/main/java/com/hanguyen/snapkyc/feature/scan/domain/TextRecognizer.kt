package com.hanguyen.snapkyc.feature.scan.domain

interface TextRecognizer<T> : AutoCloseable {
    /**
     * Runs OCR on [frame].
     *
     * Calls [onResult] exactly once, on success or failure.
     * Does not close [frame]; the caller must close it inside [onResult].
     */
    fun recognize(frame: T, onResult: (Result<OcrResult>) -> Unit)
}
