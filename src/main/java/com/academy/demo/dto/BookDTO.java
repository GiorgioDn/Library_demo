package com.academy.demo.dto;

import com.academy.demo.entities.Author;
import com.academy.demo.entities.Book;
import com.academy.demo.entities.Genre;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * Data Transfer Object (DTO) for the Book entity.
 * Used to transfer book data between application layers,
 * preventing direct exposure of JPA entities and managing relationships.
 * This DTO includes book information along with author and genre IDs and names.
 */
public class BookDTO {
    
    /**
     * Unique identifier of the book.
     */
    private Long id;
    
    /**
     * Title of the book.
     */
    private String title;
    
    /**
     * ISBN code of the book.
     */
    private String isbn;
    
    /**
     * Publication year of the book.
     */
    private Integer publicationYear;
    
    /**
     * ID of the book's author.
     * Used instead of the full Author object to avoid circular dependencies.
     */
    private Long authorId;
    
    /**
     * Full name of the author (optional, for display purposes).
     */
    private String authorName;
    
    /**
     * ID of the book's genre.
     * Used instead of the full Genre object to avoid circular dependencies.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long genreId;
    
    /**
     * Name of the genre (optional, for display purposes).
     */
    private String genreName;
    
    /**
     * Default constructor required for deserialization.
     */
    public BookDTO() {}
    
    /**
     * Constructor with main parameters.
     * 
     * @param id The book's identifier.
     * @param title The book's title.
     * @param isbn The ISBN code.
     * @param publicationYear The publication year.
     * @param authorId The author's ID.
     * @param genreId The genre's ID.
     */
    public BookDTO(Long id, String title, String isbn, Integer publicationYear, 
                   Long authorId, Long genreId) {
        this.id = id;
        this.title = title;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.authorId = authorId;
        this.genreId = genreId;
    }
    
    /**
     * Converts a Book entity to a BookDTO.
     * Also includes author and genre names for display purposes.
     * 
     * @param book The Book entity to convert.
     * @return A new BookDTO object, or null if the input is null.
     */
    public static BookDTO fromEntity(Book book) {
        if (book == null) return null;
        
        BookDTO dto = new BookDTO(
            book.getId(),
            book.getTitle(),
            book.getIsbn(),
            book.getPublicationYear(),
            book.getAuthor() != null ? book.getAuthor().getId() : null,
            book.getGenre() != null ? book.getGenre().getId() : null
        );
        
        // Populate names for display purposes
        if (book.getAuthor() != null) {
            dto.setAuthorName(book.getAuthor().getFirstName() + " " + book.getAuthor().getLastName());
        }
        
        if (book.getGenre() != null) {
            dto.setGenreName(book.getGenre().getName());
        }
        
        return dto;
    }
    
    /**
     * Converts this DTO to a Book entity.
     * Note: Author and Genre objects must be set separately using the provided IDs.
     * 
     * @param author The Author entity to associate with the book.
     * @param genre The Genre entity to associate with the book.
     * @return A new Book entity instance.
     */
    public Book toEntity(Author author, Genre genre) {
        Book book = new Book();
        book.setTitle(this.title);
        book.setIsbn(this.isbn);
        book.setPublicationYear(this.publicationYear);
        book.setAuthor(author);
        book.setGenre(genre);
        return book;
    }
    
    // Getters & Setters
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    
    public Integer getPublicationYear() {
        return publicationYear;
    }
    
    public void setPublicationYear(Integer publicationYear) {
        this.publicationYear = publicationYear;
    }
    
    public Long getAuthorId() {
        return authorId;
    }
    
    public void setAuthorId(Long authorId) {
        this.authorId = authorId;
    }
    
    public String getAuthorName() {
        return authorName;
    }
    
    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }
    
    public Long getGenreId() {
        return genreId;
    }
    
    public void setGenreId(Long genreId) {
        this.genreId = genreId;
    }
    
    public String getGenreName() {
        return genreName;
    }
    
    public void setGenreName(String genreName) {
        this.genreName = genreName;
    }
}
