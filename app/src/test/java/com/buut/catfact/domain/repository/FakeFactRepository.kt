package com.buut.catfact.domain.repository

import com.buut.catfact.domain.model.Fact

class FakeFactRepository : FactRepository {

    internal var shouldThrowError: Boolean = false
    private val favs = mutableListOf<Fact>()

    override suspend fun getFact(): Fact {
        if (shouldThrowError) {
            throw Exception("Network Error")
        }
        return Fact(
            fact = "A cat's hearing is much more sensitive than humans and dogs.",
            length = 60
        )
    }

    override suspend fun saveFav(fact: Fact) {
        if (!favs.any { it.fact == fact.fact }) {
            favs.add(fact)
        }
    }

    override suspend fun getFavs(): List<Fact> {
        return favs.toList()
    }
}