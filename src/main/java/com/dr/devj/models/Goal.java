package com.dr.devj.models;

import org.springframework.data.annotation.Id;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Goal {

    private ArrayList<GoalMetric> metrics = new ArrayList<>(
        List.of(
            new GoalMetric("Informational Interviews", 5),
            new GoalMetric("Attempted Contacts", 50),
            new GoalMetric("Job Applications", 25),
            new GoalMetric("Hours Spent Developing", 20),
            new GoalMetric("Hours Spent Practicing", 5)
        )
    );

    // Constructor
    public Goal() {};

    public ArrayList<GoalMetric> getMetrics() {
        return metrics;
    }

    public Goal.GoalMetric getMetricById(String id) {
        return metrics.stream()
                .filter(metric -> metric.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Metric not found"));
    }


    // Getters and Setters
//    public LocalDate getWeekStartDate() {
//        return weekStartDate;
//    }
//
//    public void setWeekStartDate(LocalDate weekStartDate) {
//        this.weekStartDate = weekStartDate;
//    }
//
//    public GoalMetric getInformationalInterviews() {
//        return informationalInterviews;
//    }
//
//    public GoalMetric getAttemptedContacts() {
//        return attemptedContacts;
//    }
//
//    public GoalMetric getJobApplications() {
//        return jobApplications;
//    }
//
//    public GoalMetric getHoursSpentDeveloping() {
//        return hoursSpentDeveloping;
//    }
//
//    public GoalMetric getHoursSpentPracticing() {
//        return hoursSpentPracticing;
//    }

//    public GoalMetric getGoalMetricByType(String goalType) {
//        switch (goalType) {
//            case "informationalInterviews":
//                return informationalInterviews;
//            case "attemptedContacts":
//                return attemptedContacts;
//            case "jobApplications":
//                return jobApplications;
//            case "hoursSpentDeveloping":
//                return hoursSpentDeveloping;
//            case "hoursSpentPracticing":
//                return hoursSpentPracticing;
//            default:
//                throw new RuntimeException("Invalid goal type");
//        }
//    }


    // Nested class for holding goal and actual values
    public static class GoalMetric {
        private int goal;
        private int actual;
        private String id; // Optional: if you want to track individual metrics
        private String name;

        GoalMetric(String name, int goal) {
            this.id = UUID.randomUUID().toString(); // Generate a unique ID for the metric
            this.goal = goal;
            this.actual = 0;
            this.name = name;

        }

        // Getters and Setters

        public String getName() {
            return name;
        }
        public int getGoal() {
            return goal;
        }

        public void setGoal(int goal) {
            this.goal = goal;
        }

        public int getActual() {
            return actual;
        }

        public void setActual(int actual) {
            this.actual = actual;
        }

        public String getId() {
            return id;
        }
    }
}
