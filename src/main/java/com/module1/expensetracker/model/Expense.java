package com.module1.expensetracker.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "expenses")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Short title like "Pizza", "Uber", "Electricity Bill"
    @Column(nullable = false)
    private String title;

    // Optional details
    private String description;

    // How much you spent
    @Column(nullable = false)
    private BigDecimal amount;

    // e.g. "Food", "Travel", "Rent"
    @Column(nullable = false)
    private String category;

    // When you spent it
    @Column(nullable = false)
    private LocalDate date;
}
