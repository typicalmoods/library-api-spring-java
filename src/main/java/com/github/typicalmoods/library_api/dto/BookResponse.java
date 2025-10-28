package com.github.typicalmoods.library_api.dto;

import com.github.typicalmoods.library_api.model.Book;

public record BookResponse(
        Long id,
        String name,
        String author,
        String isbn,
        Integer stock,
        Double price
) {

    public static BookResponse mapToResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getName(),
                book.getAuthor(),
                book.getIsbn(),
                book.getStock(),
                book.getPrice()
        );
    }
}
