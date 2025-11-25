package com.mathp.pokemonapi.service

import com.mathp.pokemonapi.client.PokemonClient
import com.mathp.pokemonapi.dto.PokemonDto
import org.springframework.stereotype.Service

@Service
class PokemonService(
    private val pokemonClient: PokemonClient
) {
    private val pokemonCache = mutableListOf<PokemonDto>()

    fun loadInitialData() {
        if (pokemonCache.isEmpty()) {
            pokemonCache.addAll(pokemonClient.fetchAllPokemons())
        }
    }

    fun getAllPokemons(): List<PokemonDto> = pokemonCache
}
