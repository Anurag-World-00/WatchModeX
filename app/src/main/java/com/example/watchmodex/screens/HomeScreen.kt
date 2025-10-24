package com.example.watchmodex.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.watchmodex.models.Title
import com.example.watchmodex.nav.Routes
import com.example.watchmodex.screens.supportScreens.EmptyListPlaceholder
import com.example.watchmodex.screens.supportScreens.ErrorRetryCard
import com.example.watchmodex.screens.supportScreens.PagingLoader
import com.example.watchmodex.viewModel.MyViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(viewModel: MyViewModel = koinViewModel(), navController: NavController) {

    val movies: LazyPagingItems<Title> = viewModel.movies.collectAsLazyPagingItems()
    val tvShows: LazyPagingItems<Title> = viewModel.tvShows.collectAsLazyPagingItems()
    var isMovieSelected by remember { mutableStateOf(true) }

    val config = LocalConfiguration.current
    val screenWidth = config.screenWidthDp.dp
    val screenHeight = config.screenHeightDp.dp

    Scaffold(
        containerColor = Color(0xFFE0F7FA)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = screenWidth * 0.05f)
        ) {
            // Title
            Text(
                text = "CineGlee 🍿",
                fontSize = (screenWidth.value * 0.08).sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(vertical = screenHeight * 0.03f)
            )

            // Toggle Buttons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ToggleButtonCineGlee(
                    text = "Movies",
                    selected = isMovieSelected,
                    modifier = Modifier.weight(1f),
                    height = 48.dp // fixed dp height safe for both portrait & landscape
                ) { isMovieSelected = true }

                ToggleButtonCineGlee(
                    text = "TV Shows",
                    selected = !isMovieSelected,
                    modifier = Modifier.weight(1f),
                    height = 48.dp
                ) { isMovieSelected = false }
            }

            @Composable
            fun ToggleButtonCineGlee(
                text: String,
                selected: Boolean,
                modifier: Modifier = Modifier,
                height: Dp,
                onClick: () -> Unit
            ) {
                Box(
                    modifier = modifier
                        .height(height)
                        .background(
                            color = if (selected) Color(0xFFFFF9C4) else Color(0xFFBBDEFB),
                            shape = RoundedCornerShape(50)
                        )
                        .clickable { onClick() },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = text,
                        color = Color.Black,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                        fontSize = 16.sp
                    )
                }
            }


            // Responsive Grid
            val listToShow = if (isMovieSelected) movies else tvShows

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = screenHeight * 0.01f),
                horizontalArrangement = Arrangement.spacedBy(screenWidth * 0.03f),
                verticalArrangement = Arrangement.spacedBy(screenHeight * 0.02f)
            ) {
                // Show items
                items(listToShow.itemCount) { index ->
                    val item = listToShow[index]
                    item?.let {
                        PosterCardCineGlee(
                            title = it.title,
                            screenWidth = screenWidth,
                            screenHeight = screenHeight
                        ) {
                            navController.navigate(Routes.DetailScreenRoutes(titleId = it.id))
                        }
                    }
                }

                // Handle initial load (refresh) errors
                if (listToShow.loadState.refresh is LoadState.Loading) {
                    item { PagingLoader() }
                } else if (listToShow.loadState.refresh is LoadState.Error) {
                    val e = listToShow.loadState.refresh as LoadState.Error
                    item {
                        ErrorRetryCard(message = e.error.message ?: "Something went wrong") {
                            listToShow.retry()  // Retry API call
                        }
                    }
                }

                // Handle pagination errors
                if (listToShow.loadState.append is LoadState.Loading) {
                    item { PagingLoader() }
                } else if (listToShow.loadState.append is LoadState.Error) {
                    val e = listToShow.loadState.append as LoadState.Error
                    item {
                        ErrorRetryCard(message = e.error.message ?: "Something went wrong") {
                            listToShow.retry()  // Retry pagination
                        }
                    }
                }

                // Handle empty list
                if (listToShow.itemCount == 0 && listToShow.loadState.refresh !is LoadState.Loading) {
                    item { EmptyListPlaceholder() }
                }
            }


        }
    }
}


@Composable
fun ToggleButtonCineGlee(
    text: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    height: Dp,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .height(height)
            .background(
                color = if (selected) Color(0xFFFFF9C4) else Color(0xFFBBDEFB),
                shape = RoundedCornerShape(50)
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = Color.Black,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
            fontSize = 16.sp
        )
    }
}

@Composable
fun PosterCardCineGlee(
    title: String,
    screenWidth: Dp,
    screenHeight: Dp,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.8f)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(
                        listOf(Color(0xFFB2DFDB), Color(0xFFC8E6C9))
                    )
                ),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Poster placeholder
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.75f)
                    .background(Color(0xFF80CBC4)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "🎬 Poster",
                    color = Color.White,
                    fontSize = (screenWidth.value * 0.045).sp,
                    fontWeight = FontWeight.Medium
                )
            }

            // Title
            Text(
                text = title,
                modifier = Modifier
                    .padding(vertical = screenHeight * 0.015f)
                    .padding(horizontal = screenWidth * 0.02f),
                fontSize = (screenWidth.value * 0.045).sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
