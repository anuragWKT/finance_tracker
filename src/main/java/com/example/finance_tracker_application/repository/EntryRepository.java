package com.example.finance_tracker_application.repository;

import com.example.finance_tracker_application.entity.Entry;
import com.example.finance_tracker_application.entity.EntryType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.math.BigDecimal;

import java.time.LocalDate;
import java.util.List;

public interface EntryRepository extends JpaRepository<Entry, Long> {

    List<Entry> findByType(EntryType type);

    List<Entry> findByCategory(String category);

    List<Entry> findByDateBetween(LocalDate startDate, LocalDate endDate);

    //for providing the summary of expenses/entries
    @Query("SELECT COALESCE(SUM(e.amount), 0) FROM Entry e WHERE e.type = 'INCOME'")
    BigDecimal getTotalIncome();

    @Query("SELECT COALESCE(SUM(e.amount), 0) FROM Entry e WHERE e.type = 'EXPENSE'")
    BigDecimal getTotalExpense();
}
