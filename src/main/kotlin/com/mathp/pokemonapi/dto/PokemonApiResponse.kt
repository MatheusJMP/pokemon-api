package com.mathp.pokemonapi.dto

data class PokemonListResponse(
    val results: List<PokemonEntry>
)

data class PokemonEntry(
    val name: String,
    val url: String
)

data class PokemonDetailResponse(
    val name: String,
    val sprites: Sprites,
    val types: List<TypeWrapper>
)

data class Sprites(
    val front_default: String?
)

data class TypeWrapper(
    val type: TypeInfo
)

data class TypeInfo(
    val name: String
)
