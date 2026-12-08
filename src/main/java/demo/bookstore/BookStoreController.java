package demo.bookstore;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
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

     


    
}
