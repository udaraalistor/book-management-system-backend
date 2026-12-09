package com.lolctech.book_manager.service;

import com.lolctech.book_manager.dto.BookDto;
import com.lolctech.book_manager.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookService{
    BookDto saveBook(BookDto bookDto);
    List<BookDto> getAllBooks();
    BookDto deleteBook(int id);
    BookDto updateBook(BookDto bookDto);
    BookDto getBookById(int id);
}
