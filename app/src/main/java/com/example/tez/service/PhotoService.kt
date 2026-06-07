package com.example.tez.service

import android.graphics.Bitmap
import okhttp3.MultipartBody

interface PhotoService {

    fun addPhoto(photo: MultipartBody.Part, bitmap: Bitmap)

}