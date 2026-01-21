package com.ila.assignment.domain.usecase

import com.ila.assignment.domain.model.CategoryItem
import com.ila.assignment.domain.model.Statistics

class GetStatisticsUseCase {
    operator fun invoke(currentList: List<CategoryItem>): Statistics {
        val count = currentList.size

        val charFrequency = mutableMapOf<Char, Int>()
        currentList.forEach { item ->
            val text = item.title.lowercase()
            text.forEach { char ->
                if (char.isLetter()) {
                    charFrequency[char] = charFrequency.getOrDefault(char, 0) + 1
                }
            }
        }

        val top3Characters = charFrequency.toList()
            .sortedByDescending { it.second }
            .take(3)

        return Statistics(count, top3Characters)
    }
}