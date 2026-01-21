package com.ila.assignment.domain.usecase

import com.ila.assignment.domain.model.Category
import com.ila.assignment.domain.repository.AppRepository

class GetCategoriesUseCase(private val repository: AppRepository) {
    suspend operator fun invoke(): List<Category> {
        return repository.getCategories()
    }
}