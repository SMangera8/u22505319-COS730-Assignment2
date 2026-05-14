package optimised.boundary;

import optimised.controller.SubmissionController;
import shared.Data;

public class UI {

    private final SubmissionController submissionController = new SubmissionController();

    public void submitResearchOutput(Data data) {
        System.out.println("\nUI submitResearchOutput(" + data.toString() + ")");
        submissionController.submit(data);
    }
}