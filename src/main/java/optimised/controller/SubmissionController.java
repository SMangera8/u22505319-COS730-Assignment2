package optimised.controller;

import optimised.service.SubmissionService;
import optimised.service.Validator;
import shared.Counter;
import shared.Data;

import static shared.Error.returnError;

public class SubmissionController {

    private final Validator validator = new Validator();
    private final SubmissionService submissionService = new SubmissionService();

    public void submit(Data data) {
        Counter.resetCounter();
        Counter.incrementMethodCount();
        System.out.println("SubmissionController submit(" + data.toString() + ")");

        if(!validator.validateFormat(data)) {
            returnError("Invalid Data");
            return;
        }

        submissionService.processSubmission(data);
    }
}