package com.alemicode.pagination3.data.remote

import com.alemicode.pagination3.BuildConfig
import com.alemicode.pagination3.model.SearchResult
import com.alemicode.pagination3.model.UnsplashImage
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Query

interface UnsplashApi {
    @Headers("Authorization: Client-ID K_9meeHje_CC7oR2kkBufGAmSOo1HS7XcJfG2wHIIhc")
    @GET("/photos")
    suspend fun getAllImages(
        @Query("page") page: Int,
        @Query("per_page") perPage: Int,
    ): List<UnsplashImage>

    @Headers("Authorization: Client-ID ${BuildConfig.API_KEY}")
    @GET("/search/photos")
    suspend fun searchImages(
        @Query("query") query: String,
        @Query("per_page") perPage: Int,
    ): SearchResult
}