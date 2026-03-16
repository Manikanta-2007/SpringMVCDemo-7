package com.teamfsad.SpringMVCDemo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LibraryController {
    private List<String> books = new ArrayList<>();

    public LibraryController() {
        books.add("Java Basics");
        books.add("Spring Boot Guide");
        books.add("React Essentials");
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Library Management System";
    }

    @GetMapping("/books")
    public List<String> getBooks() {
        return books;
    }

    @GetMapping("/addBook")
    public String addBook(@RequestParam String title) {
        books.add(title);
        return "Book Added Successfully";
    }
}