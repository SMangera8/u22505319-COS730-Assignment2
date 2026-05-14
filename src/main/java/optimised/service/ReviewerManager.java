package optimised.service;

import optimised.domain.Reviewer;
import optimised.repository.ReviewerRepository;
import shared.Counter;

import java.util.Collections;
import java.util.List;

import static shared.Error.returnError;

public class ReviewerManager {

    private final ReviewerRepository reviewerRepository = new ReviewerRepository();

    public List<Reviewer> assignEligibleReviewers() {
        Counter.incrementMethodCount();
        System.out.println("\nReviewerManager assignEligibleReviewers()");

        List<Reviewer> reviewerList = reviewerRepository.fetchReviewers();

        if(reviewerList.isEmpty()) {
            returnError("No available Reviewers");
            return Collections.emptyList();
        }

        filterEligibility(reviewerList);

        if (reviewerList.isEmpty()) {
            returnError("No eligible reviewers");
            return Collections.emptyList();
        }

        for (Reviewer reviewer : reviewerList) {
            reviewer.assignReview();
        }

        return reviewerList;
    }

    private void filterEligibility(List<Reviewer> reviewerList) {
        Counter.incrementMethodCount();
        System.out.println("ReviewerManager filterEligibility(reviewerList)");

        reviewerList.removeIf(r -> r.hasConflict);
        reviewerList.removeIf(r -> r.workload > 5);
    }
}
