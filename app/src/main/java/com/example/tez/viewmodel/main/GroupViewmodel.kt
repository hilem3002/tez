package com.example.tez.viewmodel.main

import android.R.string.no
import android.graphics.Bitmap
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tez.data.repository.GroupRepository
import com.example.tez.model.dto.group.LocalExamDTO
import com.example.tez.model.dto.group.PostExamDTO
import com.example.tez.model.dto.group.ResolvedGroupDTO
import com.example.tez.service.PhotoService
import com.example.tez.util.MathUtils
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import okhttp3.MultipartBody

@HiltViewModel
class GroupViewmodel @Inject constructor(
    private val groupRepository: GroupRepository
) : ViewModel(), PhotoService {

    private val _group = MutableStateFlow<ResolvedGroupDTO?>(null)
    val group get() = _group

    var average by mutableDoubleStateOf(0.0)

    var fullName by mutableStateOf("")
    var no by mutableStateOf("")
    var exams by mutableStateOf<List<LocalExamDTO>>(emptyList())
    var examPhotos by mutableStateOf<List<MultipartBody.Part>>(emptyList())
    var examPhotoBitmaps by mutableStateOf<List<Bitmap>>(emptyList())
    var lastExamPhotoBitmap by mutableStateOf<Bitmap?>(null)
    var examPhotoCount by mutableIntStateOf(0)

    fun setCurrentGroup(index: Int, groups: List<ResolvedGroupDTO>) {
        group.value = groups[index]
    }

    fun calculateAverage(): Double {
        _group.value?.let { group ->
            val scoreList = group.exams.map { exam -> exam.score }
            return MathUtils.getAverage(scoreList)
        }
        return 0.0
    }

    fun setAverage() {
        average = calculateAverage()
    }

    fun addAllExams() {
        exams.forEach { exams -> addAnExam(exams) }
    }

    fun addAnExam(localExamDto: LocalExamDTO) {
        viewModelScope.launch(Dispatchers.IO) {
            _group.value?.let { groupRepository.addAnExam(localExamDto) }
        }
    }

    fun clearExamInfo() {
        fullName = ""
        no = ""
        examPhotos = emptyList()
        examPhotoBitmaps = emptyList()
        lastExamPhotoBitmap = null
        examPhotoCount = 0
    }

    @Override
    override fun addPhoto(photo: MultipartBody.Part, bitmap: Bitmap) {
        examPhotos = examPhotos + photo
        examPhotoBitmaps = examPhotoBitmaps + bitmap
        lastExamPhotoBitmap = bitmap
        examPhotoCount = examPhotos.size
    }

    fun createAnExam() {
        val newLocalExamDto =
            LocalExamDTO(
                groupId = _group.value?.id ?: 0,
                postExamDTO = PostExamDTO(fullName = fullName, no = no),
                examPhotos = examPhotos,
                examPhotoBitmaps = examPhotoBitmaps
            )
        exams = exams + newLocalExamDto
    }
}
