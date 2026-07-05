package com.farshath.cryptopulse.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.farshath.cryptopulse.ui.components.CoinItem
import com.farshath.cryptopulse.ui.viewmodel.MarketViewModel
import com.farshath.cryptopulse.utils.Resource

@Composable
fun MarketsScreen(
    viewModel: MarketViewModel,
    onNavigateToDetails: (String) -> Unit
) {
    val coinsState by viewModel.coinsState.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        when (coinsState) {
            is Resource.Loading -> {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }
            is Resource.Success -> {
                val coins = (coinsState as Resource.Success).data ?: emptyList()
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp)
                ) {
                    items(coins) { coin ->
                        CoinItem(coin = coin, onClick = { onNavigateToDetails(coin.id) })
                    }
                }
            }
            is Resource.Error -> {
                Text(
                    text = (coinsState as Resource.Error).message ?: "Error",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }
}
