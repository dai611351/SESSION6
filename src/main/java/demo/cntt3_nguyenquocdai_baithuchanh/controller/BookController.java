package demo.cntt3_nguyenquocdai_baithuchanh.controller;

import demo.cntt3_nguyenquocdai_baithuchanh.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class BookController {

    private List<Book> bookList = new ArrayList<>();

    public BookController() {
        bookList.add(new Book(1, "Java Core", "Nguyen Van A", 250000));
        bookList.add(new Book(2, "Spring MVC", "Tran Van B", 350000));
        bookList.add(new Book(3, "Hibernate", "Le Van C", 400000));
        bookList.add(new Book(4, "Microservices", "Pham Van D", 280000));
    }

    // Danh sách
    @GetMapping("/books")
    public String list(Model model) {
        model.addAttribute("books", bookList);
        model.addAttribute("title", "Danh sách sách");
        return "books";
    }

    // Chi tiết
    @GetMapping("/books/{id}")
    public String detail(@PathVariable int id, Model model) {
        Book found = null;

        for (Book b : bookList) {
            if (b.getId() == id) {
                found = b;
                break;
            }
        }

        model.addAttribute("book", found);
        model.addAttribute("title", "Chi tiết sách");
        return "book-detail";
    }
}