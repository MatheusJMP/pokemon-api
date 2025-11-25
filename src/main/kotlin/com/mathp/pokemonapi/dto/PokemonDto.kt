package com.mathp.pokemonapi.dto

data class PokemonDto(
    val name: String,
    val imageUrl: String,
    val types: List<String>
)
