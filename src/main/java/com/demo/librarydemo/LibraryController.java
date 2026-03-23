package com.demo.librarydemo;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class LibraryController {

    List<Book> list = new ArrayList<>();

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Library";
    }

    @GetMapping("/count")
    public int count() {
        return 10;
    }

    @GetMapping("/price")
    public double price() {
        return 200.5;
    }

    @GetMapping("/books")
    public List<String> books() {

        List<String> b = new ArrayList<>();

        b.add("Java");
        b.add("Spring");
        b.add("Python");

        return b;
    }

    @GetMapping("/books/{id}")
    public String bookId(@PathVariable int id) {
        return "Book id = " + id;
    }

    @GetMapping("/search")
    public String search(@RequestParam String title) {
        return "Searching " + title;
    }

    @GetMapping("/author/{name}")
    public String author(@PathVariable String name) {
        return "Author = " + name;
    }

    @PostMapping("/addbook")
    public String add(@RequestBody Book book) {
        list.add(book);
        return "Book added";
    }

    @GetMapping("/viewbooks")
    public List<Book> view() {
        return list;
    }
}