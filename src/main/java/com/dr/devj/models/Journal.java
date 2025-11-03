package com.dr.devj.models;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class Journal {

    @Id
    private String id;
    private ArrayList<JournalEntry> journalEntries;


    public Journal(){
        this.journalEntries = new ArrayList<JournalEntry>();
    }

    public JournalEntry addJournalEntry(JournalEntry journalEntry){

        this.journalEntries.add(journalEntry);
        return journalEntry;
    }

    public ArrayList<JournalEntry> getJournalEntries(){
        return this.journalEntries;
    }

    public String getId() { return this.id; }

    public void deleteEntry(String entryId) {
        this.journalEntries.removeIf(entry -> entry.getId().equals(entryId));
    }

    public ArrayList<JournalEntry> getEntries() {
        return journalEntries;
    }



    public static class JournalEntry {
        @Id
        private String id;
        private String content;
        private LocalDateTime date;
        private Goal goal;
        private String title;


        public JournalEntry(String content, LocalDateTime date, String title ) {
            this.id = UUID.randomUUID().toString(); // Generate a unique ID
            this.content = content;
            this.date = date;
            this.title = title;
            goal = new Goal();

        }

        public String getId() {
            return id;
        }

        public String getContent() {
            return content;
        }

        public LocalDateTime getDate() {
            return date;
        }

        public Goal getGoal() {
            return goal;
        }

        public String getTitle() { return title; }

        public JournalEntry setContent(String content) {
            this.content = content;
            return this;
        }

        public JournalEntry setTitle(String title) {
            this.title = title;
            return this;
        }

        public Goal.GoalMetric updateGoalMetricActual(String metricId, int value) {
            Goal.GoalMetric metric = goal.getMetricById(metricId);
            if (metric != null) {
                throw new RuntimeException("Metric not found");
            }
            metric.setActual(value);
            return metric;

        }



    }

}



