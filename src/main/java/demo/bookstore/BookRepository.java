package demo.bookstore;

import org.springframework.data.repository.CrudRepository;

/**
 * BookRepository
 */
public interface BookRepository extends CrudRepository<Book, Long> {
}