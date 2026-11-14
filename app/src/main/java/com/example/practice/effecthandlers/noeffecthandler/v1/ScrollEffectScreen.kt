package com.example.practice.effecthandlers.noeffecthandler.v1

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.practice.ui.theme.PracticeTheme

// Homework. First attempt.

@Composable
fun ScrollEffectScreen(
    list: List<String>,
) {
    val viewModel = viewModel<ScrollEffectViewModel>()
    val listData by viewModel.list.collectAsStateWithLifecycle()

    LaunchedEffect(list) {
        viewModel.initialise(list)
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        snackbarHost = {
            SnackbarHost(
                hostState = viewModel.snackBarHostState
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            state = viewModel.lazyListState,
        ) {
            items(listData) { item ->
                Text(
                    item,
                    modifier = Modifier
                        .padding(4.dp)
                )
            }
        }
    }
}

@Composable
fun ScrollEffectScreenDemo() {
    val list = remember {
        List(40) {
            stretch(('A'..'Z').random())
        }
    }
    ScrollEffectScreen(list)
}

private fun stretch(char: Char) =
    char.uppercaseChar() + char.lowercase().repeat(2)

@Preview(showBackground = true)
@Composable
private fun ScrollEffectScreenPreview() {
    PracticeTheme {
        ScrollEffectScreenDemo()
    }
}