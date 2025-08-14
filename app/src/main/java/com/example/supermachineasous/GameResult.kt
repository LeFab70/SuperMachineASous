package com.example.supermachineasous

data class GameResult(
    val id: Int,
    val mise: Int,
    val gain: Int,
    val mode: String,
    val nouveauSolde: Int,
    val imageIds: List<Int>
)
