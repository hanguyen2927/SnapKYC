package com.hanguyen.snapkyc.feature.face

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@HiltViewModel
class FaceViewModel @Inject constructor() : ViewModel() {
    private val _uiState = MutableStateFlow(FaceUiState())
    val uiState: StateFlow<FaceUiState> = _uiState.asStateFlow()
}
