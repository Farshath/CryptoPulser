package com.farshath.cryptopulse.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.farshath.cryptopulse.domain.model.Coin
import java.util.Locale

@Composable
fun CoinItem(coin: Coin, onClick: (Coin) -> Unit) {
    Card(
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { onClick(coin) }
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = coin.image,
                contentDescription = coin.name,
                modifier = Modifier.size(40.dp),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = coin.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(text = coin.symbol.uppercase(), color = Color.Gray, fontSize = 12.sp)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "$${coin.currentPrice}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                val color = if (coin.priceChangePercentage24h >= 0) Color(0xFF00C853) else Color.Red
                Text(
                    text = "${String.format(Locale.getDefault(), "%.2f", coin.priceChangePercentage24h)}%",
                    color = color,
                    fontSize = 14.sp
                )
            }
        }
    }
}
