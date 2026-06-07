package com.example.tez.data.repository

import com.example.tez.data.api.ApiGroupService
import com.example.tez.model.dto.group.LocalExamDTO
import com.example.tez.model.dto.group.ResolvedGroupDTO
import com.example.tez.service.AccessTokenService
import com.example.tez.util.DataUtils.Companion.BEARER
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody

class GroupRepository(
    private val apiGroupService: ApiGroupService,
    private val accessTokenService: AccessTokenService
) {

    private val _groups = MutableStateFlow<List<ResolvedGroupDTO>>(emptyList())
    val groups get() = _groups

    suspend fun getGroups() {
        val accessToken = accessTokenService.getDecryptedAccessToken() ?: return
        _groups.value = apiGroupService.getGroups("$BEARER $accessToken")
    }

    suspend fun addAGroup(name: String, answerKeyPhotos: List<MultipartBody.Part>) {
        val accessToken = accessTokenService.getDecryptedAccessToken() ?: return
        val nameRequestBody = name.toRequestBody("text/plain".toMediaType())
        _groups.value = apiGroupService.addAGroup("$BEARER $accessToken", nameRequestBody, answerKeyPhotos)
    }

    suspend fun addAnExam(localExamDto: LocalExamDTO) {
        val accessToken = accessTokenService.getDecryptedAccessToken() ?: return
        val resolvedExamDto = apiGroupService.addExams("$BEARER $accessToken", localExamDto.groupId, localExamDto.postExamDTO, localExamDto.examPhotos)

        _groups.update { groups ->
            groups.map { group ->
                if (group.id == localExamDto.groupId) {
                    group.copy(exams = group.exams + resolvedExamDto)
                } else {
                    group
                }
            }
        }
    }

}