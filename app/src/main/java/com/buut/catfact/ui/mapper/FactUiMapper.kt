package com.buut.catfact.ui.mapper

import com.buut.catfact.domain.model.Fact
import com.buut.catfact.ui.model.FactUiModel

object FactUiMapper {

    fun Fact.toUi(): FactUiModel = FactUiModel(
        fact = fact,
        length = length
    )

    fun FactUiModel.toDomain(): Fact = Fact(
        fact = fact,
        length = length
    )
}