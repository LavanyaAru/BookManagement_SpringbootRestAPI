package com.example.springbootrestapicoding.BookManagement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springbootrestapicoding.BookManagement.Model.Book;

public interface BookRepository extends JpaRepository<Book, Long>{

}
