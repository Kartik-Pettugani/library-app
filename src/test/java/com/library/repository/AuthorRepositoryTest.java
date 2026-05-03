package com.library.repository;

import com.library.entity.Author;
import com.library.entity.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class AuthorRepositoryTest {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        authorRepository.deleteAll();

        Author a1 = authorRepository.save(new Author("Jane Austen", "British", 1775, "Pride and Prejudice author."));
        Author a2 = authorRepository.save(new Author("Leo Tolstoy", "Russian", 1828, "War and Peace author."));
        Author a3 = authorRepository.save(new Author("Emily Bronte", "British", 1818, "Wuthering Heights author."));

        bookRepository.save(new Book("Pride and Prejudice", "978-0001", 1813, "Romance", 5, a1));
        bookRepository.save(new Book("War and Peace", "978-0002", 1869, "Historical Fiction", 2, a2));
    }

    @Test
    @DisplayName("Should find authors by nationality")
    void testFindByNationality() {
        List<Author> british = authorRepository.findByNationality("British");
        assertThat(british).hasSize(2);
    }

    @Test
    @DisplayName("Should find author by name case-insensitively")
    void testFindByNameIgnoreCase() {
        Optional<Author> found = authorRepository.findByNameIgnoreCase("jane austen");
        assertThat(found).isPresent();
        assertThat(found.get().getNationality()).isEqualTo("British");
    }

    @Test
    @DisplayName("Should find authors born after given year")
    void testFindByBirthYearGreaterThan() {
        List<Author> found = authorRepository.findByBirthYearGreaterThan(1800);
        assertThat(found).hasSize(2); // Tolstoy (1828) and Emily Bronte (1818)
    }

    @Test
    @DisplayName("Custom INNER JOIN: should find only authors with books")
    void testFindAuthorsWithBooks() {
        List<Author> authorsWithBooks = authorRepository.findAuthorsWithBooks();
        assertThat(authorsWithBooks).hasSize(2); // Jane Austen and Leo Tolstoy have books, Emily does not
    }

    @Test
    @DisplayName("Custom query: author book counts")
    void testFindAuthorBookCounts() {
        List<Object[]> counts = authorRepository.findAuthorBookCounts();
        assertThat(counts).hasSize(2);
    }

    @Test
    @DisplayName("Should save and retrieve author")
    void testSaveAuthor() {
        Author author = new Author("New Author", "American", 1980, "New bio.");
        Author saved = authorRepository.save(author);
        assertThat(saved.getId()).isNotNull();
        assertThat(authorRepository.count()).isEqualTo(4);
    }

    @Test
    @DisplayName("Should delete author by ID")
    void testDeleteAuthor() {
        Author a = authorRepository.findByNameIgnoreCase("Emily Bronte").orElseThrow();
        authorRepository.deleteById(a.getId());
        assertThat(authorRepository.count()).isEqualTo(2);
    }
}
