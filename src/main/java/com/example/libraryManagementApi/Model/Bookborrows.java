package com.example.libraryManagementApi.Model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Data
@Table(name = "borrow_records")
public class Bookborrows {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
@ManyToOne
@JoinColumn(name="book_id",referencedColumnName = "id")
private Books book;
@ManyToOne
@JoinColumn(name="member_id",referencedColumnName = "id")
private Member member;
private String borrowDate;
private String returnDate;
}
