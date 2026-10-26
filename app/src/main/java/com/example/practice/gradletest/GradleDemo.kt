package com.example.practice.gradletest

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.practice.ui.theme.PracticeTheme

@Composable
fun GradleDemo(modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        SourceSetTest()
    }
}

@Preview(showBackground = true)
@Composable
private fun GradleDemoPreview() {
    PracticeTheme {
        GradleDemo()
    }
}