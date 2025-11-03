package com.dr.devj.services;

import com.dr.devj.models.Journal;
import com.dr.devj.models.User;
import com.dr.devj.models.Goal;
import com.dr.devj.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class GoalService {
    private final UserRepository userRepository; // Used for personalized queries

    @Autowired
    public GoalService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Goal.GoalMetric updateActual(String userId, String entryId, String metricId, int value){
        Optional<User> optionalUser = userRepository.findById(userId);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            Journal.JournalEntry optionalEntry = user.getWeeklyJournal().getEntries().stream()
                    .filter(entry -> entry.getId().equals(entryId))
                    .findFirst()
                    .orElse(null);
            if (optionalEntry != null) {
                Goal.GoalMetric metric = optionalEntry.getGoal().getMetricById(metricId);
                metric.setActual(value);
                userRepository.save(user);
                return metric;
            } else {
                throw new RuntimeException("Entry not found");
            }
        }
        throw new RuntimeException("User not found or other error");
    }

//
}
