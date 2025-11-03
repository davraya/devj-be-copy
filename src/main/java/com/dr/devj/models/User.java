package com.dr.devj.models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.Collection;

@Document(collection = "users") // Ensure the collection name is correct
public class User {
    @Id
    private String id; // Maps to the MongoDB _id field
    private String name;
    private String email;
    private Journal journal = new Journal();
    private ArrayList<Interview> interviews = new ArrayList<>();


    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Journal getWeeklyJournal() { return journal; }

    public void setEmail(String email) {this.email = email;}

    public Collection<Interview> getInterviews() { return interviews; }
}
