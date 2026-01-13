package org.example.online_book_store.Controller;

import lombok.RequiredArgsConstructor;
import org.example.online_book_store.DTO.BookDetailsDTO;
import org.example.online_book_store.DTO.BookSummaryDTO;
import org.example.online_book_store.Service.BookService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    // Public: For all users (Guests, Registered, Admin)
    @GetMapping
    public ResponseEntity<Page<BookSummaryDTO>> getAllBooks(Pageable pageable) {
        return ResponseEntity.ok(bookService.getAllBookSummaries(pageable));
    }

    // Public: For all users to get a brief overview
    @GetMapping("/{id}/summary")
    public ResponseEntity<BookSummaryDTO> getBookSummaryById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBookSummaryById(id));
    }

    // Protected: For Registered and Admin users
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('REGISTERED', 'ADMIN')")
    public ResponseEntity<BookDetailsDTO> getBookDetailsById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBookDetailsById(id));
    }

    // Public: For all users to search
    @GetMapping("/search")
    public ResponseEntity<Page<BookSummaryDTO>> searchBooks(@RequestParam String query, Pageable pageable) {
        return ResponseEntity.ok(bookService.searchBooks(query, pageable));
    }

    // Protected: For Admin users only
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BookDetailsDTO> createBook(@RequestBody BookDetailsDTO bookDetailsDTO) {
        return new ResponseEntity<>(bookService.createBook(bookDetailsDTO), HttpStatus.CREATED);
    }

    // Protected: For Admin users only
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BookDetailsDTO> updateBook(@PathVariable Long id, @RequestBody BookDetailsDTO bookDetailsDTO) {
        return ResponseEntity.ok(bookService.updateBook(id, bookDetailsDTO));
    }

    // Protected: For Admin users only
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
}
