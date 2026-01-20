package com.academy.demo.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.academy.demo.dto.AuthorDTO;
import com.academy.demo.entities.Author;
import com.academy.demo.repository.AuthorRepository;

/**
 * Service class for managing authors.
 * Provides CRUD operations and other business logic for Author entities.
 */
@Service
public class AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    /**
     * Retrieves all authors from the database as DTOs.
     * The transaction is read-only, which is a performance optimization for query operations.
     *
     * @return a list of all authors as DTOs.
     */
    @Transactional(readOnly = true)
    public List<AuthorDTO> getAllAuthors() {
        return authorRepository.findAll().stream()
                .map(AuthorDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Retrieves a single author by their ID as a DTO.
     *
     * @param id The ID of the author to retrieve.
     * @return an Optional containing the found author DTO, or an empty Optional if no author is found.
     */
    @Transactional(readOnly = true)
    public Optional<AuthorDTO> getAuthorById(Long id) {
        return authorRepository.findById(id)
                .map(AuthorDTO::fromEntity);
    }

    /**
     * Creates and saves a new author from a DTO.
     *
     * @param authorDTO The author DTO containing the data to save.
     * @return the saved author as a DTO, including the generated ID.
     */
    @Transactional
    public AuthorDTO createAuthor(AuthorDTO authorDTO) {
        Author author = authorDTO.toEntity();
        Author savedAuthor = authorRepository.save(author);
        return AuthorDTO.fromEntity(savedAuthor);
    }

    /**
     * Updates an existing author using a DTO.
     * It first finds the author by ID and then updates its properties with the provided details.
     *
     * @param id The ID of the author to update.
     * @param authorDTO An AuthorDTO object containing the new details.
     * @return an Optional containing the updated author as a DTO, or an empty Optional if the author was not found.
     */
    @Transactional
    public Optional<AuthorDTO> updateAuthor(Long id, AuthorDTO authorDTO) {
        return authorRepository.findById(id)
                .map(author -> {
                    author.setFirstName(authorDTO.getFirstName());
                    author.setLastName(authorDTO.getLastName());
                    author.setBirthDate(authorDTO.getBirthDate());
                    Author savedAuthor = authorRepository.save(author);
                    return AuthorDTO.fromEntity(savedAuthor);
                });
    }

    /**
     * Deletes an author by their ID.
     *
     * @param id The ID of the author to delete.
     * @return true if the author was found and deleted, false otherwise.
     */
    @Transactional
    public boolean deleteAuthor(Long id) {
        return authorRepository.findById(id)
                .map(author -> {
                    authorRepository.delete(author);
                    return true;
                }).orElse(false);
    }
}
