package com.example.tez.viewmodel.main

import android.graphics.Bitmap
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tez.data.repository.GroupRepository
import com.example.tez.data.repository.UserRepository
import com.example.tez.model.dto.group.ResolvedGroupDTO
import com.example.tez.model.dto.user.UserClientDTO
import com.example.tez.service.PhotoService
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import okhttp3.MultipartBody
import kotlin.collections.plus

@HiltViewModel
class HomeViewmodel @Inject constructor(
    private val userRepository: UserRepository,
    private val groupRepository: GroupRepository
) : ViewModel(), PhotoService {

    var examOrGroup by mutableStateOf("")
    var newGroupName by mutableStateOf("")
    var answerPhotos by mutableStateOf<List<MultipartBody.Part>>(emptyList())
    var answerPhotoBitmaps by mutableStateOf<List<Bitmap>>(emptyList())
    var lastAnswerPhotoBitmap by mutableStateOf<Bitmap?>(null)
    var answerPhotoCount by mutableStateOf(0)

    private val _userClientDTO = MutableStateFlow<UserClientDTO?>(null)
    val userClientDto
        get() = _userClientDTO

    private val _groups = MutableStateFlow<List<ResolvedGroupDTO>>(emptyList())
    val groups
        get() = _groups

    init {
        viewModelScope.launch(Dispatchers.IO) {
            userRepository.userClientDto.collect { userClientDto ->

                // looking for if user rolled in with sign process or not
                if (userClientDto == null) {
                    getUser()
                }
                _userClientDTO.value = userClientDto

            }
        }

        viewModelScope.launch(Dispatchers.IO) {
            getGroups()
            groupRepository.groups.collect { groups ->
                _groups.value = groups
            }
        }
    }

    private suspend fun getUser() {
        userRepository.getUser()
    }

    private suspend fun getGroups() {
        groupRepository.getGroups()
    }

    fun addAGroup() {
        viewModelScope.launch(Dispatchers.IO) {
            groupRepository.addAGroup(newGroupName, answerPhotos)
        }
    }

    @Override
    override fun addPhoto(photo: MultipartBody.Part, bitmap: Bitmap) {
        answerPhotos = answerPhotos + photo
        answerPhotoBitmaps = answerPhotoBitmaps + bitmap
        lastAnswerPhotoBitmap = bitmap
        answerPhotoCount = answerPhotos.size
    }

    fun clearExamInfo() {
        examOrGroup = ""
    }
}
