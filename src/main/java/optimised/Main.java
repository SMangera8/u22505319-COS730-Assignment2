package optimised;

import optimised.boundary.UI;
import shared.DBConnection;
import shared.Data;

public class Main {

    public static void main(String[] args) {

        DBConnection.init(2L);

        Data data = new Data(
                "Valid Research Paper",
                "Content"
        );

        UI ui = new UI();
        ui.submitResearchOutput(data);
    }
}