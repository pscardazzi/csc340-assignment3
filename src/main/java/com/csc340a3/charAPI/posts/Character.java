package com.csc340a3.charAPI.posts;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "posts")
@Data
@NoArgsConstructor
@AllArgsConstructor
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

  @Column(nullable = false)
  private String imageUrl;

  @Column(nullable = false, columnDefinition = "TEXT")
  private String backstory;

  @Column(nullable = false, columnDefinition = "TEXT")
  private String personality;

  public Character(String name, String description, String debutGame, String startClass, String imageUrl, String backstory, String personality) {
    this.name = name;
    this.description = description;
    this.debutGame = debutGame;
    this.startClass = startClass;
    this.imageUrl = imageUrl;
    this.backstory = backstory;
    this.personality = personality;
  }
    
}
