package com.univ.newsapp

import androidx.compose.ui.graphics.Color

data class NewsItem(
    val title: String,
    val description: String,
    val imageRes: Int,
    val iconColor: Color
)