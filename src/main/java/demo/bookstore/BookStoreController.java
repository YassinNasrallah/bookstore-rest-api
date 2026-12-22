package demo.bookstore;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.security.Principal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController 
@RequestMapping("/books")
public class BookStoreController {
  // get acces to database so we can use Bookrepository
    private final BookRepository bookRepository;
   
    // contructor
    public BookStoreController(BookRepository bookRepository){
      this.bookRepository = bookRepository;
    }

    // get the data
     @GetMapping("/{requestedId}")
     public ResponseEntity<Book> findById(@PathVariable Long requestedId){
            //Optional<Book> is a container that holds either a Book (if found) or nothing (if not found), so you never get a surprise null
      Optional<Book> bookOptional = bookRepository.findById(requestedId);
      if(bookOptional.isPresent()){
        return ResponseEntity.ok(bookOptional.get());
      } else return ResponseEntity.notFound().build();
     }

     // post new data data
     @PostMapping 
     public ResponseEntity<Void> creatNewData(@RequestBody Book newBook, UriComponentsBuilder ucb){;
      // creates and saves it
     Book savedBook = bookRepository.save(newBook);
     // get data location
     URI LocationOfNewBook = ucb
     .path("/books/{id}")
     .buildAndExpand(savedBook.id())
     .toUri();
     // sends 201 + Location
     return ResponseEntity.created(LocationOfNewBook).build();
     }

     // pagination and sorting method
     @GetMapping 
     // ResponseEntity<List<Book>> is an HTTP response whose body is a list of books
     public ResponseEntity<List<Book>> findAll(Pageable pageable){
      Page<Book> page = bookRepository.findAll(
        PageRequest.of(
          pageable.getPageNumber(),
          pageable.getPageSize(),
          pageable.getSortOr(Sort.by(Sort.Direction.ASC, "title"))
        )
      );
      return ResponseEntity.ok(page.getContent());
     }
     // update library
     @PutMapping("/{requestedId}")
     public ResponseEntity<Void> putNewData(
      @PathVariable Long requestedId,
      @RequestBody Book booklibraryUpdate
      // remove principal cause security confige will handle login
     ){
       Book exciting = bookRepository.findById(requestedId).orElse(null);
       if(exciting == null)
       {
        return ResponseEntity.notFound().build();
       }
       Book update = new Book(exciting.id(), booklibraryUpdate.title(), booklibraryUpdate.author());
       bookRepository.save(update);
       return ResponseEntity.noContent().build();
     }

     // create users


     


    
}
