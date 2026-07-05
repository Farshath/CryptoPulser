package com.farshath.cryptopulse.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.farshath.cryptopulse.domain.model.CoinDetail
import com.farshath.cryptopulse.domain.repository.CoinRepository
import com.farshath.cryptopulse.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CoinDetailViewModel @Inject constructor(
    private val repository: CoinRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _coinDetailState = MutableStateFlow<Resource<CoinDetail>>(Resource.Loading())
    val coinDetailState: StateFlow<Resource<CoinDetail>> = _coinDetailState

    private val _chartDataState = MutableStateFlow<Resource<List<Pair<Long, Double>>>>(Resource.Loading())
    val chartDataState: StateFlow<Resource<List<Pair<Long, Double>>>> = _chartDataState

    private val coinId: String = savedStateHandle.get<String>("coinId") ?: ""

    init {
        if (coinId.isNotBlank()) {
            getCoinDetail()
            getChartData()
        }
    }

    fun getCoinDetail() {
        viewModelScope.launch {
            repository.getCoinDetail(coinId).collect {
                _coinDetailState.value = it
            }
        }
    }

    fun getChartData(days: String = "1") {
        viewModelScope.launch {
            repository.getChartData(coinId, "usd", days).collect {
                _chartDataState.value = it
            }
        }
    }
}
