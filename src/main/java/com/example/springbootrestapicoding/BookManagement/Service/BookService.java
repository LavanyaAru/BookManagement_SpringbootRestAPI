package com.example.springbootrestapicoding.BookManagement.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.springbootrestapicoding.BookManagement.Model.Book;
import com.example.springbootrestapicoding.BookManagement.Repository.BookRepository;
import com.example.springbootrestapicoding.BookManagement.dto.BookDto;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class BookService {
			private final BookRepository repo;
			
			public BookService(BookRepository repo) {
				this.repo = repo;
			}
			
			public List<BookDto> findAll() {
				return repo.findAll().stream().map(this::toDto).collect(Collectors.toList());
			}
			
			public BookDto findById(Long id) {
				return toDto(repo.findById(id).orElseThrow(() -> new EntityNotFoundException("Book not found: " + id)));
			}
			
			
			public BookDto create(BookDto dto) {
				Book saved = repo.save(toEntity(dto));
				return toDto(saved);
			}
			
			public BookDto update(Long id, BookDto dto) {
				Book existing = repo.findById(id).orElseThrow(() -> new EntityNotFoundException("Book not found: " + id));
				existing.setTitle(dto.getTitle());
				existing.setAuthor(dto.getAuthor());
				existing.setYearPublished(dto.getYearPublished());
				return toDto(repo.save(existing));
			}
			
			public void delete(Long id) {
				if (!repo.existsById(id)) {
						throw new EntityNotFoundException("Book not found: " + id);
			}
				repo.deleteById(id);
			}
			
			private BookDto toDto(Book b) {
				return new BookDto(b.getId(), b.getTitle(), b.getAuthor(), b.getYearPublished());
			}
			
			private Book toEntity(BookDto dto) {
				return new Book(dto.getId(), dto.getTitle(), dto.getAuthor(), dto.getYearPublished());
			}
}
