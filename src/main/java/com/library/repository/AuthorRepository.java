package com.library.repository;

import com.library.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    // Find authors by nationality
    List<Author> findByNationality(String nationality);

    // Find author by exact name (case-insensitive)
    Optional<Author> findByNameIgnoreCase(String name);

    // Find authors born after a given year
    List<Author> findByBirthYearGreaterThan(Integer year);

    // Custom JPQL: Authors who have at least one book
    @Query("SELECT DISTINCT a FROM Author a INNER JOIN a.books b")
    List<Author> findAuthorsWithBooks();

    // Custom JPQL: Authors with book count
    @Query("SELECT a.name, COUNT(b) FROM Author a INNER JOIN a.books b GROUP BY a.id, a.name")
    List<Object[]> findAuthorBookCounts();
}
