package com.example.tez.model.dto.group

data class ResolvedGroupDTO(
    val id: Int,
    val name: String,
    val examCount: Int,
    val answerKeyImageUri: String,
    val exams: List<ResolvedExamDTO>
)
