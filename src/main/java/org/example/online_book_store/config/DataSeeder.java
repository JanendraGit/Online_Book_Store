package org.example.online_book_store.config;

import lombok.RequiredArgsConstructor;
import org.example.online_book_store.Repository.BookRepository;
import org.example.online_book_store.Repository.UserRepository;
import org.example.online_book_store.model.Book;
import org.example.online_book_store.model.Role;
import org.example.online_book_store.model.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        seedUsers();
        seedBooks();
    }

    private void seedUsers() {
        if (userRepository.count() == 0) {
            User admin = new User();
            admin.setName("Admin User");
            admin.setEmail("admin@example.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(Role.ROLE_ADMIN);

            User user = new User();
            user.setName("John Doe");
            user.setEmail("john@example.com");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setRole(Role.ROLE_REGISTERED);

            userRepository.saveAll(Arrays.asList(admin, user));
            System.out.println("Users seeded successfully!");
        }
    }

    private void seedBooks() {
        if (bookRepository.count() == 0) {
            Book b1 = new Book();
            b1.setTitle("The Great Gatsby");
            b1.setAuthor("F. Scott Fitzgerald");
            b1.setCategory("Classic");
            b1.setPrice(new BigDecimal("12.99"));
            b1.setStockQuantity(50);
            b1.setDescription("The Great Gatsby is a 1925 novel by American writer F. Scott Fitzgerald. Set in the Jazz Age on Long Island, near New York City, the novel depicts first-person narrator Nick Carraway's interactions with mysterious millionaire Jay Gatsby and Gatsby's obsession to reunite with his former lover, Daisy Buchanan.");
            b1.setCoverImageUrl("https://images.unsplash.com/photo-1544947950-fa07a98d237f?auto=format&fit=crop&w=800&q=80");

            Book b2 = new Book();
            b2.setTitle("Clean Code");
            b2.setAuthor("Robert C. Martin");
            b2.setCategory("Technology");
            b2.setPrice(new BigDecimal("34.99"));
            b2.setStockQuantity(20);
            b2.setDescription("Even bad code can function. But if code isn't clean, it can bring a development organization to its knees. Every year, countless hours and significant resources are lost because of poorly written code. But it doesn't have to be that way.");
            b2.setCoverImageUrl("https://images.unsplash.com/photo-1532012197267-da84d127e765?auto=format&fit=crop&w=800&q=80");

            Book b3 = new Book();
            b3.setTitle("The Hobbit");
            b3.setAuthor("J.R.R. Tolkien");
            b3.setCategory("Fantasy");
            b3.setPrice(new BigDecimal("15.50"));
            b3.setStockQuantity(35);
            b3.setDescription("The Hobbit, or There and Back Again is a children's fantasy novel by English author J. R. R. Tolkien. It was published on 21 September 1937 to wide critical acclaim, being nominated for the Carnegie Medal and awarded a prize from the New York Herald Tribune for best juvenile fiction.");
            b3.setCoverImageUrl("https://images.unsplash.com/photo-1629198688000-71f23e745b6e?auto=format&fit=crop&w=800&q=80");

            Book b4 = new Book();
            b4.setTitle("1984");
            b4.setAuthor("George Orwell");
            b4.setCategory("Dystopian");
            b4.setPrice(new BigDecimal("11.99"));
            b4.setStockQuantity(40);
            b4.setDescription("Nineteen Eighty-Four is a dystopian social science fiction novel and cautionary tale written by the English writer George Orwell. It was published on 8 June 1949 by Secker & Warburg as Orwell's ninth and final book completed in his lifetime.");
            b4.setCoverImageUrl("https://images.unsplash.com/photo-1535905557558-afc4877a26fc?auto=format&fit=crop&w=800&q=80");

            Book b5 = new Book();
            b5.setTitle("The Alchemist");
            b5.setAuthor("Paulo Coelho");
            b5.setCategory("Adventure");
            b5.setPrice(new BigDecimal("14.99"));
            b5.setStockQuantity(25);
            b5.setDescription("The Alchemist is a novel by Brazilian author Paulo Coelho that was first published in 1988. Originally written in Portuguese, it became a widely translated international bestseller.");
            b5.setCoverImageUrl("https://images.unsplash.com/photo-1543002588-bfa74002ed7e?auto=format&fit=crop&w=800&q=80");

            Book b6 = new Book();
            b6.setTitle("Thinking, Fast and Slow");
            b6.setAuthor("Daniel Kahneman");
            b6.setCategory("Psychology");
            b6.setPrice(new BigDecimal("18.00"));
            b6.setStockQuantity(15);
            b6.setDescription("The book's central thesis is a dichotomy between two modes of thought: 'System 1' is fast, instinctive and emotional; 'System 2' is slower, more deliberative, and more logical.");
            b6.setCoverImageUrl("https://images.unsplash.com/photo-1589829085413-56de8ae18c73?auto=format&fit=crop&w=800&q=80");

            bookRepository.saveAll(Arrays.asList(b1, b2, b3, b4, b5, b6));
            System.out.println("Books seeded successfully!");
        }
    }
}
