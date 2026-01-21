package com.ila.assignment.domain.usecase

import com.ila.assignment.domain.model.CategoryItem
import com.ila.assignment.domain.model.CategoryType
import com.ila.assignment.domain.repository.AppRepository

class GetListForCategoryItemUseCase(private val repository: AppRepository) {
    suspend operator fun invoke(categoryType: CategoryType): List<CategoryItem> {
        return repository.getCategoryItems(categoryType)
    }
}