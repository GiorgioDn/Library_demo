package com.academy.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.academy.demo.entities.Genre;

/**
 * Repository interface for Genre entity.
 * Extends JpaRepository to provide standard CRUD operations.
 * Includes custom query method to find genres by their name.
 */
@Repository
public interface GenreRepository extends JpaRepository<Genre, Long>{
    /**
     * Finds a genre by its name.
     * 
     * @param name The name of the genre to search for.
     * @return An Optional containing the genre if found, or empty if not found.
     */
    Optional<Genre> findByName(String name);
}
