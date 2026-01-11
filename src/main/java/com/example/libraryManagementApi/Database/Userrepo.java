package com.example.libraryManagementApi.Database;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.libraryManagementApi.Model.Athuuser;


public interface Userrepo extends JpaRepository<Athuuser, Long> {
    
    Optional<Athuuser> findByEmail(String email);
}
