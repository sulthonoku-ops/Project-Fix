package com.example.projectfix

data class Question(
    val id: Int,
    val questionText: String,
    val optionA: String,
    val optionB: String,
    val optionC: String,
    val optionD: String,
    val correctAnswer: Int // 1 untuk A, 2 untuk B, 3 untuk C, 4 untuk D
)