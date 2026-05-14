package original;

import shared.Counter;
import shared.DBConnection;
import shared.Data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class Database {

    private final static Database instance = new Database();

    public static Database getInstance() {
        return instance;
    }

    private Database() {
    }

    public String saveSubmission(Data data) {
        Counter.incrementMethodCount();
        System.out.println("Database saveSubmission(" + data.toString() + ")");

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

    public List<Reviewer> fetchReviewers() {
        Counter.incrementMethodCount();
        System.out.println("Database fetchReviewers()");

        List<Reviewer> reviewers = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM reviewers";
            ResultSet rs = conn.createStatement().executeQuery(sql);
            Counter.incrementSqlCount();

            while (rs.next()) {
                reviewers.add(new Reviewer(
                        rs.getString("name"),
                        rs.getDouble("score"),
                        rs.getInt("workload"),
                        rs.getBoolean("hasConflict")
                ));
            }

        } catch (Exception e) {
            System.out.println("Error while fetching reviewers");
        }

        return reviewers;
    }

    public void saveScore(double score) {
        Counter.incrementMethodCount();
        System.out.println("Database saveScore(" + score + ")");

        try (Connection conn = DBConnection.getConnection()) {

            String sql = "INSERT INTO scores (score) VALUES (?)";
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setDouble(1, score);

            stmt.executeUpdate();
            Counter.incrementSqlCount();

        } catch (Exception e) {
            System.out.println("Error while saving score");
        }
    }
}
