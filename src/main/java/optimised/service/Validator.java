package optimised.service;

import shared.Counter;
import shared.Data;

public class Validator {

    public boolean validateFormat(Data data) {
        Counter.incrementMethodCount();
        System.out.println("\nValidator validateFormat(" + data.toString() + ")");

        return data.content() != null && !data.content().isEmpty();
    }
}
