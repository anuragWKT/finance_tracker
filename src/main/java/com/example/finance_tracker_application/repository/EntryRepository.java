package com.example.finance_tracker_application.repository;

import com.example.finance_tracker_application.entity.Entry;
import com.example.finance_tracker_application.entity.EntryType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface EntryRepository extends JpaRepository<Entry, Long> {

    List<Entry> findByType(EntryType type);

    List<Entry> findByCategory(String category);

    List<Entry> findByDateBetween(LocalDate startDate, LocalDate endDate);
}
