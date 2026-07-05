package com.farshath.cryptopulse.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.farshath.cryptopulse.domain.model.Coin
import com.farshath.cryptopulse.domain.repository.CoinRepository
import com.farshath.cryptopulse.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MarketViewModel @Inject constructor(
    private val repository: CoinRepository
) : ViewModel() {

    private val _coinsState = MutableStateFlow<Resource<List<Coin>>>(Resource.Loading())
    val coinsState: StateFlow<Resource<List<Coin>>> = _coinsState

    init {
        getCoins()
    }

    fun getCoins(currency: String = "usd", page: Int = 1) {
        viewModelScope.launch {
            repository.getCoins(currency, page).collect {
                _coinsState.value = it
            }
        }
    }
}
