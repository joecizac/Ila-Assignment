package com.ila.assignment.presentation.home

import com.ila.assignment.domain.model.Category
import com.ila.assignment.domain.model.CategoryItem
import com.ila.assignment.domain.model.Statistics

data class HomeState(
    val carouselItems: List<Category> = emptyList(),
    val filteredList: List<CategoryItem> = emptyList(),
    val statistics: Statistics? = null,
    val searchQuery: String = "",
    val showBottomSheet: Boolean = false
)
