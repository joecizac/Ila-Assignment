package com.ila.assignment.domain.repository

import com.ila.assignment.domain.model.Category
import com.ila.assignment.domain.model.CategoryItem
import com.ila.assignment.domain.model.CategoryType

interface AppRepository {
    suspend fun getCategories(): List<Category>
    suspend fun getCategoryItems(categoryType: CategoryType): List<CategoryItem>
}