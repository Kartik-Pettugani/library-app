package com.library;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(AuthorRepository authorRepo, BookRepository bookRepo) {
        return args -> {
            // Seed 10 Authors
            Author a1 = authorRepo.save(new Author("George Orwell", "British", 1903, "Known for dystopian classics like 1984 and Animal Farm."));
            Author a2 = authorRepo.save(new Author("J.K. Rowling", "British", 1965, "Creator of the Harry Potter series, one of the best-selling book series in history."));
            Author a3 = authorRepo.save(new Author("Gabriel Garcia Marquez", "Colombian", 1927, "Nobel Prize winner, pioneer of magical realism."));
            Author a4 = authorRepo.save(new Author("Agatha Christie", "British", 1890, "Queen of crime fiction, creator of Hercule Poirot."));
            Author a5 = authorRepo.save(new Author("Haruki Murakami", "Japanese", 1949, "Internationally acclaimed novelist known for surreal storytelling."));
            Author a6 = authorRepo.save(new Author("Leo Tolstoy", "Russian", 1828, "Author of War and Peace and Anna Karenina."));
            Author a7 = authorRepo.save(new Author("Jane Austen", "British", 1775, "Known for romantic fiction set among the landed gentry."));
            Author a8 = authorRepo.save(new Author("Franz Kafka", "Czech", 1883, "Existentialist writer known for surreal and absurdist works."));
            Author a9 = authorRepo.save(new Author("Toni Morrison", "American", 1931, "Nobel Prize-winning author of Beloved and Song of Solomon."));
            Author a10 = authorRepo.save(new Author("Fyodor Dostoevsky", "Russian", 1821, "Author of Crime and Punishment and The Brothers Karamazov."));

            // Seed 10 Books
            bookRepo.save(new Book("1984", "978-0451524935", 1949, "Dystopian", 5, a1));
            bookRepo.save(new Book("Animal Farm", "978-0451526342", 1945, "Political Satire", 3, a1));
            bookRepo.save(new Book("Harry Potter and the Philosopher's Stone", "978-0439708180", 1997, "Fantasy", 7, a2));
            bookRepo.save(new Book("One Hundred Years of Solitude", "978-0060883287", 1967, "Magical Realism", 2, a3));
            bookRepo.save(new Book("Murder on the Orient Express", "978-0062693662", 1934, "Mystery", 4, a4));
            bookRepo.save(new Book("Norwegian Wood", "978-0375704024", 1987, "Literary Fiction", 3, a5));
            bookRepo.save(new Book("War and Peace", "978-1400079988", 1869, "Historical Fiction", 2, a6));
            bookRepo.save(new Book("Pride and Prejudice", "978-0141439518", 1813, "Romance", 6, a7));
            bookRepo.save(new Book("The Trial", "978-0805209990", 1925, "Philosophical Fiction", 3, a8));
            bookRepo.save(new Book("Beloved", "978-1400033416", 1987, "Historical Fiction", 4, a9));

            System.out.println("✅ Database seeded: 10 Authors and 10 Books loaded.");
        };
    }
}
