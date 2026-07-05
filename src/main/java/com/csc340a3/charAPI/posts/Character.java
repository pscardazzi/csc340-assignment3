package com.csc340a3.charAPI.posts;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Character {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long characterId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private String debutGame;

    @Column(nullable = false)
    private String startClass;

    public Character(String name, String description, String debutGame, String startClass) {
        this.name = name;
        this.description = description;
        this.debutGame = debutGame;
        this.startClass = startClass;
    }
}
