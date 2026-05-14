package original;

import shared.Counter;
import shared.Data;

import java.util.List;

import static shared.Error.returnError;

public class SubmissionController {

    private final Validator validator = new Validator();
    private final Database database = Database.getInstance();
    private final ReviewerManager reviewerManager = new ReviewerManager();
    private final EvaluationManager evaluationManager = new EvaluationManager();

    public void submit(Data data) {
        Counter.resetCounter();
        Counter.incrementMethodCount();
        System.out.println("SubmissionController submit(" + data.toString() + ")");

        if(!validator.validateFormat(data)) {
            returnError("Invalid Data");
            return;
        }

        String confirmation = database.saveSubmission(data);
        System.out.println("Confirmation: " + confirmation);

        List<Reviewer> filteredReviewers = reviewerManager.getAvailableReviewers();

        for (Reviewer reviewer : filteredReviewers) {
            reviewer.assignReview();
        }

        evaluationManager.startEvaluation(filteredReviewers);
    }
}