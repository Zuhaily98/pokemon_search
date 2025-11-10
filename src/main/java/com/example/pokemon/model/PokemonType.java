package com.example.pokemon.model;

/**
 * Represents a Pokemon's type in the expected format
 */
public class PokemonType {
    private TypeInfo type;

    public TypeInfo getType() {
        return type;
    }

    public void setType(TypeInfo type) {
        this.type = type;
    }

    public static class TypeInfo {
        private String name;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
}