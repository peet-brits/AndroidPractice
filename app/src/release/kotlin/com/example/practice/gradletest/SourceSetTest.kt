package com.example.practice.gradletest

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.practice.ui.theme.PracticeTheme

@Composable
fun SourceSetTest() {
    Text("You are in release mode.")
}

@Preview(showBackground = true)
@Composable
private fun SourceSetTestPreview() {
    PracticeTheme {
        SourceSetTest()
    }
}