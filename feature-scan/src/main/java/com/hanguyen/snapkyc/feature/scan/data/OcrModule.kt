package com.hanguyen.snapkyc.feature.scan.data

import androidx.camera.core.ImageProxy
import com.hanguyen.snapkyc.feature.scan.domain.TextRecognizer
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
internal abstract class OcrModule {
    @Binds
    abstract fun bindTextRecognizer(impl: MlKitTextRecognizer): TextRecognizer<ImageProxy>
}
