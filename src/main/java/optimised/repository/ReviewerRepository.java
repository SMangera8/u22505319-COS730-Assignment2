package optimised.repository;

import optimised.domain.Reviewer;
import shared.Counter;
import shared.DBConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ReviewerRepository {

    public List<Reviewer> fetchReviewers() {
        Counter.incrementMethodCount();
        System.out.println("ReviewerRepository fetchReviewers()");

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
}
