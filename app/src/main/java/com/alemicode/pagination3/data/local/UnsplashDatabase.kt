package com.alemicode.pagination3.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.alemicode.pagination3.data.local.dao.UnsplashImageDao
import com.alemicode.pagination3.data.local.dao.UnsplashRemoteKeysDao
import com.alemicode.pagination3.model.UnsplashImage
import com.alemicode.pagination3.model.UnsplashRemoteKeys

@Database(entities = [UnsplashImage::class, UnsplashRemoteKeys::class], version = 1)
abstract class UnsplashDatabase : RoomDatabase() {
    abstract fun unsplashImageDao(): UnsplashImageDao

    abstract fun unsplashRemoteKeysDao(): UnsplashRemoteKeysDao
}