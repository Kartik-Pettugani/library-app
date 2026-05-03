package com.library.repository;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    private Author testAuthor;
    private Book testBook;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        authorRepository.deleteAll();

        testAuthor = authorRepository.save(
                new Author("Test Author", "British", 1950, "A test author bio."));
        testBook = bookRepository.save(
                new Book("Test Book", "978-0000000001", 2000, "Fiction", 3, testAuthor));
    }

    @Test
    @DisplayName("Should find book by ISBN")
    void testFindByIsbn() {
        Optional<Book> found = bookRepository.findByIsbn("978-0000000001");
        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("Test Book");
    }

    @Test
    @DisplayName("Should return empty when ISBN not found")
    void testFindByIsbn_NotFound() {
        Optional<Book> found = bookRepository.findByIsbn("999-INVALID");
        assertThat(found).isEmpty();
    }

    @Test
    @DisplayName("Should find books by genre")
    void testFindByGenre() {
        List<Book> books = bookRepository.findByGenre("Fiction");
        assertThat(books).hasSize(1);
        assertThat(books.get(0).getTitle()).isEqualTo("Test Book");
    }

    @Test
    @DisplayName("Should find books by author ID")
    void testFindByAuthorId() {
        List<Book> books = bookRepository.findByAuthorId(testAuthor.getId());
        assertThat(books).hasSize(1);
    }

    @Test
    @DisplayName("Custom INNER JOIN query should return BookAuthorDTO list")
    void testFindAllBooksWithAuthorDetails() {
        List<BookAuthorDTO> results = bookRepository.findAllBooksWithAuthorDetails();
        assertThat(results).hasSize(1);
        BookAuthorDTO dto = results.get(0);
        assertThat(dto.getBookTitle()).isEqualTo("Test Book");
        assertThat(dto.getAuthorName()).isEqualTo("Test Author");
        assertThat(dto.getNationality()).isEqualTo("British");
    }

    @Test
    @DisplayName("Search by title keyword should work case-insensitively")
    void testSearchByTitle() {
        List<Book> results = bookRepository.searchByTitle("test");
        assertThat(results).hasSize(1);

        List<Book> results2 = bookRepository.searchByTitle("TEST");
        assertThat(results2).hasSize(1);
    }

    @Test
    @DisplayName("Find available books should return books with copies > 0")
    void testFindAvailableBooks() {
        bookRepository.save(new Book("Unavailable Book", "978-0000000002", 2001, "Fiction", 0, testAuthor));
        List<Book> available = bookRepository.findAvailableBooks();
        assertThat(available).hasSize(1);
        assertThat(available.get(0).getTitle()).isEqualTo("Test Book");
    }

    @Test
    @DisplayName("Find books by author name inner join")
    void testFindBooksByAuthorName() {
        List<Book> books = bookRepository.findBooksByAuthorName("Test");
        assertThat(books).hasSize(1);
    }

    @Test
    @DisplayName("Save and retrieve book")
    void testSaveBook() {
        Book newBook = new Book("New Book", "978-0000000099", 2023, "Mystery", 2, testAuthor);
        Book saved = bookRepository.save(newBook);
        assertThat(saved.getId()).isNotNull();
        assertThat(bookRepository.findAll()).hasSize(2);
    }
}
