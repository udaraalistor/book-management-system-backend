package com.lolctech.book_manager.service.impl;

import com.lolctech.book_manager.dto.BookDto;
import com.lolctech.book_manager.entity.Book;
import com.lolctech.book_manager.repo.BookRepo;
import com.lolctech.book_manager.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepo bookRepo;

    @Autowired
    public BookServiceImpl(BookRepo bookRepo) {
        this.bookRepo = bookRepo;
    }

    @Override
    public BookDto saveBook(BookDto bookDto) {
        Book save = bookRepo.save(new Book(bookDto.getId(), bookDto.getTitle(), bookDto.getDescription(), bookDto.getAuthor(), bookDto.getIsbn(), bookDto.getPrice()));
        return new BookDto(save.getId(), save.getTitle(), save.getDescription(), save.getAuthor(), save.getIsbn(), save.getPrice());
    }

    @Override
    public List<BookDto> getAllBooks() {
        List<Book> all = bookRepo.findAll();
        List<BookDto> bookDtos = new ArrayList<>();

        for (Book book : all) {
            bookDtos.add(new BookDto(book.getId(), book.getTitle(), book.getDescription(), book.getAuthor(), book.getIsbn(), book.getPrice()));
        }
        return bookDtos;
    }

    @Override
    public BookDto deleteBook(int id) {
        Optional<Book> byId = bookRepo.findById(id);

        if (byId.isPresent()) {
            bookRepo.deleteById(id);
            Book book = byId.get();
            return new BookDto(book.getId(), book.getTitle(), book.getDescription(), book.getAuthor(), book.getIsbn(), book.getPrice());
        }
        return null;
    }

    @Override
    public BookDto updateBook(BookDto bookDto) {
        Optional<Book> byId = bookRepo.findById(bookDto.getId());

        if (byId.isPresent()) {
            Book book = byId.get();
            book.setTitle(bookDto.getTitle());
            book.setAuthor(bookDto.getAuthor());
            book.setDescription(bookDto.getDescription());
            book.setIsbn(bookDto.getIsbn());
            book.setPrice(bookDto.getPrice());

            Book save = bookRepo.save(book);

            return new BookDto(save.getId(), save.getTitle(), save.getDescription(), save.getAuthor(), save.getIsbn(), save.getPrice());
        }
        return null;
    }

    @Override
    public BookDto getBookById(int id) {
        Optional<Book> byId = bookRepo.findById(id);

        if (byId.isPresent()) {
            Book book = byId.get();
            return new BookDto(book.getId(), book.getTitle(), book.getDescription(), book.getAuthor(), book.getIsbn(), book.getPrice());
        }
        return null;
    }
}
