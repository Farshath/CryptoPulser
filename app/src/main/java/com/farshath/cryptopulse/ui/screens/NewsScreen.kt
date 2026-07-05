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
import androidx.compose.ui.unit.sp
import com.farshath.cryptopulse.ui.components.NewsItem
import com.farshath.cryptopulse.ui.viewmodel.NewsViewModel
import com.farshath.cryptopulse.utils.Resource

@Composable
fun NewsScreen(
    viewModel: NewsViewModel,
    onNewsClick: (String) -> Unit
) {
    val newsState by viewModel.newsState.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "Latest News", fontSize = 24.sp, modifier = Modifier.padding(bottom = 16.dp))

        Box(modifier = Modifier.fillMaxSize()) {
            when (newsState) {
                is Resource.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                is Resource.Success -> {
                    val newsList = (newsState as Resource.Success).data ?: emptyList()
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items(newsList) { news ->
                            NewsItem(news = news, onClick = onNewsClick)
                        }
                    }
                }
                is Resource.Error -> {
                    Text(
                        text = (newsState as Resource.Error).message ?: "Error",
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }
        }
    }
}
