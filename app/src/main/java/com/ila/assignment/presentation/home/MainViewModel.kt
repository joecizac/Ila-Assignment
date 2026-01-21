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
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val getCategoriesUseCase: GetCategoriesUseCase,
    private val getListForCategoryItemUseCase: GetListForCategoryItemUseCase,
    private val getStatisticsUseCase: GetStatisticsUseCase
) : ViewModel() {

    private val _carouselItems = MutableStateFlow<List<Category>>(emptyList())
    val carouselItems: StateFlow<List<Category>> = _carouselItems.asStateFlow()

    private val _filteredList = MutableStateFlow<List<CategoryItem>>(emptyList())
    val filteredList: StateFlow<List<CategoryItem>> = _filteredList.asStateFlow()

    private val _statistics = MutableStateFlow<Statistics?>(null)
    val statistics: StateFlow<Statistics?> = _statistics.asStateFlow()

    private var currentListFull: List<CategoryItem> = emptyList()
    private var currentSearchQuery: String = ""

    init {
        loadCarousel()
    }

    private fun loadCarousel() {
        viewModelScope.launch {
            val items = getCategoriesUseCase()
            _carouselItems.value = items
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
        currentSearchQuery = query
        filterList()
    }

    private fun filterList() {
        if (currentSearchQuery.isEmpty()) {
            _filteredList.value = currentListFull
        } else {
            _filteredList.value = currentListFull.filter {
                it.title.contains(currentSearchQuery, ignoreCase = true)
            }
        }
    }

    fun loadStatistics() {
        viewModelScope.launch {
            val currentList = _filteredList.value
            val listStats = getStatisticsUseCase(currentList)
            _statistics.value = listStats
        }
    }
}