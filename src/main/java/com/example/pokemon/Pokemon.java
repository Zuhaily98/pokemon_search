package com.example.pokemon.model;

import java.util.List;

/**
 * Pokemon model class represents the Pokemon entity
 * that will be sent from the backend to the frontend.
 */
public class Pokemon {
    private String name;
    private PokemonSprites sprites;
    private int height;
    private int weight;
    private List<PokemonType> types;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public PokemonSprites getSprites() {
        return sprites;
    }

    public void setSprites(PokemonSprites sprites) {
        this.sprites = sprites;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public List<PokemonType> getTypes() {
        return types;
    }

    public void setTypes(List<PokemonType> types) {
        this.types = types;
    }
}
