package com.dr.devj.controllers;

import com.dr.devj.models.Goal;
import com.dr.devj.services.GoalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/goal")
public class GoalController {

    private final GoalService weeklyGoalService;

    @Autowired
    public GoalController(GoalService weeklyGoalService) {
        this.weeklyGoalService = weeklyGoalService;
    }

    @PatchMapping("/{userId}/{entryId}/updateActual")
    public Goal.GoalMetric updateActual(@PathVariable String userId,
                                              @PathVariable String entryId,
                                              @RequestParam String metricId,
                                              @RequestParam int value) {
        return weeklyGoalService.updateActual(userId, entryId, metricId, value);
    }

//    @GetMapping("/{userId}/most-recent")
//    public Goal getMostRecentWeeklyGoal(@PathVariable String userId) {
//        return weeklyGoalService.getMostRecentWeeklyGoal(userId);
//    }
//
//    // Decrement a specific actual for a weekly goal
//    @PatchMapping("/{userId}/{weeklyGoalId}/updateActual")
//    public AdjustedGoalResponse decrementActual(@PathVariable String userId,
//                                                @PathVariable String weeklyGoalId,
//                                                @RequestParam String goalType,
//                                                @RequestParam int amount) {
//        return weeklyGoalService.adjustActual(userId, weeklyGoalId, goalType, amount);
//    }
//
//    // Increment a specific goal for a weekly goal
//    @PatchMapping("/{userId}/{weeklyGoalId}/updateGoal")
//    public AdjustedGoalResponse incrementGoal(@PathVariable String userId,
//                                              @PathVariable String weeklyGoalId,
//                                              @RequestParam String goalType,
//                                              @RequestParam int amount) {
//        return weeklyGoalService.adjustGoal(userId, weeklyGoalId, goalType, amount);
//    }
}
