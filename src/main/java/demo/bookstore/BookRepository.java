package demo.bookstore;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

/**
 * BookRepository
 */
public interface BookRepository extends CrudRepository<Book, Long>,
PagingAndSortingRepository<Book, Long>{
    
}