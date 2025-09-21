package com.alemicode.pagination3.di

import android.content.Context
import androidx.room.Room
import com.alemicode.pagination3.data.local.UnsplashDatabase
import com.alemicode.pagination3.util.Constants.UNSPLASH_DATABASE
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object LocalModule {
    @Provides
    @Singleton
    fun provideRoomDataBase(
        @ApplicationContext context: Context,
    ): UnsplashDatabase =
        Room
            .databaseBuilder(
                context = context,
                klass = UnsplashDatabase::class.java,
                name = UNSPLASH_DATABASE,
            ).build()
}