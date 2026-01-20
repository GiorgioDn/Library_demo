package com.academy.demo.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.academy.demo.dto.GenreDTO;
import com.academy.demo.entities.Genre;
import com.academy.demo.repository.GenreRepository;

/**
 * Service layer for managing book genres.
 * Handles the business logic for CRUD operations on Genre entities.
 */
@Service
public class GenreService {

    @Autowired
    private GenreRepository genreRepository;

    /**
     * Retrieves all genres from the database as DTOs.
     * The transaction is marked as read-only for performance optimization.
     *
     * @return a list of all genres as DTOs.
     */
    @Transactional(readOnly = true)
    public List<GenreDTO> getAllGenres() {
        return genreRepository.findAll().stream()
                .map(GenreDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Retrieves a single genre by its ID as a DTO.
     *
     * @param id The ID of the genre to retrieve.
     * @return an Optional containing the genre DTO if found, or an empty Optional otherwise.
     */
    @Transactional(readOnly = true)
    public Optional<GenreDTO> getGenreById(Long id) {
        return genreRepository.findById(id)
                .map(GenreDTO::fromEntity);
    }

    /**
     * Creates and saves a new genre from a DTO.
     *
     * @param genreDTO The genre DTO containing the data to save.
     * @return the saved genre as a DTO, including its new ID.
     */
    @Transactional
    public GenreDTO createGenre(GenreDTO genreDTO) {
        Genre genre = genreDTO.toEntity();
        Genre savedGenre = genreRepository.save(genre);
        return GenreDTO.fromEntity(savedGenre);
    }

    /**
     * Updates an existing genre using a DTO.
     * It finds the genre by ID and updates its name and description.
     *
     * @param id The ID of the genre to update.
     * @param genreDTO A GenreDTO object containing the new details.
     * @return an Optional containing the updated genre as a DTO, or an empty Optional if the genre was not found.
     */
    @Transactional
    public Optional<GenreDTO> updateGenre(Long id, GenreDTO genreDTO) {
        return genreRepository.findById(id)
                .map(genre -> {
                    genre.setName(genreDTO.getName());
                    genre.setDescription(genreDTO.getDescription());
                    Genre savedGenre = genreRepository.save(genre);
                    return GenreDTO.fromEntity(savedGenre);
                });
    }

    /**
     * Deletes a genre by its ID.
     *
     * @param id The ID of the genre to delete.
     * @return true if the genre was found and deleted, false otherwise.
     */
    @Transactional
    public boolean deleteGenre(Long id) {
        return genreRepository.findById(id)
                .map(genre -> {
                    genreRepository.delete(genre);
                    return true;
                }).orElse(false);
    }
}
