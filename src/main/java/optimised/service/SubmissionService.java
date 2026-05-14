package optimised.service;

import optimised.domain.Reviewer;
import optimised.repository.SubmissionRepository;
import shared.Counter;
import shared.Data;

import java.util.List;

public class SubmissionService {

    private final SubmissionRepository submissionRepository = new SubmissionRepository();
    private final ReviewerManager reviewerManager = new ReviewerManager();
    private final EvaluationManager evaluationManager = new EvaluationManager();
    private final NotificationService notificationService = new NotificationService();

    public void processSubmission(Data data) {
        Counter.incrementMethodCount();
        System.out.println("SubmissionService processSubmission(" + data.toString() + ")");

        String confirmation = submissionRepository.saveSubmission(data);
        System.out.println("Confirmation: " + confirmation);

        List<Reviewer> assignedReviewers = reviewerManager.assignEligibleReviewers();

        if (assignedReviewers == null || assignedReviewers.isEmpty()) {
            return;
        }

        String decision = evaluationManager.startEvaluation(assignedReviewers);

        notificationService.notify(decision);
    }
}
