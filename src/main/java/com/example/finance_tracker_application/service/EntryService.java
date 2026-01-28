package com.example.finance_tracker_application.service;
import com.example.finance_tracker_application.dto.SummaryResponse;
import com.example.finance_tracker_application.entity.Entry;
import com.example.finance_tracker_application.exception.EntryNotFoundException;
import com.example.finance_tracker_application.repository.EntryRepository;
import org.springframework.stereotype.Service;
import com.example.finance_tracker_application.entity.EntryType;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.util.List;

@Service
public class EntryService {

    private final EntryRepository entryRepository;

    public EntryService(EntryRepository entryRepository) {
        this.entryRepository = entryRepository;
    }

    public Entry createEntry(Entry entry) {
        return entryRepository.save(entry);
    }

    public List<Entry> getAllEntries() {
        return entryRepository.findAll();
    }

    public Entry getEntryById(Long id) {
        return entryRepository.findById(id)
                .orElseThrow(() -> new EntryNotFoundException(id));
    }

    public Entry updateEntry(Long id, Entry updatedEntry) {
        Entry existing = getEntryById(id);

        existing.setAmount(updatedEntry.getAmount());
        existing.setType(updatedEntry.getType());
        existing.setCategory(updatedEntry.getCategory());
        existing.setDate(updatedEntry.getDate());
        existing.setDescription(updatedEntry.getDescription());

        return entryRepository.save(existing);
    }

    public void deleteEntry(Long id) {
        Entry existing = getEntryById(id);
        entryRepository.delete(existing);
    }

    public SummaryResponse getSummary() {
        BigDecimal totalIncome = entryRepository.getTotalIncome();
        BigDecimal totalExpense = entryRepository.getTotalExpense();

        return new SummaryResponse(totalIncome, totalExpense);
    }

    public List<Entry> getEntriesByType(EntryType type) {
        return entryRepository.findByType(type);
    }

    public List<Entry> getEntriesByCategory(String category) {
        return entryRepository.findByCategory(category);
    }

    public List<Entry> getEntriesByDateRange(LocalDate startDate, LocalDate endDate) {
        return entryRepository.findByDateBetween(startDate, endDate);
    }

}
