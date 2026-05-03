package com.library.service;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private BookService bookService;

    private Author mockAuthor;
    private Book mockBook;

    @BeforeEach
    void setUp() {
        mockAuthor = new Author("George Orwell", "British", 1903, "Bio");
        mockAuthor.setId(1L);

        mockBook = new Book("1984", "978-0451524935", 1949, "Dystopian", 5, mockAuthor);
        mockBook.setId(1L);
    }

    @Test
    @DisplayName("Should return all books")
    void testGetAllBooks() {
        when(bookRepository.findAll()).thenReturn(List.of(mockBook));
        List<Book> books = bookService.getAllBooks();
        assertThat(books).hasSize(1);
        assertThat(books.get(0).getTitle()).isEqualTo("1984");
        verify(bookRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should return book by ID")
    void testGetBookById() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(mockBook));
        Optional<Book> found = bookService.getBookById(1L);
        assertThat(found).isPresent();
        assertThat(found.get().getIsbn()).isEqualTo("978-0451524935");
    }

    @Test
    @DisplayName("Should save valid book")
    void testSaveBook() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(mockAuthor));
        when(bookRepository.findByIsbn(anyString())).thenReturn(Optional.empty());
        when(bookRepository.save(any(Book.class))).thenReturn(mockBook);

        Book saved = bookService.saveBook(mockBook);
        assertThat(saved.getTitle()).isEqualTo("1984");
        verify(bookRepository).save(mockBook);
    }

    @Test
    @DisplayName("Should throw exception when ISBN already exists")
    void testSaveBook_DuplicateIsbn() {
        Book existingBook = new Book("Another Book", "978-0451524935", 1940, "Fiction", 1, mockAuthor);
        existingBook.setId(99L);

        when(authorRepository.findById(1L)).thenReturn(Optional.of(mockAuthor));
        when(bookRepository.findByIsbn("978-0451524935")).thenReturn(Optional.of(existingBook));

        assertThatThrownBy(() -> bookService.saveBook(mockBook))
                .isInstanceOf(DataIntegrityViolationException.class)
                .hasMessageContaining("already exists");
    }

    @Test
    @DisplayName("Should throw exception when author not found")
    void testSaveBook_AuthorNotFound() {
        when(authorRepository.findById(1L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> bookService.saveBook(mockBook))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Author not found");
    }

    @Test
    @DisplayName("Should update existing book")
    void testUpdateBook() {
        Book updatedBook = new Book("1984 - Updated", "978-0451524935", 1949, "Dystopian", 10, mockAuthor);
        updatedBook.setId(1L);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(mockBook));
        when(bookRepository.findByIsbn(anyString())).thenReturn(Optional.empty());
        when(authorRepository.findById(1L)).thenReturn(Optional.of(mockAuthor));
        when(bookRepository.save(any(Book.class))).thenReturn(updatedBook);

        Book result = bookService.updateBook(1L, updatedBook);
        assertThat(result.getTitle()).isEqualTo("1984 - Updated");
        assertThat(result.getAvailableCopies()).isEqualTo(10);
    }

    @Test
    @DisplayName("Should throw when updating non-existent book")
    void testUpdateBook_NotFound() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> bookService.updateBook(99L, mockBook))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("not found");
    }

    @Test
    @DisplayName("Should return books with author details via INNER JOIN")
    void testGetAllBooksWithAuthorDetails() {
        BookAuthorDTO dto = new BookAuthorDTO(1L, "1984", "978-0451524935", 1949,
                "Dystopian", 5, 1L, "George Orwell", "British");
        when(bookRepository.findAllBooksWithAuthorDetails()).thenReturn(List.of(dto));

        List<BookAuthorDTO> result = bookService.getAllBooksWithAuthorDetails();
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getAuthorName()).isEqualTo("George Orwell");
    }

    @Test
    @DisplayName("Should delete book by ID")
    void testDeleteBook() {
        doNothing().when(bookRepository).deleteById(1L);
        bookService.deleteBook(1L);
        verify(bookRepository, times(1)).deleteById(1L);
    }
}
