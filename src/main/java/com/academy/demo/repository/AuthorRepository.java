package com.academy.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.academy.demo.entities.Author;

/**
 * Repository interface for Author entity.
 * Extends JpaRepository to provide standard CRUD operations.
 * Includes custom query method to find authors by their full name.
 */
@Repository
public interface AuthorRepository extends JpaRepository<Author, Long>{
    /**
     * Finds an author by their first and last name.
     * 
     * @param firstName The first name of the author.
     * @param lastName The last name of the author.
     * @return An Optional containing the author if found, or empty if not found.
     */
    Optional<Author> findByFirstNameAndLastName(String firstName, String lastName);
}
