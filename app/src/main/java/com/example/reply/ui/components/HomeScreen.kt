package com.example.reply.ui.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.reply.R
import com.example.reply.ui.theme.ContrastAwareReplyTheme
import java.time.LocalDate

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomeScreenImpl() {
    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        DateHeader()
        ActivitySummary()
        TileMenu()
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DateHeader() {
    val currentDate = LocalDate.now()
    val dateString = "${currentDate.year}年${currentDate.monthValue}月${currentDate.dayOfMonth}日"

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 28.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = dateString,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
fun ActivitySummary() {
    Column(modifier = Modifier.padding(horizontal = 24.dp)) {
        Text(
            text = "入居者A さんのご様子",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp),
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
        ) {
            SummaryCard(
                icon = painterResource(R.drawable.ic_check),
                label = "歩数",
                value = "214",
                unit = "歩",
                color = MaterialTheme.colorScheme.primary,
            )
            SummaryCard(
                icon = painterResource(R.drawable.ic_check),
                label = "活動時間",
                value = "120",
                unit = "分",
                color = Color(0xFF0288D1),
            )
            SummaryCard(
                icon = painterResource(R.drawable.ic_check),
                label = "外出回数",
                value = "1",
                unit = "回",
                color = Color(0xFFFFA000),
            )
        }
    }
}

@Composable
fun RowScope.SummaryCard(icon: Painter, label: String, value: String, unit: String, color: Color) {
    Card(
        modifier = Modifier
            .weight(1f)
            .padding(horizontal = 4.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Icon(painter = icon, contentDescription = label, tint = color, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = label, style = MaterialTheme.typography.bodySmall)
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold,
                color = color,
            )
            Text(text = unit, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
fun TileMenu() {
    val menuList = listOf(
        MenuData(R.drawable.job_telephone_operator_woman_majime, "見守りサービス"),
        MenuData(R.drawable.job_hokenshi_woman, "ケアマネージャー"),
        MenuData(R.drawable.keijiban_harigami, "掲示板"),
        MenuData(R.drawable.building_mansion2, "各種手続き"),
        MenuData(R.drawable.book_tate, "記録"),
    )

    Column(modifier = Modifier.padding(top = 24.dp)) {
        Text(
            text = "メニュー",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp),
        )
        // LazyRowからLazyVerticalGridに変更
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .heightIn(max = 500.dp) // 無限に伸びないように最大高さを設定
                .wrapContentHeight(),
        ) {
            items(menuList) { item ->
                MenuCard(
                    imageRes = item.imageRes,
                    title = item.title,
                )
            }
        }
    }
}

data class MenuData(
    val imageRes: Int,
    val title: String,
)

@Composable
fun MenuCard(imageRes: Int, title: String) {
    Card(
        modifier = Modifier,
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
    ) {
        Column(
            horizontalAlignment =  Alignment.CenterHorizontally
        ){
            Spacer(modifier = Modifier.height(8.dp))
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = title,
                modifier = Modifier
                    .fillMaxWidth()
                    .size(80.dp),
                contentScale = ContentScale.Inside,
            )
            Text(text = title, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Preview(showBackground = true)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun FitnessHomeScreenPreview() {
    ContrastAwareReplyTheme {
        HomeScreenImpl()
    }
}

