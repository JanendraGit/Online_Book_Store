package org.example.online_book_store.Mapper;

import org.example.online_book_store.DTO.BookDetailsDTO;
import org.example.online_book_store.DTO.BookSummaryDTO;
import org.example.online_book_store.model.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {

    public BookSummaryDTO toSummaryDTO(Book book) {
        if (book == null) return null;
        BookSummaryDTO dto = new BookSummaryDTO();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setCategory(book.getCategory());
        dto.setPrice(book.getPrice());
        dto.setCoverImageUrl(book.getCoverImageUrl());
        return dto;
    }

    public BookDetailsDTO toDetailsDTO(Book book) {
        if (book == null) return null;
        BookDetailsDTO dto = new BookDetailsDTO();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setCategory(book.getCategory());
        dto.setPrice(book.getPrice());
        dto.setDescription(book.getDescription());
        dto.setCoverImageUrl(book.getCoverImageUrl());
        dto.setStockQuantity(book.getStockQuantity());
        return dto;
    }
}
