package original;

import shared.Counter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EvaluationManager {

    private final Database database = Database.getInstance();
    private final NotificationService notificationService = new NotificationService();

    private final List<Double> scores = new ArrayList<>();
    private double average;
    private boolean consensus;

    public void startEvaluation(List<Reviewer> assignedReviewers) {
        Counter.incrementMethodCount();
        System.out.println("\nEvaluationManager startEvaluation()");

        for(Reviewer reviewer: assignedReviewers) {
            System.out.println(reviewer.name + " submitting score");
            submitScore(reviewer.score);
            database.saveScore(reviewer.score);
        }

        average = calculateAverage();
        consensus = checkConsensus();

        switch(applyRules()) {
            case "ACCEPTED": {
                notificationService.notifyAcceptance();
                break;
            }
            case "REJECTED": {
                notificationService.notifyRejection();
                break;
            }
            case "REVISION": {
                notificationService.notifyRevision();
                break;
            }
        }
    }

    public void submitScore(double score) {
        Counter.incrementMethodCount();
        System.out.println("EvaluationManager submitScore(" + score + ")");
        scores.add(score);
    }

    public Double calculateAverage() {
        Counter.incrementMethodCount();
        System.out.println("\nEvaluationManager calculateAverage()");

        average = scores.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);

        return average;
    }

    public boolean checkConsensus() {
        Counter.incrementMethodCount();
        System.out.println("EvaluationManager checkConsensus()");

        if (scores.isEmpty()) {
            return false;
        }

        double min = Collections.min(scores);
        double max = Collections.max(scores);

        return (max - min) <= 3;
    }

    private String applyRules() {
        Counter.incrementMethodCount();
        System.out.println("EvaluationManager applyRules()");

        if (average > 6 && consensus) {
            return "ACCEPTED";
        } else if (average < 4) {
            return "REJECTED";
        } else {
            return "REVISION";
        }
    }
}
