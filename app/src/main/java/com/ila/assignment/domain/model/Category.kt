package com.ila.assignment.domain.model

data class Category(
    val type: CategoryType,
    val title: String,
    val description: String,
    val imageResId: Int? = null
)