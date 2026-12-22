package demo.bookstore;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.isNotNull;

import java.net.URI;

import net.minidev.json.JSONArray;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.annotation.DirtiesContext;

import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureTestRestTemplate
class BookstoreApplicationTests {

    @Autowired
    TestRestTemplate restTemplate;

    @Test
    void shouldReturnABookWhenDataIsFound() {
        // authed() it send request with login information
        // RestTemplate send request without log in
        ResponseEntity<String> response = authed().getForEntity("/books/1", String.class);
        System.out.println(response.getBody());   // shows the server's error
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
      
        DocumentContext documentContext = JsonPath.parse(response.getBody());
        
        Number id = documentContext.read("$.id");
        assertThat(id).isEqualTo(1);

        String title = documentContext.read("$.title");
        assertThat(title).isEqualTo("game of thrones");
    }

    @Test 
    void shouldNotReturnABookWithAnUnknownId(){
        ResponseEntity<String> response = authed().getForEntity("/books/9999", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody()).isBlank();
    }

    // create new data testing
    @Test
    void shouldAllowAdminToCreateABook(){
        // first : we will send new data
        // the id will be null , the server will creat it
        Book newBook = new Book(null, "Red Dead Redemption 2", "Rockstar");
        ResponseEntity<Void> createResponse = authed().postForEntity("/books", newBook, Void.class);
        assertThat(createResponse.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        
        // Second : get the data by location
        // should return OK
        URI LocationOfNewBook = createResponse.getHeaders().getLocation();
        ResponseEntity<String> response = authed().getForEntity(LocationOfNewBook, String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);

        // Read the value
        DocumentContext documentContext = JsonPath.parse(response.getBody());
        Number id = documentContext.read("$.id");
        String title = documentContext.read("$.title");
        assertThat(id).isNotNull();
        assertThat(title).isEqualTo("Red Dead Redemption 2");
    }
     
    @Test
    @DirtiesContext //Spring resets the app and database afterwards and other tests start clean.
    // we want to fix a mistake 
    void shouldAllowAdminToUpdateAbook(){
        // send new data with new author, id and title are null because we dont want to change it
       Book UpdateBook = new Book(null, "The rings of power", "JK Rowling");
       HttpEntity<Book> request = new HttpEntity<>(UpdateBook);

       ResponseEntity<Void> response = authed()
       .exchange("/books/3", HttpMethod.PUT, request, Void.class);

       assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);

       // get the new updated
       ResponseEntity<String> getNewData = authed()
       .getForEntity("/books/3", String.class);
        assertThat(getNewData.getStatusCode()).isEqualTo(HttpStatus.OK);

        // Read new data
        DocumentContext documentContext = JsonPath.parse(getNewData.getBody());
        Number id = documentContext.read("$.id");
        
        String title = documentContext.read("$.title");
       
        String author = documentContext.read("$.author");
        assertThat(id).isEqualTo(3);
         assertThat(title).isEqualTo("The rings of power");
        assertThat(author).isEqualTo("JK Rowling");
       
    }

    @Test
    void shouldNotAllowUserToCreateABook(){
        ResponseEntity<Void> response = user()
        .exchange("/books", HttpMethod.POST, null, Void.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.FORBIDDEN);
    }

    @Test
    void shouldNotAllowUserToDeleteABook(){
        ResponseEntity<Void> response = user()
        .exchange("/books", HttpMethod.DELETE, null, Void.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.FORBIDDEN);
        
        // PROVE THAT DATA NOT DELETED
        ResponseEntity<String> checkdata = authed()
        .getForEntity("/books/1", String.class);
        assertThat(checkdata.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    void shouldNotAllowUsersToUpdateAbook(){
        ResponseEntity<Void> response = user()
        .exchange("/books/1", HttpMethod.PATCH, null, Void.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.FORBIDDEN);
    }

    // test pagnation and sorting (Default values test)
      @Test 
      void shouldReturnASortedPageOfCashCardsWithNoParametersAndUseDefaultValues(){
        ResponseEntity<String> response = authed().getForEntity("/books", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);

        DocumentContext documentContext = JsonPath.parse(response.getBody());
        // to read all pages
        JSONArray pages = documentContext.read("$[*]");
        assertThat(pages.size()).isEqualTo(3);
        // $[*].title means read every title from the array
        JSONArray titles = documentContext.read("$[*].title");
       assertThat(titles).containsExactly("The rings of power","game of thrones","harry potter");
      }

      
      
    // Returns a TestRestTemplate that sends Basic Auth with every request
    private TestRestTemplate authed(){
        return restTemplate.withBasicAuth("yassin", "abc123");
    }
    
    private TestRestTemplate user(){
        return restTemplate.withBasicAuth("omaima", "abc123");
    }
    // WHEN USER NOT FOUND OR USER SEND NO CREDENTIALS
    @Test
    void shouldRejectUsersWhoAreNotAuthenticated(){
        ResponseEntity<String> response = restTemplate.getForEntity("/books/1", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED);
    }
    
    // REJECT IF PASSWORD INCORECT
    @Test
    void shouldRejectWrongPasword(){
        ResponseEntity<String> response = restTemplate
        .withBasicAuth("yassin", "wrong-pswrd")
        .getForEntity("/books/1", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED);
    }


    


}