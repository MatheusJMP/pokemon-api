package com.mathp.pokemonapi.client

import com.mathp.pokemonapi.dto.*
import org.springframework.stereotype.Component
import org.springframework.web.client.RestTemplate

@Component
class PokemonClient {

    private val baseUrl = "https://pokeapi.co/api/v2/pokemon?limit=100"
    private val restTemplate = RestTemplate()

    fun fetchAllPokemons(): List<PokemonDto> {
        val response = restTemplate.getForObject(baseUrl, PokemonListResponse::class.java)
        val entries = response?.results ?: return emptyList()

        return entries.mapNotNull { entry ->
            fetchDetails(entry.url)
        }
    }

    private fun fetchDetails(url: String): PokemonDto? {
        val detail = restTemplate.getForObject(url, PokemonDetailResponse::class.java) ?: return null

        return PokemonDto(
            name = detail.name,
            imageUrl = detail.sprites.front_default ?: "",
            types = detail.types.map { it.type.name }
        )
    }
}
