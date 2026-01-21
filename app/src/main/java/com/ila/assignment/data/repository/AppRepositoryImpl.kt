package com.ila.assignment.data.repository

import com.ila.assignment.data.db.MockDB
import com.ila.assignment.domain.model.Category
import com.ila.assignment.domain.model.CategoryItem
import com.ila.assignment.domain.model.CategoryType
import com.ila.assignment.domain.repository.AppRepository
import javax.inject.Inject

class AppRepositoryImpl @Inject constructor(val mockDB: MockDB) : AppRepository {

    override suspend fun getCategories(): List<Category> {
        return mockDB.categories
    }

    override suspend fun getCategoryItems(categoryType: CategoryType): List<CategoryItem> {
        return mockDB.categoryItems[categoryType.name] ?: emptyList()
    }

}