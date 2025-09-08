package com.example.springbootrestapicoding.BookManagement.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.springbootrestapicoding.BookManagement.Service.BookService;
import com.example.springbootrestapicoding.BookManagement.dto.BookDto;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/books")
public class BookController {
			private final BookService service;
			
			public BookController(BookService service) {
			this.service = service;
			}

			@GetMapping
			public ResponseEntity<List<BookDto>> all() {
			return ResponseEntity.ok(service.findAll());
			}
			
			@GetMapping("/{id}")
			public ResponseEntity<BookDto> byId(@PathVariable Long id) {
			return ResponseEntity.ok(service.findById(id));
			}
			
			@PostMapping
			public ResponseEntity<BookDto> create(@Valid @RequestBody BookDto dto) {
			return new ResponseEntity<>(service.create(dto), HttpStatus.CREATED);
			}
			
			@PutMapping("/{id}")
			public ResponseEntity<BookDto> update(@PathVariable Long id, @Valid @RequestBody BookDto dto) {
			return ResponseEntity.ok(service.update(id, dto));
			}
			
			@DeleteMapping("/{id}")
			@ResponseStatus(HttpStatus.NO_CONTENT)
			public void delete(@PathVariable Long id) {
			service.delete(id);
			}
}
