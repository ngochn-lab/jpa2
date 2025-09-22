package com.cybersoft.jpap2.service;

import com.cybersoft.jpap2.entity.Book;
import com.cybersoft.jpap2.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public List<Book> search(String author, Double minPrice, Double maxPrice) {
        if (author != null && minPrice != null && maxPrice != null) {
            return bookRepository.findByAuthorIgnoreCaseAndPriceBetween(author, minPrice, maxPrice);
        } else if (author != null) {
            return bookRepository.findByAuthorIgnoreCase(author);
        } else if (minPrice != null && maxPrice != null) {
            return bookRepository.findByPriceBetween(minPrice, maxPrice);
        }
        return bookRepository.findAll();
    }
}
