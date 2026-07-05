package com.farshath.cryptopulse.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.farshath.cryptopulse.domain.model.News
import com.farshath.cryptopulse.domain.repository.NewsRepository
import com.farshath.cryptopulse.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NewsViewModel @Inject constructor(
    private val repository: NewsRepository
) : ViewModel() {

    private val _newsState = MutableStateFlow<Resource<List<News>>>(Resource.Loading())
    val newsState: StateFlow<Resource<List<News>>> = _newsState

    init {
        getNews()
    }

    fun getNews() {
        viewModelScope.launch {
            repository.getNews().collect {
                _newsState.value = it
            }
        }
    }
}
