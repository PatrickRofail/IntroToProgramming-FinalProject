package org.example;
//Patrick Rofail 2676129

import lombok.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Getter
@Setter
@EqualsAndHashCode
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;

    public static int nextId = 1;

    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%02d", nextId++);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

    /**
     * Calculates the average score for the assignment across all non-null scores
     * @return the average score for the assignment across all non-null scores
     */
    public double calcAssignmentAvg() {
        if (scores == null || scores.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        int count = 0;

        for (Integer score : scores) {
            if (score != null) {
                sum += score;
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    /**
     * Generates random scores for all students in this assignment based on the tiered probability rule
     */
    public void generateRandomScore() {
        Random random = new Random();

        for (int i = 0; i < scores.size(); i++) {
            int tier = random.nextInt(11);
            int score;

            if (tier == 0) {
                score = random.nextInt(60);
            } else if (tier <= 2) {
                score = 60 + random.nextInt(10);
            } else if (tier <= 4) {
                score = 70 + random.nextInt(10);
            } else if (tier <= 8) {
                score = 80 + random.nextInt(10);
            } else {
                score = 90 + random.nextInt(10);
            }

            scores.set(i, score);
        }
    }

    @Override
    public String toString() {
        return String.format("Assignment [ID=%s, Name=%s, Weight=%.1f%%]", assignmentId, assignmentName, weight);
    }
}
