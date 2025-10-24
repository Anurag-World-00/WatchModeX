@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.watchmodex.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.watchmodex.screens.supportScreens.ErrorRetryCard
import com.example.watchmodex.viewModel.MyViewModel
import org.koin.androidx.compose.koinViewModel


@Composable
fun MovieDetailScreen(
    onBackClick: () -> Unit = {},
    titleId: Int,
    viewModel: MyViewModel = koinViewModel()
) {
    val state by viewModel.getMoviesDetailState.collectAsStateWithLifecycle()

    LaunchedEffect(titleId) {
        viewModel.getMoviesDetails(titleId)
    }

    val config = LocalConfiguration.current
    val screenWidth = config.screenWidthDp.dp
    val screenHeight = config.screenHeightDp.dp
    val scrollState = rememberScrollState()

    Scaffold(
        containerColor = Color(0xFFEAF6FB),
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(
                        onClick = { onBackClick() },
                        modifier = Modifier
                            .padding(start = screenWidth * 0.03f)
                            .background(Color.White.copy(alpha = 0.8f), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.Black
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                ,
            contentAlignment = Alignment.Center
        ) {
            when {
                state.loading -> {
                    CircularProgressIndicator()
                }

                state.error.isNotEmpty() -> {
                    ErrorRetryCard(
                        message = state.error,
                        onRetry = { viewModel.getMoviesDetails(titleId) }
                    )
                }

                state.data != null -> {
                    val movie = state.data!!

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(scrollState)
                            .background(Color(0xFFEAF6FB))
                    ) {
                        // Poster Image
                        AsyncImage(
                            model = movie.poster,
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(screenHeight * 0.35f)
                                .clip(RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp))
                        )

                        Spacer(modifier = Modifier.height(screenHeight * 0.02f))

                        // Title + Year + Rating
                        Column(modifier = Modifier.padding(horizontal = screenWidth * 0.05f)) {
                            Text(
                                text = movie.title,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = (screenWidth.value * 0.065).sp,
                                color = Color(0xFF2E2E2E),
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.CalendarMonth,
                                    contentDescription = null,
                                    tint = Color(0xFFFF7043),
                                    modifier = Modifier.size(screenWidth * 0.045f)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = movie.release_date,
                                    color = Color(0xFFFF7043),
                                    fontSize = (screenWidth.value * 0.035).sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = null,
                                    tint = Color(0xFFFFC107),
                                    modifier = Modifier.size(screenWidth * 0.045f)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "User: ${movie.user_rating ?: "-"} / 10   •   Critics: ${movie.critic_score ?: "-"}%",
                                    color = Color(0xFF4E4E4E),
                                    fontSize = (screenWidth.value * 0.035).sp
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                movie.genre_names.forEach { genre ->
                                    Surface(
                                        color = Color(0xFFB3E5FC).copy(alpha = 0.4f),
                                        shape = RoundedCornerShape(20.dp)
                                    ) {
                                        Text(
                                            text = genre,
                                            modifier = Modifier.padding(
                                                horizontal = screenWidth * 0.03f,
                                                vertical = 4.dp
                                            ),
                                            color = Color(0xFF0277BD),
                                            fontSize = (screenWidth.value * 0.035).sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(screenHeight * 0.03f))

                        // Overview
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = screenWidth * 0.05f)
                                .background(
                                    color = Color(0xFFFFFBEA),
                                    shape = RoundedCornerShape(24.dp)
                                )
                                .border(
                                    width = 2.dp,
                                    color = Color(0xFFB3E5FC),
                                    shape = RoundedCornerShape(24.dp)
                                )
                                .padding(16.dp)
                        ) {
                            Column {
                                Text(
                                    text = "Overview",
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF212121),
                                    fontSize = (screenWidth.value * 0.045).sp
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = movie.plot_overview,
                                    color = Color(0xFF424242),
                                    fontSize = (screenWidth.value * 0.037).sp,
                                    lineHeight = 20.sp
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(screenHeight * 0.04f))

                        val netflixSource = movie.sources.firstOrNull { it.name.contains("Netflix", true) }
                        if (netflixSource != null) {
                            Button(
                                onClick = { /* openUrl(netflixSource.webUrl) */ },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE50914)),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = screenWidth * 0.1f)
                                    .height(screenHeight * 0.07f),
                                shape = RoundedCornerShape(18.dp)
                            ) {
                                Text(
                                    text = "Watch on ${netflixSource.name}",
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    fontSize = (screenWidth.value * 0.045).sp
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(screenHeight * 0.06f))
                    }
                }
            }
        }
    }
}


