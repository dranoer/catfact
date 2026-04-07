package com.buut.catfact.domain.repository

import com.buut.catfact.domain.model.Fact

interface FactRepository {

    suspend fun getFact(): Fact
}