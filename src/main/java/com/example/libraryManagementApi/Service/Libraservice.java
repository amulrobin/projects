package com.example.libraryManagementApi.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.libraryManagementApi.Database.Bookborrowsrepo;
import com.example.libraryManagementApi.Database.Bookrepo;
import com.example.libraryManagementApi.Database.Memberrepo;
import com.example.libraryManagementApi.Model.Bookborrows;
import com.example.libraryManagementApi.Model.Books;
import com.example.libraryManagementApi.Model.Member;
@Service
public class Libraservice {
    @Autowired
    private Memberrepo memberrepo;
    @Autowired
    private Bookrepo bookrepo;
    @Autowired
    private Bookborrowsrepo bookborrowsrepo;

    public List<Books> getAllBooks() {
        return bookrepo.findAll();
    }
    public Books addBooks(Books books) {
        return bookrepo.save(books);
    }

    public Member addMember(Member member){
        return memberrepo.save(member);
    }

 public Bookborrows borrowBook(Long bookId, Long memberId) { 
    Books book = bookrepo.findById(bookId) .orElseThrow(() -> new RuntimeException("Book not found")); 
    Member member = memberrepo.findById(memberId) .orElseThrow(() -> new RuntimeException("Member not found")); 
    if (!book.isAvailable()) { throw new RuntimeException("Book not available"); }
        book.setAvailable(false);
        bookrepo.save(book);

        Bookborrows record =new Bookborrows();
        record.setBook(book);
        record.setMember(member);
        record.setBorrowDate(java.time.LocalDate.now().toString());
        return bookborrowsrepo.save(record);
    }

            public Bookborrows returnbook(Long recordId) {
                Bookborrows record=bookborrowsrepo.findById(recordId)
                .orElseThrow(()->new RuntimeException("Borrow record not found"));

            

                Books book=record.getBook();
                book.setAvailable(true);
                bookrepo.save(book);
                return bookborrowsrepo.save(record);
            }
        

    }

