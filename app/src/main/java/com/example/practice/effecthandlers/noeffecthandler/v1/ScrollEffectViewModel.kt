package com.example.practice.effecthandlers.noeffecthandler.v1

import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ScrollEffectViewModel : ViewModel() {
    private val _list = MutableStateFlow(emptyList<String>())
    val list = _list.asStateFlow()
    val snackBarHostState = SnackbarHostState()
    val lazyListState = LazyListState()
    private val isAtBottom = snapshotFlow {
        /* Option 1: you've reached the last visible item.
        val layoutInfo = lazyListState.layoutInfo
        val lastVisibleItem = layoutInfo.visibleItemsInfo.lastOrNull()
        lastVisibleItem?.index == layoutInfo.totalItemsCount - 1
        */

        // Option 2: you've reached the bottom of the last visible item.
        val layoutInfo = lazyListState.layoutInfo
        val lastVisibleItem = layoutInfo.visibleItemsInfo.lastOrNull()
            ?: return@snapshotFlow false
        lastVisibleItem.index == layoutInfo.totalItemsCount - 1 &&
                lastVisibleItem.offset + lastVisibleItem.size <= layoutInfo.viewportEndOffset
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000L),
        false,
    )

    init {
        viewModelScope.launch {
            isAtBottom.collectLatest {
                if (it) {
                    snackBarHostState.showSnackbar("Scrolled to the bottom!")
                }
            }
        }
    }

    fun setList(data: List<String>) {
        _list.value = data
    }
}