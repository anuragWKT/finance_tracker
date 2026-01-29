package com.example.finance_tracker_application.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "entries")
public class Entry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   // @NotNull
    //@Positive
    @Column(nullable = false)
    private BigDecimal amount;

  //  @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EntryType type;

    @NotBlank
    @Column(nullable = false)
    private String category;

   // @NotNull
    @Column(nullable = false)
    private LocalDate date;

    private String description;
}
