package com.library.repository;

import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // Find books by genre
    List<Book> findByGenre(String genre);

    // Find by ISBN
    Optional<Book> findByIsbn(String isbn);

    // Find books by author ID
    List<Book> findByAuthorId(Long authorId);

    // Find books published in a specific year
    List<Book> findByPublishedYear(Integer year);

    // INNER JOIN query: returns all books with their author info
    @Query("SELECT new com.library.entity.BookAuthorDTO(" +
           "b.id, b.title, b.isbn, b.publishedYear, b.genre, b.availableCopies, " +
           "a.id, a.name, a.nationality) " +
           "FROM Book b INNER JOIN b.author a")
    List<BookAuthorDTO> findAllBooksWithAuthorDetails();

    // Custom JPQL: Books available (copies > 0) with author
    @Query("SELECT b FROM Book b INNER JOIN b.author a WHERE b.availableCopies > 0")
    List<Book> findAvailableBooks();

    // Search books by title (case-insensitive)
    @Query("SELECT b FROM Book b WHERE LOWER(b.title) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Book> searchByTitle(@Param("keyword") String keyword);

    // Books by author name (inner join)
    @Query("SELECT b FROM Book b INNER JOIN b.author a WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Book> findBooksByAuthorName(@Param("name") String name);
}
