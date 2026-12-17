package demo.bookstore;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/user")

public class UserController {
    private final UserRepository userRepository;
    public UserController(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @PostMapping
     public ResponseEntity<Void> creatNewData(@RequestBody User newUser , UriComponentsBuilder ucb){
      User savedUser = userRepository.save(newUser);
      URI LocationOfNewUser = ucb
      .path("/user/{id}")
      .buildAndExpand(savedUser.id())
      .toUri();
      return ResponseEntity.created(LocationOfNewUser).build();
     }
}
