package com.veera.library.mapper;

import com.veera.library.dto.BookDTO;
import com.veera.library.model.Book;

public class Mapper {

    public static BookDTO toDTO(Book b) {
        BookDTO dto = new BookDTO();
        dto.setId(b.getId());
        dto.setTitle(b.getTitle());
        dto.setAuthor(b.getAuthor());
        return dto;
    }

    public static Book toEntity(BookDTO dto) {
        Book b = new Book();
        b.setTitle(dto.getTitle());
        b.setAuthor(dto.getAuthor());
        return b;
    }
}