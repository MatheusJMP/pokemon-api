package com.mathp.pokemonapi.loader

import com.mathp.pokemonapi.service.PokemonService
import jakarta.annotation.PostConstruct
import org.springframework.stereotype.Component

@Component
class PokemonLoader(
    private val pokemonService: PokemonService
) {

    @PostConstruct
    fun init() {
        println("Carregando lista inicial de Pokémons...")
        pokemonService.loadInitialData()
        println("Lista carregada com sucesso.")
    }
}
