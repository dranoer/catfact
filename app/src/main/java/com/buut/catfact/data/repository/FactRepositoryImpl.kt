package com.buut.catfact.data.repository

import com.buut.catfact.data.mapper.toDomain
import com.buut.catfact.data.remote.ApiService
import com.buut.catfact.domain.model.Fact
import com.buut.catfact.domain.repository.FactRepository

class FactRepositoryImpl(private val api: ApiService) : FactRepository {

    override suspend fun getFact(): Fact {
        val factDto = api.getFact(limit = 1, maxLength = 140)
        return factDto.toDomain()
    }
}