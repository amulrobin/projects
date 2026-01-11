package com.example.libraryManagementApi.Database;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.libraryManagementApi.Model.Books;




public interface Bookrepo extends JpaRepository<Books, Long>{
    
}
