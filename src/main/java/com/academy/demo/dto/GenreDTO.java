package com.academy.demo.dto;

import java.util.ArrayList;
import java.util.List;

import com.academy.demo.entities.Genre;

/**
 * Data Transfer Object (DTO) for the Genre entity.
 * Used to transfer literary genre data between application layers.
 * This DTO includes the genre's basic information and a list of associated book IDs.
 */
public class GenreDTO {
    
    /**
     * Unique identifier of the genre.
     */
    private Long id;
    
    /**
     * Name of the literary genre.
     */
    private String name;
    
    /**
     * Optional description of the genre.
     */
    private String description;
    
    /**
     * List of IDs of books belonging to this genre.
     * Used to avoid serialization issues and lazy loading problems.
     */
    private List<Long> bookIds = new ArrayList<>();
    
    /**
     * Default constructor required for deserialization.
     */
    public GenreDTO() {}
    
    /**
     * Constructor with main parameters.
     * 
     * @param id The genre's identifier.
     * @param name The genre's name.
     * @param description The genre's description.
     */
    public GenreDTO(Long id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }
    
    /**
     * Converts a Genre entity to a GenreDTO.
     * 
     * @param genre The Genre entity to convert.
     * @return A new GenreDTO object, or null if the input is null.
     */
    public static GenreDTO fromEntity(Genre genre) {
        if (genre == null) return null;
        
        GenreDTO dto = new GenreDTO(
            genre.getId(),
            genre.getName(),
            genre.getDescription()
        );
        
        // Populate book IDs if the collection is loaded
        if (genre.getBooks() != null) {
            genre.getBooks().forEach(book -> dto.getBookIds().add(book.getId()));
        }
        
        return dto;
    }
    
    /**
     * Converts this DTO to a Genre entity.
     * Note: Associated books are not automatically converted.
     * 
     * @return A new Genre entity instance.
     */
    public Genre toEntity() {
        Genre genre = new Genre();
        genre.setName(this.name);
        genre.setDescription(this.description);
        return genre;
    }
    
    // Getters & Setters
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public List<Long> getBookIds() {
        return bookIds;
    }
    
    public void setBookIds(List<Long> bookIds) {
        this.bookIds = bookIds;
    }
}
