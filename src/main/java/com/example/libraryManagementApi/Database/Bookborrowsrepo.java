package com.example.libraryManagementApi.Database;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.libraryManagementApi.Model.Bookborrows;

import java.util.List;


public interface Bookborrowsrepo extends JpaRepository<Bookborrows, Long> {
    Optional<Bookborrows> findByBorrowDate(String borrowDate);
}
