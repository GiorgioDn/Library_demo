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

import com.academy.demo.dto.BookDTO;
import com.academy.demo.services.BookService;

/**
 * REST Controller for managing Book entities.
 * Provides RESTful API endpoints for book management at the path /api/books.
 * 
 * Handles HTTP requests related to books and delegates business operations
 * to the BookService layer.
 */
@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    /**
     * Retrieves all books from the database.
     * Returns books as DTOs to prevent exposure of internal entity structure
     * and avoid lazy loading issues during JSON serialization.
     * 
     * @return A list of all book DTOs.
     */
    @GetMapping
    public List<BookDTO> getAllBooks() {
        return bookService.getAllBooks();
    }

    /**
     * Retrieves a specific book by its unique ID.
     * Returns the book as a DTO with author and genre information included.
     * 
     * @param id The unique identifier of the book.
     * @return ResponseEntity containing the book DTO if found (200 OK),
     *         or 404 Not Found if no book exists with the given ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<BookDTO> getBookById(@PathVariable Long id) {
        return bookService.getBookById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Creates a new book from the provided DTO.
     * The DTO must contain authorId and genreId which will be resolved by the service layer.
     * The service validates that the author and genre exist before creating the book.
     * 
     * @param bookDTO The book data to create, including valid authorId and genreId.
     * @return ResponseEntity containing the created book DTO with 201 Created status.
     */
    @PostMapping
    public ResponseEntity<BookDTO> createBook(@RequestBody BookDTO bookDTO) {
        BookDTO createdBook = bookService.createBook(bookDTO);
        return new ResponseEntity<>(createdBook, HttpStatus.CREATED);
    }

    /**
     * Updates an existing book's information.
     * If authorId or genreId are provided in the DTO, they will also be updated.
     * The service validates that the referenced author and genre exist.
     * 
     * @param id The ID of the book to update.
     * @param bookDetails The updated book information.
     * @return ResponseEntity containing the updated book DTO if found (200 OK),
     *         or 404 Not Found if no book exists with the given ID.
     */
    @PutMapping("/{id}")
    public ResponseEntity<BookDTO> updateBook(@PathVariable Long id, @RequestBody BookDTO bookDetails) {
        return bookService.updateBook(id, bookDetails)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Deletes a book from the database.
     * 
     * Endpoint: DELETE /api/books/{id}
     * 
     * @param id The ID of the book to delete.
     * @return ResponseEntity with 204 No Content if deletion was successful,
     *         or 404 Not Found if the book does not exist.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        if (bookService.deleteBook(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
