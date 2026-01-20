package com.academy.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.academy.demo.entities.Book;

/**
 * Repository interface for Book entity.
 * Extends JpaRepository to provide standard CRUD operations.
 * Includes custom query methods to find books by ISBN, title search, and author's last name.
 */
@Repository
public interface BookRepository extends JpaRepository<Book, Long>{
    /**
     * Finds a book by its unique ISBN code.
     * 
     * @param isbn The ISBN code to search for.
     * @return An Optional containing the book if found, or empty if not found.
     */
    Optional<Book> findByIsbn(String isbn);
    
    /**
     * Finds all books whose title contains the given string (case-insensitive).
     * 
     * @param title The string to search for in book titles.
     * @return A list of books matching the search criteria.
     */
    List<Book> findByTitleContaining(String title);
    
    /**
     * Finds all books written by an author with the given last name.
     * Uses a JPQL query to join with the Author entity.
     * 
     * @param lastName The last name of the author.
     * @return A list of books written by authors with the given last name.
     */
    @Query("SELECT b FROM Book b WHERE b.author.lastName = :lastName")
    List<Book> findByAuthorLastName(@Param("lastName") String lastName);
}
