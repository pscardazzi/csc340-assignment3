package com.csc340a3.charAPI.posts;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CharacterRepository extends JpaRepository<Character, Long> {
    List<Character> findByNameContainingIgnoreCase(String nameKeyword);

    List<Character> findByStartClassContainingIgnoreCase(String startClass);

}
