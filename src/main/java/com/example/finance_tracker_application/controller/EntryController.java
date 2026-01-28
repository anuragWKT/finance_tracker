package com.example.finance_tracker_application.controller;

import com.example.finance_tracker_application.entity.Entry;
import com.example.finance_tracker_application.service.EntryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.example.finance_tracker_application.dto.SummaryResponse;
import com.example.finance_tracker_application.entity.EntryType;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/entries")
public class EntryController {

    private final EntryService entryService;

    public EntryController(EntryService entryService) {
        this.entryService = entryService;
    }

    @PostMapping
    public Entry createEntry(@Valid @RequestBody Entry entry) {
        return entryService.createEntry(entry);
    }

    @GetMapping
    public List<Entry> getAllEntries() {
        return entryService.getAllEntries();
    }

    @GetMapping("/{id}")
    public Entry getEntryById(@PathVariable Long id) {
        return entryService.getEntryById(id);
    }

    @PutMapping("/{id}")
    public Entry updateEntry(
            @PathVariable Long id,
            @Valid @RequestBody Entry entry) {

        return entryService.updateEntry(id, entry);
    }

    @DeleteMapping("/{id}")
    public void deleteEntry(@PathVariable Long id) {
        entryService.deleteEntry(id);
    }

    @GetMapping("/summary")
    public SummaryResponse getSummary() {
        return entryService.getSummary();
    }

    @GetMapping("/type/{type}")
    public List<Entry> getEntriesByType(@PathVariable EntryType type) {
        return entryService.getEntriesByType(type);
    }

    @GetMapping("/category/{category}")
    public List<Entry> getEntriesByCategory(@PathVariable String category) {
        return entryService.getEntriesByCategory(category);
    }

    @GetMapping("/date-range")
    public List<Entry> getEntriesByDateRange(
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {

        return entryService.getEntriesByDateRange(startDate, endDate);
    }

}
