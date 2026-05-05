package com.veera.library.controller;

import com.veera.library.dto.BookDTO;
import com.veera.library.exception.BookNotFoundException;
import com.veera.library.mapper.Mapper;
import com.veera.library.model.Book;
import com.veera.library.service.BookService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService service;

    @GetMapping
    public List<BookDTO> getAll() {
        return service.getAllBooks()
                .stream()
                .map(Mapper::toDTO)
                .toList();
    }

    @GetMapping("/paged")
    public Page<Book> getPagedBooks(
            @RequestParam int page,
            @RequestParam int size) {
        return service.getBooks(page, size);
    }

    @PostMapping
    public BookDTO add(@Valid @RequestBody BookDTO dto) {
        Book book = Mapper.toEntity(dto);
        return Mapper.toDTO(service.addBook(book));
    }

    @PostMapping("/issue/{id}")
    public Book issue(@PathVariable Long id) throws BookNotFoundException {
        return service.issueBook(id);
    }

    @PostMapping("/return/{id}")
    public Book returnBook(@PathVariable Long id) throws BookNotFoundException {
        return service.returnBook(id);
    }

    @GetMapping("/search")
    public List<Book> search(@RequestParam String keyword) {
        return service.searchBooks(keyword);
    }

    @GetMapping("/save")
    public String saveFile() throws IOException {
        service.saveToFile();
        return "Saved to file";
    }

    @GetMapping("/load")
    public List<String> loadFile() throws IOException {
        return service.loadFromFile();
    }
}