package com.csc340a3.charAPI.posts;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findByNameContainingIgnoreCase(String nameKeyword);

    List<Post> findByStartClassContainingIgnoreCase(String startClass);

}
