package com.dr.devj.services;

import com.dr.devj.models.User;
import com.dr.devj.models.Journal;
import com.dr.devj.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class JournalService {

    private final UserRepository userRepository; // Used for personalized queries

    @Autowired
    public JournalService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Journal.JournalEntry getEntryByDate(String userId, LocalDate date){
        Optional<User> optionalUser = userRepository.findById(userId);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            return user.getWeeklyJournal().getJournalEntries().stream()
                    .filter(entry -> entry.getDate().equals(date))
                    .findFirst()
                    .orElse(null);
        }
        throw new RuntimeException("User not found or other error");
    }

    public Journal.JournalEntry addJournalEntry(String userId, String content, LocalDateTime date, String title) {
        Optional<User> optionalUser = userRepository.findById(userId);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            Journal.JournalEntry newEntry = new Journal.JournalEntry(content, date, title );
            user.getWeeklyJournal().addJournalEntry(newEntry);
            userRepository.save(user);
            return newEntry;
        }
        throw new RuntimeException("User not found or other error");
    }

    public Journal.JournalEntry editEntryContent(String userId, String entryId, String content, String title) {
        Optional<User> optionalUser = userRepository.findById(userId);
        Optional<Journal.JournalEntry> optionalEntry;
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            optionalEntry = user.getWeeklyJournal().getJournalEntries().stream()
                    .filter(entry -> entry.getId().equals(entryId))
                    .findFirst();
            if (optionalEntry.isPresent()) {
                Journal.JournalEntry entry = optionalEntry.get();
                entry.setContent(content);
                entry.setTitle(title);
                userRepository.save(user);
                return entry;
            }
        }

        throw new RuntimeException("User, Weekly Journal or Entry not found");
    }

    public Journal getUserJournal(String userId){
        Optional<User> optionalUser = userRepository.findById(userId);
        if (optionalUser.isPresent()){
            User user = optionalUser.get();
            return user.getWeeklyJournal();
        }
        throw new RuntimeException("User not found or other error");

    }

    public void deleteEntry(String userId, String entryId) {
        Optional<User> optionalUser = userRepository.findById(userId);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            Journal journal = user.getWeeklyJournal();

            if (journal != null) {
                boolean removed = journal.getJournalEntries()
                        .removeIf(entry -> entry.getId().equals(entryId));

                if (removed) {
                    userRepository.save(user);
                    return;
                } else {
                    throw new RuntimeException("Entry not found with ID: " + entryId);
                }
            } else {
                throw new RuntimeException("Weekly Journal not found for user");
            }
        }
        throw new RuntimeException("User not found with ID: " + userId);
    }

}



