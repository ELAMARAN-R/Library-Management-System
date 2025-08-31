package com.example.library.service;

import java.util.List;

import com.example.library.entity.Book;

public interface BookService {
	Book saveBook(Book book);    
    List<Book> getAllBooks();     
    Book getBookById(Long id);    
    void deleteBook(Long id);
	Book updateBook(Long id, Book book);
	boolean existsById(Long id);
	void deleteById(Long id); 
}
