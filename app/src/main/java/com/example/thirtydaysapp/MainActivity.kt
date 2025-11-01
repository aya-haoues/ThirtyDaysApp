package com.example.thirtydaysapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.thirtydaysapp.data.DataSource
import com.example.thirtydaysapp.ui.components.TipListScreen
import com.example.thirtydaysapp.ui.theme.ThirtyDaysAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ThirtyDaysAppTheme {
                val tips = DataSource.tips
                TipListScreen(tipList = tips)
            }
        }
    }
}
