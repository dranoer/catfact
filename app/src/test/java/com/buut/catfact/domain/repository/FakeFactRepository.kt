package com.buut.catfact.domain.repository

import com.buut.catfact.domain.model.Fact

class FakeFactRepository : FactRepository {

    var shouldThrowError: Boolean = false

    override suspend fun getFact(): Result<Fact> {
        return if (shouldThrowError) {
            Result.failure(Exception("Network Error"))
        } else {
            Result.success(
                Fact(
                    fact = "A cat's hearing is much more sensitive than humans and dogs.",
                    length = 60
                )
            )
        }
    }
}