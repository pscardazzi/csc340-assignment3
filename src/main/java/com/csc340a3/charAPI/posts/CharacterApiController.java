package com.csc340a3.charAPI.posts;

import java.util.Collections;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chars")
public class CharacterApiController {
      private final CharacterService charService;

  public CharacterApiController(CharacterService charService) {
    this.charService = charService;
  }

  @GetMapping
  public ResponseEntity<List<Character>> getAllChars() {
    List<Character> Chars = charService.getAllChars();
    if (Chars.isEmpty()) {
      return ResponseEntity.ok(Collections.emptyList());
    }
    return ResponseEntity.ok(Chars);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Character> getCharById(@PathVariable long id) {
    Character Char = charService.getCharById(id);
    if (Char != null) {
      return ResponseEntity.ok(Char);
    } else {
      return ResponseEntity.notFound().build();
    }
  }

  @PostMapping
  public ResponseEntity<Character> createChar(@RequestBody Character Chara) {
    Character createdChar = charService.createChar(Chara);
    return ResponseEntity.ok(createdChar);
  }

  @PutMapping("/{id}")
  public ResponseEntity<Character> updateChar(@PathVariable long id, @RequestBody Character updatedChar) {
    Character Char = charService.updateChar(id, updatedChar);
    if (Char != null) {
      return ResponseEntity.ok(Char);
    } else {
      return ResponseEntity.notFound().build();
    }
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteChar(@PathVariable long id) {
    boolean deleted = charService.deleteChar(id);
    if (deleted) {
      return ResponseEntity.noContent().build();
    } else {
      return ResponseEntity.notFound().build();
    }
  }

  @GetMapping("/search")
  public ResponseEntity<List<Character>> searchChars(@RequestParam String query) {
    List<Character> Chars = charService.searchChars(query);
    if (Chars.isEmpty()) {
      return ResponseEntity.ok(Collections.emptyList());
    }
    return ResponseEntity.ok(Chars);
  }

  @GetMapping("/class")
  public ResponseEntity<List<Character>> getCharsByStartClass(@RequestParam String startClass) {
    List<Character> Chars = charService.getCharsByStartClass(startClass);
    if (Chars.isEmpty()) {
      return ResponseEntity.ok(Collections.emptyList());
    }
    return ResponseEntity.ok(Chars);
  }
}
