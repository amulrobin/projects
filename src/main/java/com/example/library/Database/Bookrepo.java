package com.example.library.Database;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


import com.example.library.Model.Books;




public interface Bookrepo extends JpaRepository<Books, Long>{
    
}
