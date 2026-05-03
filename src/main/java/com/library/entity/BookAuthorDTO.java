package com.library.entity;

public class BookAuthorDTO {
    private Long bookId;
    private String bookTitle;
    private String isbn;
    private Integer publishedYear;
    private String genre;
    private Integer availableCopies;
    private Long authorId;
    private String authorName;
    private String nationality;

    public BookAuthorDTO(Long bookId, String bookTitle, String isbn, Integer publishedYear,
                         String genre, Integer availableCopies, Long authorId,
                         String authorName, String nationality) {
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.isbn = isbn;
        this.publishedYear = publishedYear;
        this.genre = genre;
        this.availableCopies = availableCopies;
        this.authorId = authorId;
        this.authorName = authorName;
        this.nationality = nationality;
    }

    public Long getBookId() { return bookId; }
    public String getBookTitle() { return bookTitle; }
    public String getIsbn() { return isbn; }
    public Integer getPublishedYear() { return publishedYear; }
    public String getGenre() { return genre; }
    public Integer getAvailableCopies() { return availableCopies; }
    public Long getAuthorId() { return authorId; }
    public String getAuthorName() { return authorName; }
    public String getNationality() { return nationality; }
}
