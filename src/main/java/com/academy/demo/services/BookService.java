package com.academy.demo.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.academy.demo.dto.BookDTO;
import com.academy.demo.entities.Author;
import com.academy.demo.entities.Book;
import com.academy.demo.entities.Genre;
import com.academy.demo.repository.AuthorRepository;
import com.academy.demo.repository.BookRepository;
import com.academy.demo.repository.GenreRepository;

/**
 * Service class for managing books.
 * This class encapsulates the business logic for book-related operations.
 */
@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private GenreRepository genreRepository;

    /**
     * Retrieves all books from the database as DTOs.
     * This operation is read-only to optimize performance.
     *
     * @return a list of all books as DTOs.
     */
    @Transactional(readOnly = true)
    public List<BookDTO> getAllBooks() {
        return bookRepository.findAll().stream()
                .map(BookDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Finds a book by its ID and returns it as a DTO.
     *
     * @param id The ID of the book to find.
     * @return an Optional containing the book DTO if found, otherwise an empty Optional.
     */
    @Transactional(readOnly = true)
    public Optional<BookDTO> getBookById(Long id) {
        return bookRepository.findById(id)
                .map(BookDTO::fromEntity);
    }

    /**
     * Creates a new book in the database from a DTO.
     * The DTO must contain valid authorId and genreId.
     *
     * @param bookDTO The book DTO object to be created.
     * @return the created book as a DTO, with its database-generated ID.
     * @throws RuntimeException if the author or genre is not found.
     */
    @Transactional
    public BookDTO createBook(BookDTO bookDTO) {

        // 1. Retrieve author and genre from DB using the DTO's IDs
        Author author = authorRepository.findById(bookDTO.getAuthorId())
                .orElseThrow(() -> new RuntimeException("Author not found with id: " + bookDTO.getAuthorId()));

        Genre genre = genreRepository.findById(bookDTO.getGenreId())
                .orElseThrow(() -> new RuntimeException("Genre not found with id: " + bookDTO.getGenreId()));

        // 2. Use the new toEntity method with the already loaded objects
        Book book = bookDTO.toEntity(author, genre);

        // 3. Save the book
        Book savedBook = bookRepository.save(book);

        // 4. Convert back to DTO for the response
        return BookDTO.fromEntity(savedBook);
    }

    /**
     * Updates an existing book's details using a DTO.
     * It finds the book by its ID and applies the new values from bookDTO.
     *
     * @param id The ID of the book to update.
     * @param bookDTO A BookDTO object containing the updated information.
     * @return an Optional containing the updated book as a DTO, or an empty Optional if the book was not found.
     * @throws RuntimeException if the author or genre is not found.
     */
    @Transactional
    public Optional<BookDTO> updateBook(Long id, BookDTO bookDTO) {
        return bookRepository.findById(id)
                .map(book -> {
                    book.setTitle(bookDTO.getTitle());
                    book.setIsbn(bookDTO.getIsbn());
                    book.setPublicationYear(bookDTO.getPublicationYear());
                    
                    // Update the author if provided
                    if (bookDTO.getAuthorId() != null) {
                        Author author = authorRepository.findById(bookDTO.getAuthorId())
                                .orElseThrow(() -> new RuntimeException("Author not found with id: " + bookDTO.getAuthorId()));
                        book.setAuthor(author);
                    }
                    
                    // Update the genre if provided
                    if (bookDTO.getGenreId() != null) {
                        Genre genre = genreRepository.findById(bookDTO.getGenreId())
                                .orElseThrow(() -> new RuntimeException("Genre not found with id: " + bookDTO.getGenreId()));
                        book.setGenre(genre);
                    }
                    
                    Book savedBook = bookRepository.save(book);
                    return BookDTO.fromEntity(savedBook);
                });
    }

    /**
     * Deletes a book from the database by its ID.
     *
     * @param id The ID of the book to delete.
     * @return true if the book was successfully deleted, false otherwise.
     */
    @Transactional
    public boolean deleteBook(Long id) {
        return bookRepository.findById(id)
                .map(book -> {
                    bookRepository.delete(book);
                    return true;
                }).orElse(false);
    }
}
