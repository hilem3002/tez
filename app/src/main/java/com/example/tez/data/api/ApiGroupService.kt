package com.example.tez.data.api

import com.example.tez.model.dto.group.PostExamDTO
import com.example.tez.model.dto.group.ResolvedExamDTO
import com.example.tez.model.dto.group.ResolvedGroupDTO
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path

interface ApiGroupService {

    @GET("classes")
    suspend fun getGroups(@Header("Authorization") accessToken: String) : List<ResolvedGroupDTO>

    @Multipart
    @POST("classes")
    suspend fun addAGroup(
        @Header("Authorization") accessToken: String,
        @Part("name") name: RequestBody,
        @Part answerKeyPhotos: List<MultipartBody.Part>
    ) : List<ResolvedGroupDTO>

    @Multipart
    @PUT("classes/{groupId}")
    suspend fun addExams(
        @Header("Authorization") accessToken: String,
        @Path("groupId") groupId: Int,
        @Part("postExamDTO") postExamDTO: PostExamDTO,
        @Part examPhotos: List<MultipartBody.Part>
    ) : ResolvedExamDTO

}



