package com.example.tez.model.dto.group

import android.graphics.Bitmap
import okhttp3.MultipartBody

data class LocalExamDTO(
    val groupId: Int,
    val postExamDTO: PostExamDTO,
    val examPhotos: List<MultipartBody.Part>,
    val examPhotoBitmaps: List<Bitmap> = emptyList()
)
