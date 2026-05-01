package app.bcgap.store.ui.viewmodel

import androidx.lifecycle.ViewModel
import app.bcgap.store.data.model.Article
import app.bcgap.store.data.repository.ArticleRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ArticleDetailsViewModel(
    private val articleRepository: ArticleRepository
) : ViewModel() {

    private val _article = MutableStateFlow<Article?>(null)
    val article: StateFlow<Article?> = _article.asStateFlow()

    fun loadArticle(id: Int) {
        _article.value = articleRepository.getArticleById(id)
    }
}
