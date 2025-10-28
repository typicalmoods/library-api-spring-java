package com.github.typicalmoods.library_api.config;

import com.github.typicalmoods.library_api.model.Book;
import com.github.typicalmoods.library_api.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    
    @Bean
    CommandLineRunner initDatabase(BookRepository bookRepository) {
        return args -> {
            // Harry Potter series
            bookRepository.save(new Book(
                    "Harry Potter and the Philosopher's Stone",
                    "J.K. Rowling",
                    "9780439708180",
                    15,
                    19.99
            ));
            
            bookRepository.save(new Book(
                    "Harry Potter and the Chamber of Secrets",
                    "J.K. Rowling",
                    "9780439064873",
                    12,
                    19.99
            ));
            
            bookRepository.save(new Book(
                    "Harry Potter and the Prisoner of Azkaban",
                    "J.K. Rowling",
                    "9780439136365",
                    10,
                    21.99
            ));
            
            // The Lord of the Rings
            bookRepository.save(new Book(
                    "The Fellowship of the Ring",
                    "J.R.R. Tolkien",
                    "9780547928210",
                    20,
                    24.99
            ));
            
            bookRepository.save(new Book(
                    "The Two Towers",
                    "J.R.R. Tolkien",
                    "9780547928203",
                    18,
                    24.99
            ));
            
            bookRepository.save(new Book(
                    "The Return of the King",
                    "J.R.R. Tolkien",
                    "9780547928197",
                    16,
                    24.99
            ));
            
            // Other classics
            bookRepository.save(new Book(
                    "1984",
                    "George Orwell",
                    "9780451524935",
                    25,
                    15.99
            ));
            
            bookRepository.save(new Book(
                    "To Kill a Mockingbird",
                    "Harper Lee",
                    "9780061120084",
                    22,
                    18.99
            ));
            
            bookRepository.save(new Book(
                    "The Great Gatsby",
                    "F. Scott Fitzgerald",
                    "9780743273565",
                    30,
                    14.99
            ));
            
            bookRepository.save(new Book(
                    "Pride and Prejudice",
                    "Jane Austen",
                    "9780141439518",
                    28,
                    12.99
            ));
            
            // Modern bestsellers
            bookRepository.save(new Book(
                    "The Hunger Games",
                    "Suzanne Collins",
                    "9780439023481",
                    35,
                    17.99
            ));
            
            bookRepository.save(new Book(
                    "The Da Vinci Code",
                    "Dan Brown",
                    "9780307474278",
                    20,
                    16.99
            ));
            
            // Out of stock book for testing
            bookRepository.save(new Book(
                    "Out of Stock Book",
                    "Test Author",
                    "9999999999999",
                    0,
                    9.99
            ));
            
            System.out.println("✅ Database initialized with sample books");
        };
    }
}
