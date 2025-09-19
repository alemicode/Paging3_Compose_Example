package com.alemicode.pagination3.model

import androidx.room.Embedded
import androidx.room.PrimaryKey
import com.example.paging3demo.model.Urls
import com.example.paging3demo.model.User

data class UnsplashImage(
    @PrimaryKey(autoGenerate = false)
    val id: String,
    @Embedded
    val user: User,
    @Embedded
    val urls: Urls,
    val likes: Int,
)