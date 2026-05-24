package com.example.bookapplication.Controller;

import com.example.bookapplication.Entity.Book;
import com.example.bookapplication.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/book/v1")
public class BookController {

   public final BookService bookService;
   @Autowired
   public BookController(BookService bookService){
       this.bookService=bookService;
   }
   @PostMapping("/addbook")
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
      Book savedbook=  bookService.addBook(book);
      return ResponseEntity.ok(savedbook);
    }

    @RequestMapping("/getBook/{bookName}")
    public ResponseEntity<Book>  getBookByName(@PathVariable("bookName") String name){
       Book bookbyname =bookService.getBookByName(name);
       return ResponseEntity.ok(bookbyname);

    }

    @PutMapping("/updatebook")
    public ResponseEntity<Book> updateBook(@RequestBody Book book) {
        Book updatedbook=  bookService.updateBook(book);
        return ResponseEntity.ok(updatedbook);
    }

    @DeleteMapping("/deletebook/{id}")
    public ResponseEntity<Book>  deleteBook(@PathVariable("id") Integer id){
        bookService.deleteBook(id);
        return ResponseEntity.ok().build();

    }

}


