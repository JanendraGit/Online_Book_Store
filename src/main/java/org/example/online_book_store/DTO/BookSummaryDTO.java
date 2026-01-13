package org.example.online_book_store.DTO;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class BookSummaryDTO {
    private Long id;
    private String title;
    private String author;
    private String category;
    private BigDecimal price;
    private String coverImageUrl;
}
