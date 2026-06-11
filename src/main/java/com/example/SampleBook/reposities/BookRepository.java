package com.example.SampleBook.reposities;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SampleBook.controller.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

	List<Book> findByCategoryContainingOrTitleContaining(String category, String title);
	
}
