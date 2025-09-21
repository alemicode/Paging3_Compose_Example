package com.alemicode.pagination3.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.ExperimentalPagingApi
import androidx.paging.cachedIn
import com.alemicode.pagination3.data.repository.UnsplashImageRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject

@ExperimentalPagingApi
@HiltViewModel
class HomeViewModel
    @Inject
    constructor(
        repository: UnsplashImageRepository,
    ) : ViewModel() {
        val getAllImages = repository.getAllImages().cachedIn(viewModelScope)
    }