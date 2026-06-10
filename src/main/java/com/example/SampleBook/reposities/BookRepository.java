package com.example.SampleBook.reposities;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SampleBook.controller.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

}
