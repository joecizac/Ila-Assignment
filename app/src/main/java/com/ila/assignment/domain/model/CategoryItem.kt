package com.ila.assignment.domain.model

data class CategoryItem(
    val id: Int,
    val title: String,
    val subtitle: String,
    val imageResId: Int? = null
)