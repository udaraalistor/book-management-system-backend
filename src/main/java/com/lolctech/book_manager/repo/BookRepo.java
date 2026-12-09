package com.lolctech.book_manager.repo;

import com.lolctech.book_manager.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepo extends JpaRepository<Book, Integer> {
}
