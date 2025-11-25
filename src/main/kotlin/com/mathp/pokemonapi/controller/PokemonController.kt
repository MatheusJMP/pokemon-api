package com.mathp.pokemonapi.controller

import com.mathp.pokemonapi.dto.PokemonDto
import com.mathp.pokemonapi.service.PokemonService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/pokemon")
class PokemonController(
    private val pokemonService: PokemonService
) {

    @GetMapping
    fun getAll(): List<PokemonDto> = pokemonService.getAllPokemons()
}
