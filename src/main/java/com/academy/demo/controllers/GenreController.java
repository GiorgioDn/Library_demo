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

import com.academy.demo.dto.GenreDTO;
import com.academy.demo.services.GenreService;

/**
 * REST Controller for managing Genre entities.
 * Exposes RESTful endpoints for genre operations at the base path /api/genres.
 * 
 * This controller is responsible for handling HTTP requests related to book genres,
 * delegating business logic to the GenreService.
 */
@RestController
@RequestMapping("/api/genres")
public class GenreController {

    @Autowired
    private GenreService genreService;

    /**
     * Retrieves all genres from the database.
     * Returns genres as DTOs to maintain layer separation and prevent
     * serialization issues with lazy-loaded book collections.
     * 
     * @return A list of all genre DTOs.
     */
    @GetMapping
    public List<GenreDTO> getAllGenres() {
        return genreService.getAllGenres();
    }

    /**
     * Retrieves a single genre by its unique ID.
     * Returns the genre as a DTO with book IDs included if loaded.
     * 
     * @param id The unique identifier of the genre.
     * @return ResponseEntity containing the genre DTO if found (200 OK),
     *         or 404 Not Found if no genre exists with the given ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<GenreDTO> getGenreById(@PathVariable Long id) {
        return genreService.getGenreById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Creates a new genre from the provided DTO.
     * The service layer converts the DTO to an entity, persists it,
     * and returns the saved DTO with the database-generated ID.
     * 
     * @param genreDTO The genre data to create.
     * @return ResponseEntity containing the created genre DTO with 201 Created status.
     */
    @PostMapping
    public ResponseEntity<GenreDTO> createGenre(@RequestBody GenreDTO genreDTO) {
        GenreDTO createdGenre = genreService.createGenre(genreDTO);
        return new ResponseEntity<>(createdGenre, HttpStatus.CREATED);
    }

    /**
     * Updates an existing genre's information.
     * Updates the genre identified by the given ID with the new details from the DTO.
     * 
     * @param id The ID of the genre to update.
     * @param genreDetails The updated genre information.
     * @return ResponseEntity containing the updated genre DTO if found (200 OK),
     *         or 404 Not Found if no genre exists with the given ID.
     */
    @PutMapping("/{id}")
    public ResponseEntity<GenreDTO> updateGenre(@PathVariable Long id, @RequestBody GenreDTO genreDetails) {
        return genreService.updateGenre(id, genreDetails)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Deletes a genre by its ID.
     * 
     * Endpoint: DELETE /api/genres/{id}
     * 
     * @param id The ID of the genre to delete.
     * @return ResponseEntity with 204 No Content if the genre was successfully deleted,
     *         or 404 Not Found if the genre does not exist.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGenre(@PathVariable Long id) {
        if (genreService.deleteGenre(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
