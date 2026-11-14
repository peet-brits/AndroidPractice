package com.example.practice.effecthandlers.noeffecthandler.v1

import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

class ScrollEffectViewModel : ViewModel() {
    private val _list = MutableStateFlow(emptyList<String>())
    val list = _list.asStateFlow()

    val snackBarHostState = SnackbarHostState()
    val lazyListState = LazyListState()

    private fun LazyListState.isAtBottom(): Boolean {
        val layoutInfo = layoutInfo

        /* Option 1: you've reached the last visible item.
        val lastVisibleItem = layoutInfo.visibleItemsInfo.lastOrNull()
        lastVisibleItem?.index == layoutInfo.totalItemsCount - 1
        */

        // Option 2: you've reached the bottom of the last visible item.
        val lastVisibleItem = layoutInfo.visibleItemsInfo.lastOrNull()
            ?: return false
        return lastVisibleItem.index == layoutInfo.totalItemsCount - 1 &&
                lastVisibleItem.offset + lastVisibleItem.size <= layoutInfo.viewportEndOffset
    }

    /*
    private val isAtBottom = snapshotFlow {
        lazyListState.isAtBottom()
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000L),
        false
    )
    */

    init {
        /*
        viewModelScope.launch {
            isAtBottom.collect {
                if (it) {
                    snackBarHostState.showSnackbar("Scrolled to the bottom!")
                }
            }
        }
        */

        snapshotFlow {
            lazyListState.isAtBottom()
        }
            .distinctUntilChanged()
            .onEach { isScrolledToEnd ->
                if (isScrolledToEnd) {
                    snackBarHostState.showSnackbar("Scrolled to the bottom!")
                }
            }
            .launchIn(viewModelScope)
    }

    fun initialise(data: List<String>) {
        _list.value = data
    }
}