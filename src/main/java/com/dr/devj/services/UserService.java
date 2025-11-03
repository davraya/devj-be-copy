package com.dr.devj.services;

import com.dr.devj.models.User;
import com.dr.devj.models.Goal;
import com.dr.devj.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository; // Used for personalized queries

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String getNameById(String id) {
        return userRepository.findNameById(id)
                .orElseThrow(() -> new RuntimeException("User not found with the given criteria."));
    }


//    // Add a new weekly goal to a user
//    public Goal addWeeklyGoal(String userId, Goal weeklyGoal) {
//        Optional<User> optionalUser = userRepository.findById(userId);
//        if (optionalUser.isPresent()) {
//            User user = optionalUser.get();
//            user.addWeeklyGoal(weeklyGoal);
//            userRepository.save(user);
//            return weeklyGoal;
//        }
//        throw new RuntimeException("User not found");
//    }

    // Adjust the goal by incrementing or decrementing based on the amount provided
//    public AdjustedGoalResponse adjustGoal(String userId, String weeklyGoalId, String goalType, int amount) {
//        Optional<User> optionalUser = userRepository.findById(userId);
//        if (optionalUser.isEmpty()) {
//            throw new RuntimeException("User not found");
//        }
//
//        User user = optionalUser.get();
//        Optional<Goal> weeklyGoal = user.getWeeklyGoals().stream()
//                .filter(goal -> goal.getId().equals(weeklyGoalId))
//                .findFirst();
//
//        if (weeklyGoal.isEmpty()) {
//            throw new RuntimeException("Weekly goal not found");
//        }
//
//        adjustGoalValue(weeklyGoal.get(), goalType, amount);
//        userRepository.save(user);
//        Goal.GoalMetric goalMetric = weeklyGoal.get().getGoalMetricByType(goalType);
//
//        return new AdjustedGoalResponse(true, "Goal adjusted successfully", goalMetric.getGoal());
//    }

    // Helper method to adjust a specific goal value
//    private void adjustGoalValue(Goal goal, String goalType, int amount) {
//        switch (goalType) {
//            case "informationalInterviews":
//                goal.getInformationalInterviews().setGoal(
//                        goal.getInformationalInterviews().getGoal() + amount);
//                break;
//            case "attemptedContacts":
//                goal.getAttemptedContacts().setGoal(
//                        goal.getAttemptedContacts().getGoal() + amount);
//                break;
//            case "jobApplications":
//                goal.getJobApplications().setGoal(
//                        goal.getJobApplications().getGoal() + amount);
//                break;
//            case "hoursSpentDeveloping":
//                goal.getHoursSpentDeveloping().setGoal(
//                        goal.getHoursSpentDeveloping().getGoal() + amount);
//                break;
//            case "hoursSpentPracticing":
//                goal.getHoursSpentPracticing().setGoal(
//                        goal.getHoursSpentPracticing().getGoal() + amount);
//                break;
//            default:
//                throw new RuntimeException("Invalid goal type");
//        }
//    }

//    // Adjust the goal by incrementing or decrementing based on the amount provided
//    public AdjustedGoalResponse adjustActual(String userId, String weeklyGoalId, String goalType, int amount) {
//        Optional<User> optionalUser = userRepository.findById(userId);
//        if (optionalUser.isEmpty()) {
//            throw new RuntimeException("User not found");
//        }
//
//        User user = optionalUser.get();
//        Optional<Goal> weeklyGoal = user.getWeeklyGoals().stream()
//                .filter(goal -> goal.getId().equals(weeklyGoalId))
//                .findFirst();
//
//        if (weeklyGoal.isEmpty()) {
//            throw new RuntimeException("Weekly goal not found");
//        }
//
//        adjustActualValue(weeklyGoal.get(), goalType, amount);
//        userRepository.save(user);
//
//        Goal.GoalMetric goalMetric = weeklyGoal.get().getGoalMetricByType(goalType);
//
//        return new AdjustedGoalResponse(true, "Actual adjusted successfully", goalMetric.getActual());
//    }

    // Helper method to adjust a specific goal value
//    private void adjustActualValue(Goal goal, String goalType, int amount) {
//        switch (goalType) {
//            case "informationalInterviews":
//                goal.getInformationalInterviews().setActual(
//                        goal.getInformationalInterviews().getActual() + amount);
//                break;
//            case "attemptedContacts":
//                goal.getAttemptedContacts().setActual(
//                        goal.getAttemptedContacts().getActual() + amount);
//                break;
//            case "jobApplications":
//                goal.getJobApplications().setActual(
//                        goal.getJobApplications().getActual() + amount);
//                break;
//            case "hoursSpentDeveloping":
//                goal.getHoursSpentDeveloping().setActual(
//                        goal.getHoursSpentDeveloping().getActual() + amount);
//                break;
//            case "hoursSpentPracticing":
//                goal.getHoursSpentPracticing().setActual(
//                        goal.getHoursSpentPracticing().getActual() + amount);
//                break;
//            default:
//                throw new RuntimeException("Invalid goal type");
//        }
//    }

    // Save or update user
    public User saveUser(User user) {
        return userRepository.save(user);
    }
}
