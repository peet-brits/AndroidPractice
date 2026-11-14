package com.example.practice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.practice.effecthandlers.noeffecthandler.LazyColumnRoot
import com.example.practice.effecthandlers.noeffecthandler.ScrollEffectScreenDemo
import com.example.practice.ui.theme.PracticeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticeTheme {
                //BasicScreen()

                // material 3
                //MaterialScreen()

                // side effects & effect handlers
                //ScrollEffectScreenDemo()
                LazyColumnRoot()
            }
        }
    }
}

@Composable
private fun BasicScreen() {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Demo(
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
fun Demo(modifier: Modifier = Modifier) {
    // material 3
    // See above: MaterialScreen() instead of BasicScreen()

    // layouts
    //ProjectCardDemo(modifier)

    // tasky
    //ColumnDividerDemo(modifier)

    // modifiers
    //ClipDemoScreen(modifier)

    // theme
    //ThemeDemo(modifier)

    // advanced layouts & modifiers
    //IntrinsicDemo(modifier) -- preview only
    //OverflowDemo(modifier)
    //LazyMindMapDemo(modifier)
    //LazyMindMapFlexibleRoot()

    // gradle
    //GradleDemo(modifier)

    // side effects & effect handlers
    // See above: ScrollEffectScreenDemo()
}

@Preview(showBackground = true)
@Composable
fun DemoPreview() {
    PracticeTheme {
        Demo()
    }
}