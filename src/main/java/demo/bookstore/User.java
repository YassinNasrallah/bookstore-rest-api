package demo.bookstore;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

/**
 * UserRepository
 */
@Table("APP_USER")
public record User(@Id Long id, String username, String email, String password, String role) {
} 

