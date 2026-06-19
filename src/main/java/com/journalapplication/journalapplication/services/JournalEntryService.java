package com.journalapplication.journalapplication.services;

import com.journalapplication.journalapplication.entity.JournalEntry;
import com.journalapplication.journalapplication.entity.User;
import com.journalapplication.journalapplication.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository repository;

    @Autowired
    private UserService userService;

    @Transactional
    public void saveEntry(JournalEntry entry, String userName) {
        User user = userService.findByUserName(userName);
        if (user == null) {
            throw new RuntimeException("User not found: " + userName);
        }
        entry.setDate(LocalDateTime.now());
        JournalEntry savedEntry = repository.save(entry);
        user.getJournalEntries().add(savedEntry);
        userService.saveUser(user);
    }

    public void saveEntry(JournalEntry entry) {

        repository.save(entry);
    }

    public List<JournalEntry> getAllEntries() {

        return repository.findAll();
    }

    public JournalEntry getEntryById(ObjectId id) {

        return repository.findById(id).orElse(null);
    }

    public void deleteEntry(ObjectId id) {

        repository.deleteById(id);
    }

    @Transactional
    public boolean deleteById(ObjectId id, String userName) {
        boolean removed = false;
        try {
            User user = userService.findByUserName(userName);
             removed = user.getJournalEntries().removeIf(x -> x.getId().equals(id));
            if (removed) {
                userService.saveUser(user);
                repository.deleteById(id);
            }
        } catch (Exception e) {
            System.out.println(e);
            throw new RuntimeException("An error occurred while deleting the entry", e);
        }
        return removed;
    }

        public Optional<JournalEntry> findById (ObjectId id){
            return repository.findById(id);
        }
}