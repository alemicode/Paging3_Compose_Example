package com.alemicode.pagination3.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.alemicode.pagination3.data.remote.UnsplashApi
import com.alemicode.pagination3.model.UnsplashImage

class SearchPagingSource(
    private val unsplashApi: UnsplashApi,
    private val query: String,
) : PagingSource<Int, UnsplashImage>() {
    override fun getRefreshKey(state: PagingState<Int, UnsplashImage>): Int? = state.anchorPosition

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, UnsplashImage> {
        val currentPage = params.key ?: 1
        try {
            val response = unsplashApi.searchImages(query = query, perPage = 10)
            val endOfPaginationReached = response.images.isEmpty()
            return if (endOfPaginationReached.not()) {
                LoadResult.Page(
                    data = response.images,
                    prevKey = currentPage - 1,
                    nextKey = currentPage + 1,
                )
            } else {
                return LoadResult.Page(
                    data = emptyList(),
                    prevKey = null,
                    nextKey = null,
                )
            }
        } catch (e: Exception) {
            return LoadResult.Error(e)
        }
    }
}