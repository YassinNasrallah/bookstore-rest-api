package demo.bookstore;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration

public class SecurityConfig {
    // add filter chains
    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
          .authorizeHttpRequests(request -> request
            .requestMatchers("/books/**")
            .authenticated()
          )
          .httpBasic(Customizer.withDefaults())
          .csrf(csrf -> csrf.disable());
          return http.build();
    }
    
    // adds authentication 
    @Bean
    UserDetailsService testOnlyUsers(PasswordEncoder passwordEncoder){
      User.UserBuilder users = User.builder();
      UserDetails yassin = users
      .username("yassinnsr22")
    
      .password("123456789")
      .roles("ADMIN")
      .build();
      return new InMemoryUserDetailsManager(yassin);
    }
    
}
