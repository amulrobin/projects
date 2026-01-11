package com.example.libraryManagementApi.Database;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.libraryManagementApi.Model.Member;

public interface Memberrepo extends JpaRepository<Member, Long>{
    Optional<Member> findByEmail(String email);
}
