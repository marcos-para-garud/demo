package com.example.demo.controller;

import com.example.demo.dto.CreateJournalRequest;
import com.example.demo.entity.Journal;
import com.example.demo.service.JournalService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/journals")
public class JournalController {
    public final JournalService journalService;

    public JournalController(JournalService journalService) {
        this.journalService = journalService;
    }
    @PostMapping
    public Journal createJournal(@RequestBody CreateJournalRequest journalRequestDTO, Authentication authentication) {
       return journalService.createJournal(journalRequestDTO, authentication);
    }
    @GetMapping
    public List<Journal> getAllJournals(Authentication authentication) {
        return journalService.getAllJournals(authentication);
    }
    @GetMapping("/{id}")
    public Journal getJournalById(@PathVariable String id, Authentication authentication) {
        return journalService.getJournalById(id, authentication);
    }
    @PutMapping("/{id}")
    public Journal updateJournal(
            @PathVariable String id,
            @RequestBody CreateJournalRequest request,
            Authentication authentication
    ) {
        return journalService.updateJournal(authentication, id, request);
    }
    @DeleteMapping("/{id}")
    public void deleteJournal(Authentication authentication,
                              @PathVariable String id
    ) {
        journalService.deleteJournal(authentication, id);
    }
}
