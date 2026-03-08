package boog.dev.reactivedbtest;

import java.util.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.util.*;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.*;

@RestController
@RequestMapping("/books")
public class Controller {

    @Autowired
    private BookRepository bookRepository;

    @GetMapping
    public Flux<Book> getBooks() {
        return bookRepository.findAll().log();
    }

    @GetMapping("/createMassive")
    public Flux<Book> createBook() {
        List<Book> books = new ArrayList<>();
        for (int i=0; i<1000; i++) {
            Book book = new Book();
            book.setTitle("Book " + i);
            Mono<Book> savedBook = bookRepository.save(book);
            books.add(savedBook.block());

            Assert.notNull(savedBook, "Book could not be saved");
        }

        return Flux.fromStream(books.stream());
    }
}
