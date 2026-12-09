package com.example.practice.bugs

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

// https://issuetracker.google.com/issues/594470863

@Composable
fun Demo() {
    Column(
        modifier = Modifier.fillMaxHeight() // this adds the keyboard.
//        modifier = Modifier.height(400.dp) // no keyboard.
    ) {
        TextField(rememberTextFieldState())
    }
}

@Preview(showBackground = true) //, heightDp = 300) // this also adds the keyboard.
@Composable
private fun DemoPreview() {
//    PracticeTheme {
        Demo()
//    }
}