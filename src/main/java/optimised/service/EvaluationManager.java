package optimised.service;

import optimised.domain.Reviewer;
import optimised.repository.SubmissionRepository;
import shared.Counter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EvaluationManager {

    private final SubmissionRepository submissionRepository = new SubmissionRepository();

    private final List<Double> scoresList = new ArrayList<>();

    public String startEvaluation(List<Reviewer> assignedReviewers) {
        Counter.incrementMethodCount();
        System.out.println("\nEvaluationManager startEvaluation()");

        scoresList.clear();

        for(Reviewer reviewer: assignedReviewers) {
            System.out.println(reviewer.name + " submitting score");
            submitScore(reviewer.score);
        }

        String confirmation = submissionRepository.saveScores(scoresList);
        System.out.println("Confirmation: " + confirmation);

        return evaluateSubmission();
    }

    public void submitScore(double score) {
        Counter.incrementMethodCount();
        System.out.println("EvaluationManager submitScore(" + score + ")");
        scoresList.add(score);
    }

    private String evaluateSubmission() {
        Counter.incrementMethodCount();
        System.out.println("\nEvaluationManager evaluateSubmission()");

        double average = scoresList.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);

        double min = Collections.min(scoresList);
        double max = Collections.max(scoresList);

        boolean consensus = (max - min) <= 3;

        if (average > 6 && consensus) {
            return "ACCEPTED";
        } else if (average < 4) {
            return "REJECTED";
        } else {
            return "REVISION";
        }
    }
}
