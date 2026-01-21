package com.ila.assignment.domain.model

data class Statistics(
    val totalItemCount: Int,
    val topCharacters: List<Pair<Char, Int>>
)