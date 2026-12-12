package com.example.practice.material3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.example.practice.icons.AppIcons
import com.example.practice.ui.theme.PracticeTheme
import kotlinx.coroutines.launch

/* Scaffold Observations.
#1. The snack bar will appear INSIDE the "contentWindowInsets", along with the content.

#2. If you do not specify IME padding anywhere the snack bar will be hidden behind the keyboard.
    IME on the snack bar will be in addition to any bottom insets on the content,
        which can look really weird, e.g. 200.dp bottom inset (demo 1).
    IME on the content insets will look much better (preferred, demo 2).
    IME on the snack will work if content bottom is 0.dp,
        but then you need to specify the bottom insets elsewhere (demo 3).
    EDIT: safeDrawing includes IME, navigationBars (bottom) does not.

#3. In most cases you want the scaffold to take care of placement,
    but for advanced layouts you can place it as a separate component (demo 4).

#4. What about a floating action button?
    While it's possible to create a custom one
        https://chatgpt.com/c/6b18cab0-7454-83ea-a013-d17561978fea
    the downside is that I need to manage how these controls interact with each other.
    Rather just stick to a scaffold (demo 5).
 */

@Composable
fun SnackBarMixedInsets() {
    val snackBarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var i by rememberSaveable { mutableIntStateOf(0) }

    //Demo1_WeirdFloating(
    //Demo2_Better(
    //Demo3_SnackPadding(
    //Demo4_NoScaffold(
    Demo5_FAB(
        snackBarHostState,
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text("Welcome.")
            Button(
                onClick = {
                    scope.launch {
                        snackBarHostState.showSnackbar("This is your snack bar #${++i}.")
                    }
                }
            ) {
                Text("Show the snack bar.")
            }
            TextField(rememberTextFieldState())
            HorizontalDivider(thickness = 1.dp)
            Text("A ".repeat(1000))
        }
    }
}

@Composable
private fun Demo1_WeirdFloating(
    snackBarHostState: SnackbarHostState,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Scaffold(
        modifier = modifier,
        contentWindowInsets = WindowInsets(
            left = 50.dp,
            top = 200.dp,
            right = 50.dp,
            bottom = 200.dp,
        ),
        snackbarHost = {
            SnackbarHost(
                hostState = snackBarHostState,
                modifier = Modifier
                    .imePadding() // keyboard padding + the 200.dp specified above = very weird.
            )
        },
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) { content() }
    }
}

@Composable
private fun Demo2_Better(
    snackBarHostState: SnackbarHostState,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Scaffold(
        modifier = modifier,
        // Both these options work as desired.
        contentWindowInsets = WindowInsets.safeDrawing,
//            .union(WindowInsets.ime), // I don't need this when I have safeDrawing.
//        contentWindowInsets = WindowInsets(
//            left = 50.dp,
//            top = 200.dp,
//            right = 50.dp,
//            bottom = 200.dp,
//        ).union(WindowInsets.ime),
        snackbarHost = {
            SnackbarHost(
                hostState = snackBarHostState,
            )
        },
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) { content() }
    }
}

@Composable
private fun Demo3_SnackPadding(
    snackBarHostState: SnackbarHostState,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Scaffold(
        modifier = modifier,
//        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        contentWindowInsets = WindowInsets.safeDrawing.only(
            WindowInsetsSides.Top + WindowInsetsSides.Horizontal
        ),
        snackbarHost = {
            SnackbarHost(
                hostState = snackBarHostState,
                modifier = Modifier
                    .imePadding(), // This works because content bottom is 0.dp.
            )
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .navigationBarsPadding() // Bottom padding from outside the scaffold.
                .padding(innerPadding)
        ) {
            content()
        }
    }
}

@Composable
private fun Demo4_NoScaffold(
    snackBarHostState: SnackbarHostState,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Box {
        Surface(
            modifier = modifier,
        ) {
            Column(
                modifier = Modifier
                    .safeDrawingPadding() // all four sides
            ) {
                content()
            }
        }
        DemoSnackBarHost(
            snackBarHostState = snackBarHostState,
            modifier = Modifier.align(Alignment.BottomCenter),
        )
    }
}

@Composable
fun DemoSnackBarHost(
    snackBarHostState: SnackbarHostState,
    modifier: Modifier = Modifier,
) {
    SnackbarHost(
        hostState = snackBarHostState,
        modifier = modifier
            .windowInsetsPadding(
                WindowInsets.safeDrawing
//                    .union(WindowInsets.ime) // I don't need this when I have safeDrawing.
            )
        //.padding(bottom = 24.dp)
    )
}

@Composable
private fun Demo5_FAB(
    snackBarHostState: SnackbarHostState,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Scaffold(
        modifier = modifier,
//        contentWindowInsets = WindowInsets.safeDrawing, // This includes IME.
        contentWindowInsets = WindowInsets.safeDrawing.only(
            WindowInsetsSides.Top + WindowInsetsSides.Horizontal
        )
            .union(WindowInsets.navigationBars) // This excludes IME.
            .union(WindowInsets.ime),
        floatingActionButton = {
            FloatingActionButton(
                onClick = {}
            ) {
                Icon(
                    imageVector = AppIcons.Add,
                    contentDescription = "Add",
                )
            }
        },
        snackbarHost = {
            SnackbarHost(
                hostState = snackBarHostState,
            )
        },
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) { content() }
    }
}

@PreviewLightDark
@Composable
private fun SnackBarMixedInsetsPreview() {
    PracticeTheme {
        SnackBarMixedInsets()
    }
}