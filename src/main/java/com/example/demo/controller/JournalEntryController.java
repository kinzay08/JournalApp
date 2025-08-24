package com.example.demo.controller;

import com.example.demo.model.JournalEntry;
import com.example.demo.repository.JournalEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://127.0.0.1:5500")
@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    private final JournalEntryRepository journalEntryRepository;

    @Autowired
    public JournalEntryController(JournalEntryRepository journalEntryRepository) {
        this.journalEntryRepository = journalEntryRepository;
    }

    // Add entry tied to logged-in user
    @PostMapping("/add")
    public String add(@RequestBody JournalEntry journalEntry, Authentication authentication) {
        String email = authentication.getName(); // logged-in user's email
        journalEntry.setUserEmail(email);
        journalEntryRepository.save(journalEntry);
        return "Journal Entry added Successfully for user: " + email;
    }

    // Get all entries of logged-in user
    @GetMapping("/my-entries")
    public List<JournalEntry> getMyEntries(Authentication authentication) {
        String email = authentication.getName();
        return journalEntryRepository.findByUserEmail(email);
    }
}
