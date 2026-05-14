package original;

import shared.Counter;

import java.util.List;

public class ReviewerManager {
    private final Database database = Database.getInstance();

    public List<Reviewer> getAvailableReviewers() {
        Counter.incrementMethodCount();
        System.out.println("\nReviewerManager getAvailableReviewers()");
        List<Reviewer> reviewerList = database.fetchReviewers();

        List<Reviewer> filteredReviewers = filterConflicts(reviewerList);
        filteredReviewers = checkWorkload(filteredReviewers);

        return filteredReviewers;
    }

    private List<Reviewer> filterConflicts(List<Reviewer> reviewerList) {
        Counter.incrementMethodCount();
        System.out.println("ReviewerManager filterConflicts(reviewerList)");
        reviewerList.removeIf(r -> r.hasConflict);
        return reviewerList;
    }

    private List<Reviewer> checkWorkload(List<Reviewer> reviewerList) {
        Counter.incrementMethodCount();
        System.out.println("ReviewerManager checkWorkload(reviewerList)\n");
        reviewerList.removeIf(r -> r.workload > 5);
        return reviewerList;
    }
}
