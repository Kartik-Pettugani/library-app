package com.library.service;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    @Autowired
    public BookService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    public Book saveBook(Book book) {
        // Validate author exists
        if (book.getAuthor() == null || book.getAuthor().getId() == null) {
            throw new IllegalArgumentException("A valid author must be selected.");
        }
        Author author = authorRepository.findById(book.getAuthor().getId())
                .orElseThrow(() -> new RuntimeException("Author not found."));
        book.setAuthor(author);

        // Check ISBN uniqueness
        Optional<Book> existing = bookRepository.findByIsbn(book.getIsbn());
        if (existing.isPresent() && !existing.get().getId().equals(book.getId())) {
            throw new DataIntegrityViolationException("A book with ISBN '" + book.getIsbn() + "' already exists.");
        }

        try {
            return bookRepository.save(book);
        } catch (DataIntegrityViolationException e) {
            throw new DataIntegrityViolationException("ISBN must be unique. This ISBN already exists in the database.");
        }
    }

    public Book updateBook(Long id, Book updatedBook) {
        Book existing = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));

        // Check ISBN uniqueness (excluding itself)
        Optional<Book> byIsbn = bookRepository.findByIsbn(updatedBook.getIsbn());
        if (byIsbn.isPresent() && !byIsbn.get().getId().equals(id)) {
            throw new DataIntegrityViolationException("A book with this ISBN already exists.");
        }

        Author author = authorRepository.findById(updatedBook.getAuthor().getId())
                .orElseThrow(() -> new RuntimeException("Author not found."));

        existing.setTitle(updatedBook.getTitle());
        existing.setIsbn(updatedBook.getIsbn());
        existing.setPublishedYear(updatedBook.getPublishedYear());
        existing.setGenre(updatedBook.getGenre());
        existing.setAvailableCopies(updatedBook.getAvailableCopies());
        existing.setAuthor(author);

        return bookRepository.save(existing);
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    public List<BookAuthorDTO> getAllBooksWithAuthorDetails() {
        return bookRepository.findAllBooksWithAuthorDetails();
    }

    public List<Book> searchByTitle(String keyword) {
        return bookRepository.searchByTitle(keyword);
    }

    public List<Book> getBooksByAuthor(Long authorId) {
        return bookRepository.findByAuthorId(authorId);
    }

    public List<Book> getAvailableBooks() {
        return bookRepository.findAvailableBooks();
    }
}
