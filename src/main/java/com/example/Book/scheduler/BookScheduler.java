package com.example.Book.scheduler;

import com.example.Book.Entity.Book;
import com.example.Book.Repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookScheduler {

    @Autowired
    BookRepository bookRepository;

    @Scheduled(fixedRate = 60000)
    public void processPendingStatusOfBook() {
        List<Book> books = bookRepository.findByStatus("PENDING");

        books.forEach(book -> {
            book.setStatus("COMPLETED");
            System.out.println("Books: "+book.getEmail());
            bookRepository.save(book);
        });

        System.out.println("Processed pending orders"+ books.size());
    }
}
