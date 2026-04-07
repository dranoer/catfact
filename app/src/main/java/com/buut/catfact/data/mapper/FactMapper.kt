package com.buut.catfact.data.mapper

import com.buut.catfact.data.remote.model.FactDto
import com.buut.catfact.domain.model.Fact

internal fun FactDto.toDomain(): Fact = Fact(fact = fact, length = length)