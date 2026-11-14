package com.example.practice.effecthandlers.noeffecthandler.v2

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.practice.ui.theme.PracticeTheme
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter

// Homework. Improved with ChatGPT.

@Composable
fun ScrollEffectImprovedRoot() {
    val list = remember {
        List(40) {
            "Improved $it."
        }
    }
    ScrollEffectImproved(list)
}

@Composable
fun ScrollEffectImproved(
    list: List<String>,
    modifier: Modifier = Modifier,
) {
    // The question: do you really want UI-only elements in a view model?
    // There are advantages, like no side effects, but typically view models are for application state.
    val lazyListState = rememberLazyListState()
    val snackBarHostState = remember { SnackbarHostState() }

    // Either "LaunchedEffect()" in a composable, or "init" in a view model.
    LaunchedEffect(lazyListState) {
        snapshotFlow {
            lazyListState.isAtBottom()
        }
            .distinctUntilChanged()
            .filter { it }
            .collect {
                snackBarHostState.showSnackbar("Scrolled to the bottom!")
            }
    }

    Scaffold(
        snackbarHost = {
            SnackbarHost(snackBarHostState)
        },
        modifier = modifier,
    ) { innerPadding ->
        LazyColumn(
            state = lazyListState,
            contentPadding = innerPadding,
            modifier = Modifier
                .fillMaxSize(),
        ) {
            items(list) {
                Text(
                    it,
                    modifier = Modifier
                        .padding(4.dp)
                )
            }
        }
    }
}

private fun LazyListState.isAtBottom(): Boolean {
    val layoutInfo = layoutInfo
    val lastVisibleItem = layoutInfo.visibleItemsInfo.lastOrNull()
        ?: return false
    return lastVisibleItem.index == layoutInfo.totalItemsCount - 1 &&
            lastVisibleItem.offset + lastVisibleItem.size <= layoutInfo.viewportEndOffset
}

@Preview(showBackground = true)
@Composable
private fun ScrollEffectImprovedPreview() {
    PracticeTheme {
        ScrollEffectImprovedRoot()
    }
}