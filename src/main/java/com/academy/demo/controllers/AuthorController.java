package com.academy.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.academy.demo.dto.AuthorDTO;
import com.academy.demo.services.AuthorService;

/**
 * REST Controller for managing Author entities.
 * Exposes endpoints for CRUD operations on authors at the path /api/authors.
 * 
 * This controller acts as the presentation layer, handling HTTP requests and responses,
 * and delegates business logic to the AuthorService.
 */
@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    /**
     * Retrieves all authors from the database.
     * Returns authors as DTOs to avoid exposing JPA entities directly
     * and to prevent serialization issues with lazy-loaded relationships.
     * 
     * @return A list of all author DTOs.
     */
    @GetMapping
    public List<AuthorDTO> getAllAuthors() {
        return authorService.getAllAuthors();
    }

    /**
     * Retrieves a single author by their unique ID.
     * Returns the author as a DTO to maintain separation between layers.
     * 
     * @param id The unique identifier of the author.
     * @return ResponseEntity containing the author DTO if found (200 OK),
     *         or 404 Not Found if no author exists with the given ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<AuthorDTO> getAuthorById(@PathVariable Long id) {
        return authorService.getAuthorById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Creates a new author from the provided DTO.
     * The service layer converts the DTO to an entity, persists it,
     * and returns the saved DTO with the database-generated ID.
     * 
     * @param authorDTO The author data to create.
     * @return ResponseEntity containing the created author DTO with 201 Created status.
     */
    @PostMapping
    public ResponseEntity<AuthorDTO> createAuthor(@RequestBody AuthorDTO authorDTO) {
        AuthorDTO createdAuthor = authorService.createAuthor(authorDTO);
        return new ResponseEntity<>(createdAuthor, HttpStatus.CREATED);
    }

    /**
     * Updates an existing author's information.
     * Updates the author identified by the given ID with the new details from the DTO.
     * 
     * @param id The ID of the author to update.
     * @param authorDetails The updated author information.
     * @return ResponseEntity containing the updated author DTO if found (200 OK),
     *         or 404 Not Found if no author exists with the given ID.
     */
    @PutMapping("/{id}")
    public ResponseEntity<AuthorDTO> updateAuthor(@PathVariable Long id, @RequestBody AuthorDTO authorDetails) {
        return authorService.updateAuthor(id, authorDetails)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Deletes an author by their ID.
     * 
     * Endpoint: DELETE /api/authors/{id}
     * 
     * @param id The ID of the author to delete.
     * @return ResponseEntity with 204 No Content if the author was successfully deleted,
     *         or 404 Not Found if the author does not exist.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAuthor(@PathVariable Long id) {
        if (authorService.deleteAuthor(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
