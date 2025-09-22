package com.cybersoft.jpap2.repository;

import com.cybersoft.jpap2.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {
    List<Book> findByAuthorIgnoreCaseAndPriceBetween(String author, double min, double max);
    List<Book> findByAuthorIgnoreCase(String author);
    List<Book> findByPriceBetween(double min, double max);
}
