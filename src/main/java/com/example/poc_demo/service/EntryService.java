package com.example.poc_demo.service;

import com.example.poc_demo.model.Entry;
import com.example.poc_demo.repository.EntryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EntryService {

    private final EntryRepository entryRepository;

    public Entry createEntry(Entry entry) {
        // Generate unique UID for the entry if not provided
        if (entry.getUid() == null) {
            entry.setUid("entry-" + UUID.randomUUID().toString());
        }

        return entryRepository.save(entry);
    }

    public List<Entry> getEntriesByUserUid(String userUid) {
        return entryRepository.findByUserUid(userUid);
    }

    public List<Entry> getAllEntries() {
        return entryRepository.findAll();
    }

    public Optional<Entry> getEntryByUid(String uid) {
        return entryRepository.findByUid(uid);
    }

    public Entry updateEntry(String uid, Entry updatedEntry) {
        Optional<Entry> existingEntry = entryRepository.findByUid(uid);
        if (existingEntry.isPresent()) {
            Entry entry = existingEntry.get();
            entry.setNotes(updatedEntry.getNotes());
            entry.setIsActive(updatedEntry.getIsActive());
            return entryRepository.save(entry);
        }
        throw new RuntimeException("Entry not found with UID: " + uid);
    }

    public void deleteEntry(String uid) {
        Optional<Entry> entry = entryRepository.findByUid(uid);
        entry.ifPresent(entryRepository::delete);
    }
}
