package com.veera.library.service;

import com.veera.library.exception.BookNotFoundException;
import com.veera.library.model.Book;
import com.veera.library.model.BookStatus;
import com.veera.library.repository.BookRepository;
import com.veera.library.util.FileUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDate;
import java.util.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

@Service
public class BookService {

    @Autowired
    private BookRepository repo;

    private Map<Long, String> issuedBooks = new HashMap<>();

    public List<Book> getAllBooks() {
        return repo.findAll();
    }
    
    public Page<Book> getBooks(int page, int size) {
        return repo.findAll(PageRequest.of(page, size));
    }

    public Book addBook(Book book) {
        book.setStatus(BookStatus.AVAILABLE);
        return repo.save(book);
    }

    public synchronized Book issueBook(Long id) throws BookNotFoundException {
        Book book = repo.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found"));

        if (book.getStatus() == BookStatus.ISSUED) {
            throw new BookNotFoundException("Book already issued");
        }

        book.setStatus(BookStatus.ISSUED);
        book.setIssueDate(LocalDate.now());
        book.setReturnDate(LocalDate.now().plusDays(7));

        issuedBooks.put(id, "Issued");

        return repo.save(book);
    }

    public Book returnBook(Long id) throws BookNotFoundException {
        Book book = repo.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found"));

        book.setStatus(BookStatus.AVAILABLE);
        book.setIssueDate(null);
        book.setReturnDate(null);

        issuedBooks.remove(id);

        return repo.save(book);
    }

    public List<Book> searchBooks(String keyword) {
        return repo.findByTitleContaining(keyword);
    }

    public void saveToFile() throws IOException {
        FileUtil.saveBooks(repo.findAll());
    }

    public List<String> loadFromFile() throws IOException {
        return FileUtil.loadBooks();
    }
}