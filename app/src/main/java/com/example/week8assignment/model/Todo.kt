package com.example.week8assignment.model

import com.google.gson.annotations.SerializedName

data class Todo(
    @SerializedName("userId") var uID: Int,
    var userID: Int,
    var id: Int,
    var title: String,
    var completed: Boolean
)
