package com.academy.demo.dto;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.academy.demo.entities.Author;

/**
 * Data Transfer Object (DTO) for the Author entity.
 * Used to transfer author data between application layers,
 * preventing direct exposure of JPA entities and managing JSON serialization.
 * This DTO includes the author's basic information and a list of associated book IDs.
 */
public class AuthorDTO {
    
    /**
     * Unique identifier of the author.
     */
    private Long id;
    
    /**
     * First name of the author.
     */
    private String firstName;
    
    /**
     * Last name of the author.
     */
    private String lastName;
    
    /**
     * Birth date of the author.
     */
    private LocalDate birthDate;
    
    /**
     * List of IDs of books written by this author.
     * Used to avoid serialization issues and lazy loading problems.
     */
    private List<Long> bookIds = new ArrayList<>();
    
    /**
     * Default constructor required for deserialization.
     */
    public AuthorDTO() {}
    
    /**
     * Constructor with main parameters.
     * 
     * @param id The author's identifier.
     * @param firstName The author's first name.
     * @param lastName The author's last name.
     * @param birthDate The author's birth date.
     */
    public AuthorDTO(Long id, String firstName, String lastName, LocalDate birthDate) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
    }
    
    /**
     * Converts an Author entity to an AuthorDTO.
     * 
     * @param author The Author entity to convert.
     * @return A new AuthorDTO object, or null if the input is null.
     */
    public static AuthorDTO fromEntity(Author author) {
        if (author == null) return null;
        
        AuthorDTO dto = new AuthorDTO(
            author.getId(),
            author.getFirstName(),
            author.getLastName(),
            author.getBirthDate()
        );
        
        // Populate book IDs if the collection is loaded
        if (author.getBooks() != null) {
            author.getBooks().forEach(book -> dto.getBookIds().add(book.getId()));
        }
        
        return dto;
    }
    
    /**
     * Converts this DTO to an Author entity.
     * Note: Associated books are not automatically converted.
     * 
     * @return A new Author entity instance.
     */
    public Author toEntity() {
        Author author = new Author();
        author.setFirstName(this.firstName);
        author.setLastName(this.lastName);
        author.setBirthDate(this.birthDate);
        return author;
    }
    
    // Getters & Setters
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public LocalDate getBirthDate() {
        return birthDate;
    }
    
    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }
    
    public List<Long> getBookIds() {
        return bookIds;
    }
    
    public void setBookIds(List<Long> bookIds) {
        this.bookIds = bookIds;
    }
}
