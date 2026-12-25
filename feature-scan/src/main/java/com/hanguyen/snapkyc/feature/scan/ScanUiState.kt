package com.hanguyen.snapkyc.feature.scan

import androidx.annotation.StringRes

data class ScanUiState(
    @param:StringRes val titleRes: Int = R.string.scan_title,
    val isLoading: Boolean = false
)
