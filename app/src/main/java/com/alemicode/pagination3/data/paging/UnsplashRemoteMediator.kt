package com.alemicode.pagination3.data.paging

import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import androidx.room.withTransaction
import com.alemicode.pagination3.data.local.UnsplashDatabase
import com.alemicode.pagination3.data.remote.UnsplashApi
import com.alemicode.pagination3.model.UnsplashImage
import com.alemicode.pagination3.model.UnsplashRemoteKeys
import com.alemicode.pagination3.util.Constants.ITEMS_PER_PAGE
import kotlinx.coroutines.delay

@OptIn(ExperimentalPagingApi::class)
class UnsplashRemoteMediator(
    private val unsplashApi: UnsplashApi,
    private val unsplashDatabase: UnsplashDatabase,
) : RemoteMediator<Int, UnsplashImage>() {
    private val unsplashRemoteKeysDao = unsplashDatabase.unsplashRemoteKeysDao()
    private val unsplashImageDao = unsplashDatabase.unsplashImageDao()

    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, UnsplashImage>,
    ): MediatorResult {
        return try {
            delay(5000)
            val currentPage =
                when (loadType) {
                    LoadType.REFRESH -> {
                        val remoteKeys = getRemoteKeyClosestToCurrentPosition(state)
                        remoteKeys?.nextPage?.minus(1) ?: 1
                    }

                    LoadType.APPEND -> {
                        val remotekeys = getRemoteKeyForLastItem(state)
                        val nextPage =
                            remotekeys?.nextPage ?: return MediatorResult.Success(
                                endOfPaginationReached = remotekeys != null,
                            )
                        nextPage
                    }

                    LoadType.PREPEND -> {
                        val remotekeys = getRemoteKeyForFirstItem(state)
                        val prevPage =
                            remotekeys?.prevPage ?: return MediatorResult.Success(
                                endOfPaginationReached = remotekeys != null,
                            )
                        prevPage
                    }
                }

            val response = unsplashApi.getAllImages(page = currentPage, perPage = ITEMS_PER_PAGE)
            val endOfPaginationReached = response.isEmpty()
            val prevPage = if (currentPage == 1) null else currentPage.minus(1)
            val nextPage = if (endOfPaginationReached) null else currentPage.plus(1)
            unsplashDatabase.withTransaction {
                if (loadType == LoadType.REFRESH) {
                    unsplashRemoteKeysDao.deleteAllRemoteKeys()
                    unsplashImageDao.deleteAllImages()
                }
                val keys =
                    response.map {
                        UnsplashRemoteKeys(
                            id = it.id,
                            prevPage = prevPage,
                            nextPage = nextPage,
                        )
                    }
                unsplashRemoteKeysDao.addAllRemoteKeys(keys)
                unsplashImageDao.addImages(response)
            }
            MediatorResult.Success(endOfPaginationReached = endOfPaginationReached)
        } catch (e: Exception) {
            MediatorResult.Error(e)
        }
    }

    private suspend fun getRemoteKeyClosestToCurrentPosition(state: PagingState<Int, UnsplashImage>): UnsplashRemoteKeys? {
        val anchorPosition = state.anchorPosition ?: return null
        val closestItem = state.closestItemToPosition(anchorPosition) ?: return null
        return unsplashRemoteKeysDao.getRemoteKeys(closestItem.id)
    }

    private suspend fun getRemoteKeyForFirstItem(state: PagingState<Int, UnsplashImage>): UnsplashRemoteKeys? {
        val firstData =
            state.pages
                .firstOrNull { it.data.isNotEmpty() }
                ?.data
                ?.firstOrNull()
        return firstData?.let {
            unsplashRemoteKeysDao.getRemoteKeys(it.id)
        }
    }

    private suspend fun getRemoteKeyForLastItem(state: PagingState<Int, UnsplashImage>): UnsplashRemoteKeys? {
        val lastData =
            state.pages
                .lastOrNull { it.data.isNotEmpty() }
                ?.data
                ?.lastOrNull()
        return lastData?.let {
            unsplashRemoteKeysDao.getRemoteKeys(it.id)
        }
    }
}
























