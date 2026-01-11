package com.example.library.Database;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.library.Model.Athuuser;


public interface Userrepo extends JpaRepository<Athuuser, Long> {
    
    Optional<Athuuser> findByEmail(String email);
}
