package com.dr.devj.controllers;

import com.dr.devj.models.Journal;
import com.dr.devj.services.JournalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;


@RestController
@RequestMapping("/api/journal")

public class JournalController {
    private final JournalService weeklyJournalService;

    @Autowired
    public JournalController(JournalService weeklyJournalService) {
        this.weeklyJournalService = weeklyJournalService;
    }

//    @GetMapping("/{userId}/entry")
//    public ResponseEntity<Journal.JournalEntry> getJournalEntryByDate(
//            @PathVariable String userId,
//            @RequestParam String date) {
//        LocalDate entryDate = LocalDate.parse(date);
//         Optional<Journal.JournalEntry> entry = Optional.ofNullable(weeklyJournalService.getEntryByDate(userId, entryDate));
//        if (entry.isPresent()) {
//            return ResponseEntity.ok(entry.get());
//        } else {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND)
//                    .body(new Journal.JournalEntry("No entry found for the specified date", entryDate));
//        }
//    }

    @PatchMapping("/{userId}/add-entry")
    public Journal.JournalEntry addJournalEntry(
            @PathVariable String userId,
            @RequestParam String content,
            @RequestParam String title,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dateTime)
            {
        return weeklyJournalService.addJournalEntry(userId, content, dateTime, title);
    }

    @PatchMapping("/{userId}/{entryId}/edit-entry")
    public Journal.JournalEntry editEntryContent(
            @PathVariable String userId,
            @PathVariable String entryId,
            @RequestParam String content,
            @RequestParam String title) {
        return weeklyJournalService.editEntryContent(userId, entryId, content, title);
    }

    @DeleteMapping("/{userId}/{entryId}/delete-entry")
    public void deleteEntry(
            @PathVariable String userId,
            @PathVariable String entryId) {
        weeklyJournalService.deleteEntry(userId, entryId);
    }

    @GetMapping("/{userId}")
    public Journal getJournal(
            @PathVariable String userId
    ) {
       return  weeklyJournalService.getUserJournal(userId);
    }

}
