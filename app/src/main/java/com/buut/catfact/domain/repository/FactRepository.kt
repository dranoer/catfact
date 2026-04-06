package com.buut.catfact.domain.repository

import com.buut.catfact.domain.model.Fact

interface FactRepository {

    suspend fun getFact(): Result<Fact> {
        return Result.success(
            Fact(
                fact = "A cat's hearing is much more sensitive than humans and dogs.",
                length = 60
            )
        )
    }
}