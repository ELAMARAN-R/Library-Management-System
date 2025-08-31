package com.example.library.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.library.entity.Book;
import com.example.library.exception.BookNotFoundException;
import com.example.library.service.BookService;

import java.util.List;

@RestController  
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return bookService.saveBook(book);
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return bookService.getBookById(id);
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book book) {
        Book updatedBook = bookService.updateBook(id, book);
        if (updatedBook == null) {
            throw new BookNotFoundException("Book with id " + id + " not found!");
        }
        return updatedBook;
    }


    @DeleteMapping("/{id}")
    public String deleteBookById(@PathVariable Long id) {
        if (!bookService.existsById(id)) {
            throw new BookNotFoundException("Book with id " + id + " not found!");
        }
        bookService.deleteById(id);
        return "Book with id " + id + " deleted successfully!";
    }

}
