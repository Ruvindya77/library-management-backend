
package com.example.library_management.controller;

import com.example.library_management.entity.Book;
import com.example.library_management.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;


import java.util.List;


@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // Both USER and LIBRARIAN can view all books
    @PreAuthorize("hasAnyRole('USER', 'LIBRARIAN')")
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    // Both USER and LIBRARIAN can search books
    @PreAuthorize("hasAnyRole('USER', 'LIBRARIAN')")
    @GetMapping("/search")
    public List<Book> searchBooks(@RequestParam(required = false) String author,
                                  @RequestParam(required = false) String genre,
                                  @RequestParam(required = false) String language,
                                  @RequestParam(required = false) Long categoryId) {
        return bookService.searchBooks(author, genre, language, categoryId);
    }

    // Both USER and LIBRARIAN can view a single book
    @PreAuthorize("hasAnyRole('USER', 'LIBRARIAN')")
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return bookService.getBookById(id);
    }

    // LIBRARIAN-only access for CRUD
    @PreAuthorize("hasRole('LIBRARIAN')")
    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody Book book) {
        return ResponseEntity.ok(bookService.createBook(book));
    }

    @PreAuthorize("hasRole('LIBRARIAN')")
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book bookDetails) {
        return ResponseEntity.ok(bookService.updateBook(id, bookDetails));
    }

    @PreAuthorize("hasRole('LIBRARIAN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.ok("Book deleted successfully");
    }


    @PostMapping("/upload-cover/{bookId}")
    public ResponseEntity<String> uploadCover(@PathVariable Long bookId,
                                              @RequestParam("file") MultipartFile file) {
        try {
            // Save file in project directory
            String uploadDir = System.getProperty("user.dir") + "/uploads/";
            File directory = new File(uploadDir);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            String filePath = uploadDir + file.getOriginalFilename();
            file.transferTo(new File(filePath));

            // Update book's image URL in database
            String imageUrl = "/uploads/" + file.getOriginalFilename();
            bookService.updateBookImage(bookId, imageUrl);

            return ResponseEntity.ok("Image uploaded and linked to book ID: " + bookId);
        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Failed to upload file: " + e.getMessage());
        }
    }

}






