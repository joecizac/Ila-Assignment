package com.ila.assignment.presentation.home

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ila.assignment.R
import com.ila.assignment.presentation.home.components.CategoryCarousel
import com.ila.assignment.presentation.home.components.StatisticsBottomSheet
import com.ila.assignment.presentation.home.components.StickySearchBar
import com.ila.assignment.presentation.home.components.categoryItemList
import com.ila.assignment.presentation.theme.Accent

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(
    viewModel: MainViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    viewModel.loadStatistics()
                },
                containerColor = Accent,
                contentColor = Color.White,
                modifier = Modifier.padding(16.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = stringResource(id = R.string.txt_stats)
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                item {
                    if (uiState.carouselItems.isNotEmpty()) {
                        CategoryCarousel(
                            categories = uiState.carouselItems,
                            onCategoryChanged = { viewModel.onCarouselItemChanged(it) }
                        )
                    }
                }

                stickyHeader {
                    StickySearchBar(
                        query = uiState.searchQuery,
                        onQueryChange = {
                            viewModel.onSearchQueryChanged(it)
                        }
                    )
                }

                categoryItemList(
                    items = uiState.filteredList,
                    isEmpty = uiState.filteredList.isEmpty()
                )
            }

            if (uiState.showBottomSheet) {
                StatisticsBottomSheet(
                    statistics = uiState.statistics,
                    onDismissRequest = { viewModel.dismissBottomSheet() }
                )
            }
        }
    }
}