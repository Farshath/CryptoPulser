package com.farshath.cryptopulse.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.farshath.cryptopulse.domain.model.Coin
import com.farshath.cryptopulse.domain.repository.CoinRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WatchlistViewModel @Inject constructor(
    private val repository: CoinRepository
) : ViewModel() {

    val favorites: StateFlow<List<Coin>> = repository.getFavorites()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun toggleFavorite(coin: Coin) {
        viewModelScope.launch {
            repository.toggleFavorite(coin)
        }
    }
}
