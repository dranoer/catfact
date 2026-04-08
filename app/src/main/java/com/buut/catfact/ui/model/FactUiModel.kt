package com.buut.catfact.ui.model

data class FactUiModel(
    val fact: String,
    val length: Int,
    val isFav: Boolean? = false
)