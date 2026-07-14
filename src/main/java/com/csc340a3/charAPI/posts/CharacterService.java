package com.csc340a3.charAPI.posts;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class CharacterService {
    private final CharacterRepository postRepository;

  public CharacterService(CharacterRepository postRepository) {
    this.postRepository = postRepository;
  }

  public List<Character> getAllChars() {
    return postRepository.findAll();
  }

  public Character getCharById(long id) {
    return postRepository.findById(id).orElse(null);
  }

  public Character createChar(Character chara) {
    return postRepository.save(chara);
  }

  public Character updateChar(long id, Character updatedChar) {
    Character existingChar = postRepository.findById(id).orElse(null);
    if (existingChar != null) {
      existingChar.setName(updatedChar.getName());
      existingChar.setDescription(updatedChar.getDescription());
      existingChar.setDebutGame(updatedChar.getDebutGame());
      existingChar.setStartClass(updatedChar.getStartClass());
      existingChar.setImageUrl(updatedChar.getImageUrl());
      existingChar.setBackstory(updatedChar.getBackstory());
      existingChar.setPersonality(updatedChar.getPersonality());
      return postRepository.save(existingChar);
    }
    return null;
  }

  public boolean deleteChar(long id) {
    if (postRepository.existsById(id)) {
      postRepository.deleteById(id);
      return true;
    }
    return false;
  }

  public List<Character> searchChars(String keyword) {
    return postRepository.findByNameContainingIgnoreCase(keyword);
  }

  public List<Character> getCharsByStartClass(String startClass) {
    return postRepository.findByStartClassContainingIgnoreCase(startClass);
  }
}
