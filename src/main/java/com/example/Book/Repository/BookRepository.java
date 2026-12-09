package com.example.Book.Repository;

import com.example.Book.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {
    public Optional<Book> findBookByTitle(String title);

    List<Book> findByStatus(String pending);
}
