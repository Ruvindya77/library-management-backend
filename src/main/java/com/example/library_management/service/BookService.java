
package com.example.library_management.service;

import com.example.library_management.entity.Book;
import com.example.library_management.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Get all books
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Create a new book
    public Book createBook(Book book) {
        return bookRepository.save(book);
    }

    // Update book details
    public Book updateBook(Long id, Book bookDetails) {
        Book book = bookRepository.findById(id).orElseThrow();
        book.setTitle(bookDetails.getTitle());
        book.setAuthor(bookDetails.getAuthor());
        book.setGenre(bookDetails.getGenre());
        book.setLanguage(bookDetails.getLanguage());
        book.setIsbn(bookDetails.getIsbn());
        book.setStatus(bookDetails.getStatus());
        book.setImageUrl(bookDetails.getImageUrl());
        book.setCategory(bookDetails.getCategory());
        return bookRepository.save(book);
    }

    // Delete a book
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    // Get book by ID
    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElseThrow();
    }



    public void updateBookImage(Long bookId, String imageUrl) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));
        book.setImageUrl(imageUrl);
        bookRepository.save(book);
    }




    // Search books by optional filters
    public List<Book> searchBooks(String author, String genre, String language, Long categoryId) {
        List<Book> books = bookRepository.findAll();

        if (author != null && !author.isEmpty()) {
            books = books.stream()
                    .filter(b -> b.getAuthor() != null && b.getAuthor().equalsIgnoreCase(author))
                    .toList();
        }
        if (genre != null && !genre.isEmpty()) {
            books = books.stream()
                    .filter(b -> b.getGenre() != null && b.getGenre().equalsIgnoreCase(genre))
                    .toList();
        }
        if (language != null && !language.isEmpty()) {
            books = books.stream()
                    .filter(b -> b.getLanguage() != null && b.getLanguage().equalsIgnoreCase(language))
                    .toList();
        }
        if (categoryId != null) {
            books = books.stream()
                    .filter(b -> b.getCategory() != null && b.getCategory().getId().equals(categoryId))
                    .toList();
        }

        return books;
    }
}
