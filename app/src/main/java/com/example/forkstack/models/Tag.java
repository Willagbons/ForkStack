package com.example.forkstack.models;

public class Tag {
    private final String name;

    public Tag(String name) {
        this.name = normalize(name);
    }


    //normalizer
    private static String normalize(String value) {
        return value == null ? "" : value.trim();
    }

    //getters
    public String getName() {
        return name;
    }
}