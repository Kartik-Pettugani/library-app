package com.library.service;

import com.library.entity.Author;
import com.library.repository.AuthorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorService authorService;

    private Author mockAuthor;

    @BeforeEach
    void setUp() {
        mockAuthor = new Author("George Orwell", "British", 1903, "Known for dystopian classics.");
        mockAuthor.setId(1L);
    }

    @Test
    @DisplayName("Should return all authors")
    void testGetAllAuthors() {
        when(authorRepository.findAll()).thenReturn(List.of(mockAuthor));
        List<Author> authors = authorService.getAllAuthors();
        assertThat(authors).hasSize(1);
        assertThat(authors.get(0).getName()).isEqualTo("George Orwell");
        verify(authorRepository).findAll();
    }

    @Test
    @DisplayName("Should find author by ID")
    void testGetAuthorById() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(mockAuthor));
        Optional<Author> found = authorService.getAuthorById(1L);
        assertThat(found).isPresent();
        assertThat(found.get().getNationality()).isEqualTo("British");
    }

    @Test
    @DisplayName("Should return empty optional when author not found")
    void testGetAuthorById_NotFound() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());
        Optional<Author> found = authorService.getAuthorById(99L);
        assertThat(found).isEmpty();
    }

    @Test
    @DisplayName("Should save new author")
    void testSaveAuthor() {
        when(authorRepository.save(any(Author.class))).thenReturn(mockAuthor);
        Author saved = authorService.saveAuthor(mockAuthor);
        assertThat(saved.getName()).isEqualTo("George Orwell");
        verify(authorRepository).save(mockAuthor);
    }

    @Test
    @DisplayName("Should update author successfully")
    void testUpdateAuthor() {
        Author updated = new Author("George Orwell Updated", "British", 1903, "Updated bio.");
        when(authorRepository.findById(1L)).thenReturn(Optional.of(mockAuthor));
        when(authorRepository.save(any(Author.class))).thenAnswer(inv -> inv.getArgument(0));

        Author result = authorService.updateAuthor(1L, updated);
        assertThat(result.getName()).isEqualTo("George Orwell Updated");
        assertThat(result.getBio()).isEqualTo("Updated bio.");
    }

    @Test
    @DisplayName("Should throw exception when updating non-existent author")
    void testUpdateAuthor_NotFound() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());
        Author updated = new Author("Nobody", "Unknown", 1900, "Bio");
        assertThatThrownBy(() -> authorService.updateAuthor(99L, updated))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Author not found");
    }

    @Test
    @DisplayName("Should delete author")
    void testDeleteAuthor() {
        doNothing().when(authorRepository).deleteById(1L);
        authorService.deleteAuthor(1L);
        verify(authorRepository).deleteById(1L);
    }

    @Test
    @DisplayName("Should return authors with books")
    void testGetAuthorsWithBooks() {
        when(authorRepository.findAuthorsWithBooks()).thenReturn(List.of(mockAuthor));
        List<Author> result = authorService.getAuthorsWithBooks();
        assertThat(result).hasSize(1);
        verify(authorRepository).findAuthorsWithBooks();
    }

    @Test
    @DisplayName("Should check existence by ID")
    void testExistsById() {
        when(authorRepository.existsById(1L)).thenReturn(true);
        when(authorRepository.existsById(99L)).thenReturn(false);
        assertThat(authorService.existsById(1L)).isTrue();
        assertThat(authorService.existsById(99L)).isFalse();
    }
}
