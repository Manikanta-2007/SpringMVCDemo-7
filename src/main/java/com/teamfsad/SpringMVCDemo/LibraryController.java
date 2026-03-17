package com.teamfsad.SpringMVCDemo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
public class LibraryController {

    private List<Book> books = new ArrayList<>();

    public LibraryController() {
        books.add(new Book(1, "Java Basics", "James Gosling"));
        books.add(new Book(2, "Spring Boot Guide", "Rod Johnson"));
        books.add(new Book(3, "React Essentials", "Jordan Walke"));
    }

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBookById(@PathVariable int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return new ResponseEntity<>(book, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>("Book not found", HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<?> addBook(@RequestBody Book newBook) {
        books.add(newBook);
        return new ResponseEntity<>("Book added successfully", HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateBook(@PathVariable int id, @RequestBody Book updatedBook) {
        for (Book book : books) {
            if (book.getId() == id) {
                book.setTitle(updatedBook.getTitle());
                book.setAuthor(updatedBook.getAuthor());
                return new ResponseEntity<>("Book updated successfully", HttpStatus.OK);
            }
        }
        return new ResponseEntity<>("Book not found", HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                books.remove(book);
                return new ResponseEntity<>("Book deleted successfully", HttpStatus.OK);
            }
        }
        return new ResponseEntity<>("Book not found", HttpStatus.NOT_FOUND);
    }
}