package com.academy.demo.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.ToString;

/**
 * Entity representing a book author.
 * Each author has a first name, last name, birth date, and a list of associated books.
 * Mapped to the "authors" table in the database.
 */
@Entity
@Table(name = "authors")
@ToString(exclude="books")
public class Author {

    /**
     * Unique identifier of the author (primary key, automatically generated).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // o SEQUENCE se usi DB che lo preferisce
    private Long id;

    /**
     * Author's first name (required, max 100 characters).
     */
    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    /**
     * Author's last name (required, max 100 characters).
     */
    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    /**
     * Author's birth date (optional).
     */
    @Column(name = "birth_date")
    private LocalDate birthDate;

    /**
     * List of books written by this author (one-to-many relationship).
     * The relationship is managed by the "author" field in the Book class.
     */
    @OneToMany(mappedBy="author", fetch=FetchType.LAZY, cascade = CascadeType.REMOVE, orphanRemoval=true)
    private List<Book> books = new ArrayList<>();

    public Author() {}

    public Author(String firstName, String lastName, LocalDate birthDate) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
    }

    /**
     * Utility method to add a book and maintain bidirectional relationship.
     * 
     * @param book The book to add to this author's collection.
     */
    public void addBook(Book book) {
        books.add(book);
        book.setAuthor(this);
    }

    /**
     * Utility method to remove a book and maintain bidirectional relationship.
     * 
     * @param book The book to remove from this author's collection.
     */
    public void removeBook(Book book) {
        books.remove(book);
        book.setAuthor(null);
    }

    // Getters & Setters
    public Long getId() { return id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public List<Book> getBooks() { return books; }
    public void setBooks(List<Book> books) { this.books = books; }

    /**
     * Equality check based on the author's ID.
     * Two authors are equal if they have the same ID.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Author)) return false;
        Author that = (Author) o;
        return id != null && id.equals(that.id);
    }
    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}

