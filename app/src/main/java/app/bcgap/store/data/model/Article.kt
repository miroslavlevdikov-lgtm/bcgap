package app.bcgap.store.data.model

import androidx.annotation.DrawableRes

data class Article(
    val id: Int,
    val title: String,
    val readingTime: String,
    val content: String,
    @field:DrawableRes val imageRes: Int,
)
