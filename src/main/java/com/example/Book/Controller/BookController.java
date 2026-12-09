package com.example.Book.Controller;

import com.example.Book.Entity.Book;
import com.example.Book.Service.BookService;
import com.example.Book.Service.CacheInspectionService;
import com.example.Book.exception.ProductNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book/v1")
public class BookController {

    @Autowired
    CacheInspectionService cacheInspectionService;

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping("/add")
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        Book savedBook = bookService.addBook(book);
        return ResponseEntity.ok(savedBook);
    }

    @GetMapping("/getBookByTitle/{names}")
    public ResponseEntity<?> getBookByTitle(@PathVariable String names) {
        Book bookByTitile = bookService.findBookByName(names).orElseThrow(() -> new ProductNotFoundException("This Book is not available names: " + names));
        return ResponseEntity.ok(bookByTitile);

    }

    @GetMapping("/getBookById/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable("id") Integer id) {
        Book bookById = bookService.findBookById(id).orElseThrow(() -> new ProductNotFoundException("This Book is not available id: " + id));
        return ResponseEntity.ok(bookById);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @PutMapping("/updateBook")
    public ResponseEntity<Book> updateBookByName(@RequestParam String name, @RequestBody Book book) {
        final Book updateByTitile = bookService.updateBookByName(name, book);
        return ResponseEntity.ok(updateByTitile);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> updateBookByName(@PathVariable Integer id) {
        bookService.deleteById(id);
        return ResponseEntity.ok("deleted successfully");
    }

    @GetMapping("/cacheData")
    public void getCacheData() {
        cacheInspectionService.printCacheContents("********BookCache***********");
    }

    @GetMapping("/health")
    public String getHealth() {
        return "Healthy";
    }
}
