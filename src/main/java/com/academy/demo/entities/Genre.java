package com.academy.demo.entities;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

/**
 * Entity representing a literary genre.
 * Each genre has a name, an optional description, and a list of associated books.
 * Mapped to the "genres" table in the database.
 */
@Entity
@Table(
    name = "genres",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_genre_name", columnNames = {"name"})
    }
)
public class Genre {

    /**
     * Unique identifier of the genre (primary key, automatically generated).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Name of the genre (required, max 80 characters).
     */
    @Column(name = "name", nullable = false, length = 80)
    private String name;

    /**
     * Description of the genre (optional, max 1000 characters).
     */
    @Column(name = "description", length = 1000)
    private String description;

    /**
     * List of books belonging to this genre (one-to-many relationship).
     * The relationship is managed by the "genre" field in the Book class.
     */
    @OneToMany(mappedBy = "genre", fetch = FetchType.LAZY, orphanRemoval = false)
    private List<Book> books = new ArrayList<>();

    public Genre() {}

    public Genre(String name) {
        this.name = name;
    }

    public Genre(String name, String description) {
        this.name = name;
        this.description = description;
    }

    /**
     * Utility method to add a book and maintain bidirectional relationship.
     * 
     * @param book The book to add to this genre's collection.
     */
    public void addBook(Book book) {
        books.add(book);
        book.setGenre(this);
    }

    /**
     * Utility method to remove a book and maintain bidirectional relationship.
     * 
     * @param book The book to remove from this genre's collection.
     */
    public void removeBook(Book book) {
        books.remove(book);
        book.setGenre(null);
    }
    // Getters & Setters
    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<Book> getBooks() { return books; }
    public void setBooks(List<Book> books) { this.books = books; }

    /**
     * Equality check based on the genre's ID.
     * Two genres are equal if they have the same ID.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Genre)) return false;
        Genre that = (Genre) o;
        return id != null && id.equals(that.id);
    }
    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
