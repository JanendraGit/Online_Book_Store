package org.example.online_book_store.Service.Impl;

import org.example.online_book_store.DTO.Request.BookRequest;
import org.example.online_book_store.DTO.Response.BookResponse;
import org.example.online_book_store.Exception.BookException;
import org.example.online_book_store.Mapper.BookMapper;
import org.example.online_book_store.Repository.BookRepository;
import org.example.online_book_store.Service.BookService;
import org.example.online_book_store.model.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookImpl implements BookService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private BookMapper bookMapper;

    @Override
    public BookResponse createBook(BookRequest bookRequest) {
        Book book = new Book();
        book.setTitle(bookRequest.getTitle());
        book.setAuthor(bookRequest.getAuthor());
        book.setCategory(bookRequest.getCategory());
        book.setIsbn(bookRequest.getIsbn());
        book.setPrice(bookRequest.getPrice());
        book.setStock(bookRequest.getStock());
        book.setCoverUrl(bookRequest.getCoverUrl());
        book.setShortDescription(bookRequest.getShortDescription());
        book.setFullDescription(bookRequest.getFullDescription());
        book.setPreviewUrl(bookRequest.getPreviewUrl());

        Book savedBook = bookRepository.save(book);
        return bookMapper.toResponse(savedBook);
    }

    @Override
    public BookResponse getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookException("Book not found with id: " + id));
        return bookMapper.toResponse(book);
    }

    @Override
    public List<BookResponse> getAllBooks() {
        return bookRepository.findAll().stream()
                .map(bookMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<BookResponse> getBooksByCategory(String category) {
        return bookRepository.findByCategory(category).stream()
                .map(bookMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<BookResponse> searchBooks(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title).stream()
                .map(bookMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public BookResponse updateBook(Long id, BookRequest bookRequest) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookException("Book not found with id: " + id));

        book.setTitle(bookRequest.getTitle());
        book.setAuthor(bookRequest.getAuthor());
        book.setCategory(bookRequest.getCategory());
        book.setIsbn(bookRequest.getIsbn());
        book.setPrice(bookRequest.getPrice());
        book.setStock(bookRequest.getStock());
        book.setCoverUrl(bookRequest.getCoverUrl());
        book.setShortDescription(bookRequest.getShortDescription());
        book.setFullDescription(bookRequest.getFullDescription());
        book.setPreviewUrl(bookRequest.getPreviewUrl());

        Book updatedBook = bookRepository.save(book);
        return bookMapper.toResponse(updatedBook);
    }

    @Override
    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new BookException("Book not found with id: " + id);
        }
        bookRepository.deleteById(id);
    }
}
