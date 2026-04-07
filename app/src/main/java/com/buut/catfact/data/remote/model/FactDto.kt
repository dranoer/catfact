package com.buut.catfact.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FactDto(
    @SerialName("fact")
    val fact: String,

    @SerialName("length")
    val length: Int
)