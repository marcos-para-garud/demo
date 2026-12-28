package com.example.demo.service;

import com.example.demo.dto.CreateJournalRequest;
import com.example.demo.entity.Journal;
import com.example.demo.entity.User;
import com.example.demo.repository.JournalRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JournalService {
    private final JournalRepository journalRepository;
    private final UserRepository userRepository;

    public JournalService(JournalRepository journalRepository, UserRepository userRepository) {
        this.journalRepository = journalRepository;
        this.userRepository = userRepository;
    }

    public Journal createJournal(CreateJournalRequest journalRequestDTO, Authentication authentication) {
        String email = authentication.getName();
       // Optional<User> user = userRepository.findByEmail(email);
        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
        Journal journal = new Journal();
        journal.setTitle(journalRequestDTO.getTitle());
        journal.setContent(journalRequestDTO.getContent());
        journal.setUserId(user.getId());
       // journal.setUser(String.valueOf(user));
        return journalRepository.save(journal);
    }
    public List<Journal> getAllJournals(Authentication authentication) {
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
        String userId = user.getId();
        return journalRepository.findByUserId(userId);
    }
    public Journal getJournalById(String id , Authentication authentication) {
        String email = authentication.getName();
//        Journal journal = journalRepository.findById(id).orElseThrow(() ->
//                new RuntimeException("Journal not found"));
//        return journal;
//        Optional<User> user = Optional.of(userRepository.findByEmail(email).orElseThrow(
//                () -> new RuntimeException("user does not exist")));
//        String userId = user.get().getId();
//        return journalRepository.findByIdAndUserId(id, userId);
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String userId = user.getId();

        return journalRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new RuntimeException("Journal not found"));

    }
    public Journal updateJournal(Authentication authentication, String id, CreateJournalRequest updatedRequestJournal) {
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        String userId = user.getId();

        Journal journal = journalRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new RuntimeException("Journal not found"));
        journal.setTitle(updatedRequestJournal.getTitle());
        journal.setContent(updatedRequestJournal.getContent());
        journalRepository.save(journal);
        return journal;
    }
    public void deleteJournal(Authentication authentication, String id) {
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(()-> new RuntimeException("User not found"));
        Journal journal = journalRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new RuntimeException("Journal not found"));
        journalRepository.delete(journal);
    }
}
