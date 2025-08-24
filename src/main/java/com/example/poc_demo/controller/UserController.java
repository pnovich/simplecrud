package com.example.poc_demo.controller;

import com.example.poc_demo.dto.EntryRequest;
import com.example.poc_demo.model.Entry;
import com.example.poc_demo.service.EntryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final EntryService entryService;

    @PostMapping("/entry")
    public ResponseEntity<Entry> registerEntry(@Valid @RequestBody EntryRequest entryRequest,
                                               @AuthenticationPrincipal UserDetails userDetails) {
        Entry entry = new Entry();
        entry.setNotes(entryRequest.getNotes());
        entry.setIsActive(entryRequest.getIsActive());
        entry.setUserUid(userDetails.getUsername()); // Use the authenticated user's UID

        Entry savedEntry = entryService.createEntry(entry);
        return ResponseEntity.ok(savedEntry);
    }

    @GetMapping("/entries")
    public ResponseEntity<List<Entry>> listOfEntries(@AuthenticationPrincipal UserDetails userDetails) {
        List<Entry> entries = entryService.getEntriesByUserUid(userDetails.getUsername());
        return ResponseEntity.ok(entries);
    }
}
