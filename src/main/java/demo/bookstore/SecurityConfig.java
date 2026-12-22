package demo.bookstore;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.core.userdetails.User;

// mark the class is a source of beans
@Configuration
public class SecurityConfig {
    // add filter chains
    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
          // starts the rules for who can access what
          .authorizeHttpRequests(request -> request
            // any url under /books/ need a logged in user
            // only admin can post , delete or updata data
            .requestMatchers(HttpMethod.POST,"/books/**").hasRole("ADMIN")
            .requestMatchers(HttpMethod.DELETE, "/books/**").hasRole("ADMIN")
            .requestMatchers(HttpMethod.PUT, "/books/**").hasRole("ADMIN")
             // the normal users can read only
            .requestMatchers(HttpMethod.GET, "/books/**").hasAnyRole("ADMIN", "USER")  
            // anything else is blocked
            .anyRequest().denyAll()
          )
          // sent username and pswrd in the autho header
          .httpBasic(Customizer.withDefaults())
          .csrf(csrf -> csrf.disable());
          return http.build();
    }
    
    // adds authentication 
    @Bean
    // PasswordEncoder : pswrd is never stored as plain text
    UserDetailsService testOnlyUsers(PasswordEncoder passwordEncoder){
      User.UserBuilder admin = User.builder();
      UserDetails Admin = admin
      .username("yassin")
      .password(passwordEncoder.encode("abc123"))
      .roles("ADMIN")
      .build();

      User.UserBuilder user = User.builder();
      UserDetails User = user
      .username("omaima")
      .password(passwordEncoder.encode("abc123"))
      .roles("USER")
      .build();

      // keep user in memory
    return new InMemoryUserDetailsManager(Admin, User);
    }
    // This code creates a BCrypt password encoder
    @Bean
    PasswordEncoder passwordEncoder(){
      return new BCryptPasswordEncoder();
    }
}
