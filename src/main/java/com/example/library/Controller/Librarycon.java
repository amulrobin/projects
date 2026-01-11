package com.example.library.Controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.library.Model.Bookborrows;
import com.example.library.Model.Books;
import com.example.library.Model.Member;
import com.example.library.Service.Libraservice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;




@RestController
public class Librarycon {
    @Autowired
    private Libraservice libraservice;

    @GetMapping("/books/{id}")
    public List<Books> getBooks(){
        return libraservice.getAllBooks();
    }
    @PostMapping("/book")
    public ResponseEntity<Books> getBooks(@RequestBody Books books) {
        
        return new ResponseEntity<Books>(libraservice.addBooks(books),HttpStatus.CREATED);
    }
    
    @PostMapping("/Member")
    public ResponseEntity<Member> getMember(@RequestBody Member member) {
        
        return new ResponseEntity<Member>(libraservice.addMember(member),HttpStatus.CREATED);
    }
    
    @PostMapping("/borrow")
    public ResponseEntity<Bookborrows> bookborrow(@RequestParam Long bookId ,@RequestParam Long memberId) {
      
        
        return ResponseEntity.ok(libraservice.borrowBook(bookId, memberId));
    }
    @PostMapping("/return")
    public ResponseEntity<Bookborrows> retuenBookborrows(@RequestParam Long recordId) {
    
        
        return ResponseEntity.ok(libraservice.returnbook(recordId));
    }

    
    
    

}
