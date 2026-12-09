package com.example.Book.Service;
import com.example.Book.Entity.Book;
import com.example.Book.Repository.BookRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class BookService {

    private final BookRepository bookRepository;
    //private final Logger logger = LoggerFactory.getLogger(BookService.class);

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Transactional
    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    @Cacheable(value = "bookcache", key = "#p0")
    public Optional<Book> findBookByName(String name) {
        System.out.println("===========Fetching Book by Name from DB================== ");
        return bookRepository.findBookByTitle(name);
    }

    @CachePut(value = "bookcache", key = "#p0")
    public Book updateBookByName(String name, Book book) {
        Book existingBook = bookRepository.findBookByTitle(name)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        existingBook.setTitle(book.getTitle());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setStatus(book.getStatus());

        return bookRepository.save(existingBook);
    }

    @CachePut(value = "bookcache", key = "#title")
    public void deleteById(Integer id) {
        bookRepository.deleteById(id);
    }

    public Optional<Book> findBookById(Integer id) {
        return bookRepository.findById(id);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
}
