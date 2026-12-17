package demo.bookstore;
import net.minidev.json.JSONArray;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureTestRestTemplate
public class UserControllerTest {
    @Autowired
    TestRestTemplate restTemplate;

    @Test
    void shouldCreatNewUser(){
        User newUser = new User(null, "omaima", "omaimakholal@gmail.com", "123456789", "USER");
       
        ResponseEntity<Void> creatNewUser = restTemplate.postForEntity("/user", newUser, Void.class);
         assertThat(creatNewUser.getStatusCode()).isEqualTo(HttpStatus.CREATED);



    }
    
}
