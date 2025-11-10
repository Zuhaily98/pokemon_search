package com.example.pokemon.controller;

import com.example.pokemon.model.Pokemon;
import com.example.pokemon.service.PokemonService;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for Pokemon API endpoints.
 * Exposes endpoints for AngularJS frontend.
 */
@RestController
@RequestMapping("/api/pokemon")  // Base path for all endpoints
@CrossOrigin(origins = "*")     // Allow requests from any frontend
public class PokemonController {

    private final PokemonService pokemonService;

    // Constructor injection of PokemonService
    public PokemonController(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }

    /**
     * GET endpoint to fetch Pokemon by name
     * Example: GET /api/pokemon/pikachu
     *
     * @param name Name of the Pokemon
     * @return Pokemon object
     */
    @GetMapping("/{name}")
    public Pokemon getPokemon(@PathVariable String name) {
        return pokemonService.getPokemonByName(name);
    }
}
