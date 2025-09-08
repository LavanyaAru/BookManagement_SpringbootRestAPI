package com.example.springbootrestapicoding.BookManagement.Model;

import jakarta.persistence.*;
import jakarta.persistence.GenerationType;

@Entity
@Table(name = "books")
public class Book {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	//@NotBlank(message = "Title is required")
	@Column(nullable = false)
	private String title;
	
	//@NotBlank(message = "Author is required")
	@Column(nullable = false)
	private String author;
	
	//@NotNull(message = "Year published is required")
	@Column(name = "year_published", nullable = false)
	private Integer yearPublished;
	public Book() {
		super();
	}
	public Book(Long id, String title, String author, Integer yearPublished) {
		super();
		this.id = id;
		this.title = title;
		this.author = author;
		this.yearPublished = yearPublished;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public Integer getYearPublished() {
		return yearPublished;
	}
	public void setYearPublished(Integer yearPublished) {
		this.yearPublished = yearPublished;
	}
	
}
