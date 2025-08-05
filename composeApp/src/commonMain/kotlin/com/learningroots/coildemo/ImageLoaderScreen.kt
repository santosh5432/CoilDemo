package com.learningroots.coildemo

/**
 * Author: Santosh Yadav
 * Created on: 31/07/25 6:02 pm
 */
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage


@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ImageLoaderScreen() {
    var load by remember { mutableStateOf(false) }

    val urls = listOf(
        "https://picsum.photos/id/237/150/150",
        "https://picsum.photos/id/238/150/150",
        "https://picsum.photos/id/240/150/150",
        "https://picsum.photos/id/239/150/150",
        "https://picsum.photos/id/242/150/150",
        "https://picsum.photos/id/241/150/150"
    )


    val baseColor = Color(0xFFE0F2F1)

    val gradientBackground = Brush.verticalGradient(
        colors = listOf(
            baseColor.copy(alpha = 0.1f),
            baseColor.copy(alpha = 0.8f),
            baseColor.copy(alpha = 1f)
        ),
        startY = 0f,
        endY = Float.POSITIVE_INFINITY
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = gradientBackground)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(46.dp)
    ) {
        Text(
            text = "Image Gallery",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.padding(top = 50.dp)

        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(urls) { url ->
                if (load) {
                    ImageBox(url)
                } else {
                    PlaceholderBox()
                }
            }
        }

        Button(
            onClick = { load = true },
            shape = RoundedCornerShape(12.dp),
            colors = ButtonColors(
                containerColor = Color.Black,
                contentColor = Color.White,
                disabledContainerColor = Color.Black,
                disabledContentColor = Color.White,
            ),
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.CenterHorizontally)
                .padding(horizontal = 30.dp)
                .padding(bottom = 60.dp)
        ) {
            Text(
                text = "Load Images",
                fontSize = 16.sp,

            )
        }
    }
}

@Composable
fun ImageBox(imageUrl: String) {
    Box(
        modifier = Modifier
            .size(150.dp)
            .clip(CircleShape),
        contentAlignment = Alignment.Center
    ) {
        AsyncImage(
            model = imageUrl,
            contentDescription = "Image",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(150.dp)
                .clip(CircleShape)
        )
    }
}

@Composable
fun PlaceholderBox() {
    Box(modifier = Modifier.padding(horizontal = 16.dp)) {
        Box(
            modifier = Modifier
                .size(150.dp)
                .clip(CircleShape)
                .border(2.dp, Color.White, shape = CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text("No Image", color = Color.Black)
        }
    }
}

