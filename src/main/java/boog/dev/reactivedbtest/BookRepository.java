package boog.dev.reactivedbtest;

import org.springframework.data.repository.reactive.*;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends ReactiveCrudRepository<Book, Integer> {
}
