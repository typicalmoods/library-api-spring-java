package com.github.typicalmoods.library_api.repository;

import com.github.typicalmoods.library_api.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("SELECT b FROM Book b WHERE "
            + "(:name IS NULL OR LOWER(b.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND "
            + "(:author IS NULL OR LOWER(b.author) LIKE LOWER(CONCAT('%', :author, '%'))) AND "
            + "(:isbn IS NULL OR b.isbn = :isbn)")
    List<Book> searchBooks(@Param("name") String name,
                           @Param("author") String author,
                           @Param("isbn") String isbn);
}
