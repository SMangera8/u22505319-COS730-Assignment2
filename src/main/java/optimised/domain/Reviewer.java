package optimised.domain;

import shared.Counter;

public class Reviewer {
    public final String name;
    public final double score;
    public final int workload;
    public final boolean hasConflict;

    public Reviewer(String name, double score, int workload, boolean hasConflict) {
        this.name = name;
        this.score = score;
        this.workload = workload;
        this.hasConflict = hasConflict;
    }

    public void assignReview() {
        Counter.incrementMethodCount();
        System.out.println("Reviewer: " + name + " assignReview()");
    }
}
