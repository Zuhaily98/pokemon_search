package com.example.pokemon.service;

import com.example.pokemon.model.Pokemon;
import com.example.pokemon.model.PokemonSprites;
import com.example.pokemon.model.PokemonType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.List;

/**
 * PokemonService is responsible for:
 * - Calling external PokeAPI
 * - Transforming the JSON response into Pokemon objects
 */
@Service
public class PokemonService {

    // Base URL for PokeAPI
    private final String BASE_URL = "https://pokeapi.co/api/v2/pokemon/";

    // RestTemplate is used to perform HTTP requests
    private final RestTemplate restTemplate = new RestTemplate();

    /**
     * Fetch Pokemon by name from PokeAPI
     *
     * @param name Name of the Pokemon
     * @return Pokemon object containing simplified data
     */
    public Pokemon getPokemonByName(String name) {
        try {
            // Send GET request to PokeAPI for the Pokemon
            var response = restTemplate.getForObject(BASE_URL + name.toLowerCase(), Object.class);

            // Convert response into Map for easy access
            var map = (java.util.Map<String, Object>) response;

            // Map fields to Pokemon object
            Pokemon pokemon = new Pokemon();
            pokemon.setName((String) map.get("name"));
            pokemon.setHeight((Integer) map.get("height"));
            pokemon.setWeight((Integer) map.get("weight"));

            // Map sprites: prefer animated version from sprites -> versions -> generation-v -> black-white -> animated -> front_default
            String animatedUrl = null;
            var spritesMap = (java.util.Map<String, Object>) map.get("sprites");
            if (spritesMap != null) {
                var versionsMap = (java.util.Map<String, Object>) spritesMap.get("versions");
                if (versionsMap != null) {
                    var generationV = (java.util.Map<String, Object>) versionsMap.get("generation-v");
                    if (generationV != null) {
                        var blackWhite = (java.util.Map<String, Object>) generationV.get("black-white");
                        if (blackWhite != null) {
                            var animated = (java.util.Map<String, Object>) blackWhite.get("animated");
                            if (animated != null) {
                                animatedUrl = (String) animated.get("front_default");
                            }
                        }
                    }
                }
            }

            // fallback to top-level sprites.front_default or official-artwork.front_default if animated not available
            String fallbackUrl = null;
            if (spritesMap != null) {
                fallbackUrl = (String) spritesMap.get("front_default");
                var other = (java.util.Map<String, Object>) spritesMap.get("other");
                if (other != null) {
                    var official = (java.util.Map<String, Object>) other.get("official-artwork");
                    if (official != null && official.get("front_default") != null) {
                        fallbackUrl = (String) official.get("front_default");
                    }
                }
            }

            PokemonSprites sprites = new PokemonSprites();
            if (animatedUrl != null && !animatedUrl.isEmpty()) {
                sprites.setFront_default(animatedUrl);
            } else if (fallbackUrl != null) {
                sprites.setFront_default(fallbackUrl);
            } else {
                sprites.setFront_default(null);
            }
            pokemon.setSprites(sprites);

            // Map types
            var typesList = (java.util.List<java.util.Map<String, Object>>) map.get("types");
            if (typesList != null) {
                List<PokemonType> types = new ArrayList<>();
                for (var typeMap : typesList) {
                    PokemonType pokemonType = new PokemonType();
                    PokemonType.TypeInfo typeInfo = new PokemonType.TypeInfo();
                    var type = (java.util.Map<String, Object>) typeMap.get("type");
                    typeInfo.setName((String) type.get("name"));
                    pokemonType.setType(typeInfo);
                    types.add(pokemonType);
                }
                pokemon.setTypes(types);
            }

            return pokemon;

        } catch (HttpClientErrorException e) {
            // Handle 404 or invalid Pokemon name
            throw new RuntimeException("Pokemon not found: " + name);
        }
    }
}
