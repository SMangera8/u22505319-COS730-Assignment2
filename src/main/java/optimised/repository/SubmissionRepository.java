package optimised.repository;

import shared.Counter;
import shared.DBConnection;
import shared.Data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

public class SubmissionRepository {

    public String saveSubmission(Data data) {
        Counter.incrementMethodCount();
        System.out.println("SubmissionRepository saveSubmission(" + data.toString() + ")");

        try (Connection conn = DBConnection.getConnection()) {

            String sql = "INSERT INTO submissions (title, content) VALUES (?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, data.title());
            stmt.setString(2, data.content());

            stmt.executeUpdate();
            Counter.incrementSqlCount();

        } catch (Exception e) {
            return "Error while saving submission";
        }
        return "Submission saved successfully";
    }

    public String saveScores(List<Double> scoresList) {
        Counter.incrementMethodCount();
        System.out.println("SubmissionRepository saveScores(" + scoresList + ")");

        try (Connection conn = DBConnection.getConnection()) {

            String sql = "INSERT INTO scores (score) VALUES (?)";
            PreparedStatement stmt = conn.prepareStatement(sql);

            for (Double score : scoresList) {
                stmt.setDouble(1, score);
                stmt.addBatch();
            }

            stmt.executeBatch();
            Counter.incrementSqlCount();

        } catch (Exception e) {
            System.out.println("Error while saving score");
        }
        return "Scores saved successfully";
    }
}
