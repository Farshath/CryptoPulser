package com.farshath.cryptopulse.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.farshath.cryptopulse.ui.components.InteractiveChart
import com.farshath.cryptopulse.ui.viewmodel.CoinDetailViewModel
import com.farshath.cryptopulse.utils.Resource
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CoinDetailScreen(
    viewModel: CoinDetailViewModel,
    onNavigateBack: () -> Unit
) {
    val coinDetailState by viewModel.coinDetailState.collectAsState()
    val chartDataState by viewModel.chartDataState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Coin Details") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (coinDetailState) {
                is Resource.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                is Resource.Success -> {
                    val coin = (coinDetailState as Resource.Success).data!!
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            AsyncImage(
                                model = coin.image,
                                contentDescription = coin.name,
                                modifier = Modifier.size(64.dp)
                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Column {
                                Text(text = coin.name, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                                Text(text = coin.symbol.uppercase(), fontSize = 18.sp, color = Color.Gray)
                            }
                        }
                        Spacer(modifier = Modifier.height(24.dp))
                        Text(text = "$${coin.currentPrice}", fontSize = 32.sp, fontWeight = FontWeight.Bold)
                        val priceColor = if (coin.priceChangePercentage24h >= 0) Color(0xFF00C853) else Color.Red
                        Text(
                            text = "${String.format(Locale.getDefault(), "%.2f", coin.priceChangePercentage24h)}%",
                            color = priceColor,
                            fontSize = 18.sp
                        )
                        Spacer(modifier = Modifier.height(24.dp))

                        // Chart section
                        Text(text = "Price Chart (24h)", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                        Spacer(modifier = Modifier.height(16.dp))
                        when (chartDataState) {
                            is Resource.Loading -> Box(modifier = Modifier.height(250.dp).fillMaxWidth()) {
                                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                            }
                            is Resource.Success -> {
                                InteractiveChart(dataPoints = (chartDataState as Resource.Success).data ?: emptyList())
                            }
                            is Resource.Error -> Text(text = "Failed to load chart")
                        }

                        Spacer(modifier = Modifier.height(24.dp))
                        Text(text = "About ${coin.name}", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        // Note: Real description has HTML tags, we should ideally parse it, but for now just show text
                        Text(text = coin.description.take(500) + "...", fontSize = 14.sp)
                    }
                }
                is Resource.Error -> {
                    Text(
                        text = (coinDetailState as Resource.Error).message ?: "Error",
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }
        }
    }
}
