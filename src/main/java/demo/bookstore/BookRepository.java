package demo.bookstore;

import org.springframework.boot.data.autoconfigure.web.DataWebProperties.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

/**
 * BookRepository
 */
public interface BookRepository extends CrudRepository<Book, Long>,
PagingAndSortingRepository<Book, Long>{
    // remove FindByIdAndOwner because we dont need it
   
}