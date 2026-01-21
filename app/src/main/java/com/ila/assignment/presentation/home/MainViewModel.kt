package com.ila.assignment.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ila.assignment.domain.model.Category
import com.ila.assignment.domain.model.CategoryItem
import com.ila.assignment.domain.model.Statistics
import com.ila.assignment.domain.usecase.GetCategoriesUseCase
import com.ila.assignment.domain.usecase.GetListForCategoryItemUseCase
import com.ila.assignment.domain.usecase.GetStatisticsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val getCategoriesUseCase: GetCategoriesUseCase,
    private val getListForCategoryItemUseCase: GetListForCategoryItemUseCase,
    private val getStatisticsUseCase: GetStatisticsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeState())
    val uiState: StateFlow<HomeState> = _uiState.asStateFlow()

    private var currentListFull: List<CategoryItem> = emptyList()

    init {
        loadCarousel()
    }

    private fun loadCarousel() {
        viewModelScope.launch {
            val items = getCategoriesUseCase()
            _uiState.update { it.copy(carouselItems = items) }
            if (items.isNotEmpty()) {
                onCarouselItemChanged(items[0])
            }
        }
    }

    fun onCarouselItemChanged(category: Category) {
        viewModelScope.launch {
            currentListFull = getListForCategoryItemUseCase(category.type)
            filterList()
        }
    }

    fun onSearchQueryChanged(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
        filterList()
    }

    private fun filterList() {
        val query = _uiState.value.searchQuery
        val filtered = if (query.isEmpty()) {
            currentListFull
        } else {
            currentListFull.filter {
                it.title.contains(query, ignoreCase = true)
            }
        }
        _uiState.update { it.copy(filteredList = filtered) }
    }

    fun loadStatistics() {
        viewModelScope.launch {
            val currentList = _uiState.value.filteredList
            val listStats = getStatisticsUseCase(currentList)
            _uiState.update {
                it.copy(
                    statistics = listStats,
                    showBottomSheet = true
                )
            }
        }
    }

    fun dismissBottomSheet() {
        _uiState.update { it.copy(showBottomSheet = false) }
    }
}