package com.academy.demo.entities;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

/**
 * Entity representing a book.
 * Each book has a title, ISBN, publication year, an associated author, and a genre.
 * Mapped to the "books" table in the database.
 */
@Entity
@Table(
    name = "books",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_book_isbn", columnNames = {"isbn"})
    },
    indexes = {
        @Index(name = "idx_book_title", columnList = "title"),
        @Index(name = "idx_book_publication_year", columnList = "publication_year")
    }
)
public class Book {

    /**
     * Unique identifier of the book (primary key, automatically generated).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Title of the book (required, max 200 characters).
     */
    @Column(name = "title", nullable = false, length = 200)
    private String title;

    /**
     * Unique ISBN code (required, max 20 characters).
     */
    @Column(name = "isbn", nullable = false, unique = true, length = 20)
    private String isbn;

    /**
     * Publication year of the book (optional).
     */
    @Column(name = "publication_year")
    private Integer publicationYear;

    /**
     * Author of the book (many-to-one relationship, required).
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "author_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_book_author"))
    private Author author;

    /**
     * Genre of the book (many-to-one relationship, required).
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "genre_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_book_genre"))
    private Genre genre;

    public Book() {}

    public Book(String title, String isbn, Integer publicationYear, Author author, Genre genre) {
        this.title = title;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.author = author;
        this.genre = genre;
    }
    
    // Getters & Setters
    public Long getId() { return id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public Integer getPublicationYear() { return publicationYear; }
    public void setPublicationYear(Integer publicationYear) { this.publicationYear = publicationYear; }

    public Author getAuthor() { return author; }
    public void setAuthor(Author author) { this.author = author; }

    public Genre getGenre() { return genre; }
    public void setGenre(Genre genre) { this.genre = genre; }

    /**
     * Equality check based on the book's ID.
     * Two books are equal if they have the same ID.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book that = (Book) o;
        return id != null && id.equals(that.id);
    }
    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
