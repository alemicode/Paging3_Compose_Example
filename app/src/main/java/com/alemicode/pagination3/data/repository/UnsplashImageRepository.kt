package com.alemicode.pagination3.data.repository

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.alemicode.pagination3.data.local.UnsplashDatabase
import com.alemicode.pagination3.data.paging.SearchPagingSource
import com.alemicode.pagination3.data.paging.UnsplashRemoteMediator
import com.alemicode.pagination3.data.remote.UnsplashApi
import com.alemicode.pagination3.model.UnsplashImage
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UnsplashImageRepository
    @Inject
    constructor(
        private val unsplashApi: UnsplashApi,
        private val unsplashDatabase: UnsplashDatabase,
    ) {
        @OptIn(ExperimentalPagingApi::class)
        fun getAllImages(): Flow<PagingData<UnsplashImage>> =
            Pager(
                config = PagingConfig(pageSize = 10),
                remoteMediator = UnsplashRemoteMediator(unsplashApi, unsplashDatabase),
                pagingSourceFactory = { unsplashDatabase.unsplashImageDao().getAllImages() },
            ).flow


        fun searchImages(query: String): Flow<PagingData<UnsplashImage>> =
            Pager(
                config = PagingConfig(pageSize = 10),
                pagingSourceFactory = {
                    SearchPagingSource(unsplashApi = unsplashApi, query = query)
                },
            ).flow
    }