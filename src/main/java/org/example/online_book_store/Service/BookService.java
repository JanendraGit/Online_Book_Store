package org.example.online_book_store.Service;

import lombok.RequiredArgsConstructor;
import org.example.online_book_store.DTO.BookDetailsDTO;
import org.example.online_book_store.DTO.BookSummaryDTO;
import org.example.online_book_store.Exception.BookException;
import org.example.online_book_store.Mapper.BookMapper;
import org.example.online_book_store.Repository.BookRepository;
import org.example.online_book_store.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    // For Guests and Registered Users (Public)
    public Page<BookSummaryDTO> getAllBookSummaries(Pageable pageable) {
        return bookRepository.findAll(pageable).map(bookMapper::toSummaryDTO);
    }

    // For Guests (Public)
    public BookSummaryDTO getBookSummaryById(Long id) {
        return bookRepository.findById(id)
                .map(bookMapper::toSummaryDTO)
                .orElseThrow(() -> new BookException("Book not found with id: " + id));
    }

    // For Registered Users
    public BookDetailsDTO getBookDetailsById(Long id) {
        return bookRepository.findById(id)
                .map(bookMapper::toDetailsDTO)
                .orElseThrow(() -> new BookException("Book not found with id: " + id));
    }

    // For Guests and Registered Users (Public)
    public Page<BookSummaryDTO> searchBooks(String query, Pageable pageable) {
        return bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCaseOrCategoryContainingIgnoreCase(query, query, query, pageable)
                .map(bookMapper::toSummaryDTO);
    }

    // For Admin Users
    public BookDetailsDTO createBook(BookDetailsDTO bookDetailsDTO) {
        Book book = new Book();
        // map DTO to entity
        updateBookEntity(book, bookDetailsDTO);
        Book savedBook = bookRepository.save(book);
        return bookMapper.toDetailsDTO(savedBook);
    }

    // For Admin Users
    public BookDetailsDTO updateBook(Long id, BookDetailsDTO bookDetailsDTO) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookException("Book not found with id: " + id));
        updateBookEntity(book, bookDetailsDTO);
        Book updatedBook = bookRepository.save(book);
        return bookMapper.toDetailsDTO(updatedBook);
    }
    
    // For Admin Users
    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new BookException("Book not found with id: " + id);
        }
        bookRepository.deleteById(id);
    }

    private void updateBookEntity(Book book, BookDetailsDTO dto) {
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setCategory(dto.getCategory());
        book.setPrice(dto.getPrice());
        book.setDescription(dto.getDescription());
        book.setCoverImageUrl(dto.getCoverImageUrl());
        book.setStockQuantity(dto.getStockQuantity());
    }
}
