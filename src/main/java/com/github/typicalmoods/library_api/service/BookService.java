package com.github.typicalmoods.library_api.service;

import com.github.typicalmoods.library_api.dto.BookResponse;
import com.github.typicalmoods.library_api.exception.BookNotFoundException;
import com.github.typicalmoods.library_api.exception.OutOfStockException;
import com.github.typicalmoods.library_api.model.Book;
import com.github.typicalmoods.library_api.repository.BookRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<BookResponse> getAllBooks(int skip, int limit) {
        Pageable pageable = PageRequest.of(skip / limit, limit);
        return bookRepository.findAll(pageable)
                .stream()
                .map(BookResponse::mapToResponse)
                .toList();
    }

    public BookResponse getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
        return BookResponse.mapToResponse(book);
    }

    public List<BookResponse> searchBooks(String name, String author, String isbn) {
        List<Book> books = bookRepository.searchBooks(name, author, isbn);
        return books.stream()
                .map(BookResponse::mapToResponse)
                .toList();
    }

    @Transactional
    public BookResponse buyBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));

        if (book.getStock() <= 0) {
            throw new OutOfStockException(id);
        }

        book.setStock(book.getStock() - 1);
        Book savedBook = bookRepository.save(book);
        return BookResponse.mapToResponse(savedBook);
    }
}
