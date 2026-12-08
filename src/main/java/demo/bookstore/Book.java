package demo.bookstore;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.annotation.Id;
@Table("BOOKS")
public record Book(@Id  Long id, String title, String author) {
    
}
