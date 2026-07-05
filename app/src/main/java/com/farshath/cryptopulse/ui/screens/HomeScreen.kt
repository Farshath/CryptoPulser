package com.farshath.cryptopulse.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.farshath.cryptopulse.ui.components.CoinItem
import com.farshath.cryptopulse.ui.theme.BlueGradientEnd
import com.farshath.cryptopulse.ui.theme.BlueGradientStart
import com.farshath.cryptopulse.ui.viewmodel.MarketViewModel
import com.farshath.cryptopulse.utils.Resource

@Composable
fun HomeScreen(
    viewModel: MarketViewModel,
    onNavigateToDetails: (String) -> Unit
) {
    val coinsState by viewModel.coinsState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(text = "Hello,", fontSize = 18.sp, color = Color.Gray)
        Text(text = "CryptoPulse", fontSize = 28.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(24.dp))

        // Hero Card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .background(
                    brush = Brush.horizontalGradient(listOf(BlueGradientStart, BlueGradientEnd)),
                    shape = RoundedCornerShape(24.dp)
                )
                .padding(24.dp)
        ) {
            Column {
                Text(text = "Market is Up", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(text = "+5.42% in last 24h", color = Color.White.copy(alpha = 0.8f), fontSize = 16.sp)
                Spacer(modifier = Modifier.weight(1f))
                Button(
                    onClick = { /* TODO */ },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Color.Black),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(text = "Check Details")
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(text = "Trending Coins", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        when (coinsState) {
            is Resource.Loading -> CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
            is Resource.Success -> {
                val coins = (coinsState as Resource.Success).data?.take(5) ?: emptyList()
                Column {
                    coins.forEach { coin ->
                        CoinItem(coin = coin, onClick = { onNavigateToDetails(it.id) })
                    }
                }
            }
            is Resource.Error -> Text(text = "Failed to load trending coins")
        }
    }
}
