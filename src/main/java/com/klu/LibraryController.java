package com.klu;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/library")
public class LibraryController {

    public List<Book> bookList = new ArrayList<>();
    public int nextId = 1;

    public LibraryController() {
        bookList.add(new Book(nextId++, "Spring Boot Basics", "Lando Norris", 30.0));
        bookList.add(new Book(nextId++, "Java Fundamentals", "James Gosling", 40.0));
        bookList.add(new Book(nextId++, "Microservices Guide", "Charles Leclerc", 50.0));
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Online Library !";
    }

    @GetMapping("/count")
    public int getBookCount() {
        return bookList.size();
    }

    @GetMapping("/price")
    public double getPrice() {
        return 800;
    }

    @GetMapping("/books")
    public List<Book> getBooks() {
        return bookList;
    }

    @GetMapping("/books/{id}")
    public Book getBookById(@PathVariable int id) {
        return bookList.stream().filter(book -> book.getId() == id).findFirst().orElseThrow(() -> new RuntimeException("Book not found"));
    }

    @GetMapping("/search")
    public List<Book> search(@RequestParam String title) {
        return bookList.stream().filter(book -> book.getTitle().equalsIgnoreCase(title)).toList();
    }

    @GetMapping("/author/{name}")
    public List<Book> getAuthor(@PathVariable String name) {
        return bookList.stream().filter(book -> book.getAuthor().equalsIgnoreCase(name)).toList();
    }

    @PostMapping("/addbook")
    public Book addBook(@RequestBody Book book) {
        book.setId(nextId++);
        bookList.add(book);
        return book;
    }

    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}


