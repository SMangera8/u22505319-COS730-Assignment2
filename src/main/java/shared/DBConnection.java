package shared;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Random;

public class DBConnection {

    private static final String URL ="jdbc:h2:mem:db;DB_CLOSE_DELAY=-1";

    private static final String[] REVIEWER_NAMES = {
            "Avinash",
            "Singh",
            "Sara",
            "Mir",
            "Saeed",
            "Mangera",
            "John",
            "Doe"
    };

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, "user", "");
    }

    public static void init(long seed) {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()
        ) {

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS submissions (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    title VARCHAR(255),
                    content VARCHAR(255)
                )
            """);

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS reviewers (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    name VARCHAR(255),
                    score DOUBLE,
                    workload INT,
                    hasConflict BOOLEAN
                )
            """);

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS scores (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    score DOUBLE
                )
            """);

            stmt.execute("DELETE FROM reviewers");
            stmt.execute("DELETE FROM submissions");
            stmt.execute("DELETE FROM scores");

            generateReviewers(conn, seed);

        } catch (Exception e) {
            throw new RuntimeException(
                    "Database initialisation failed",
                    e
            );
        }
    }

    private static void generateReviewers(Connection conn, long seed)
            throws Exception {

        Random random = new Random(seed);

        String sql = """
            INSERT INTO reviewers (
                name,
                score,
                workload,
                hasConflict
            ) VALUES (?, ?, ?, ?)
        """;

        try (PreparedStatement stmt =
                     conn.prepareStatement(sql)) {

            for (String name : REVIEWER_NAMES) {

                double score = Math.round((1 + random.nextDouble() * 9) * 10.0) / 10.0;
                int workload = random.nextInt(10);
                boolean hasConflict = random.nextBoolean();

                stmt.setString(1, name);
                stmt.setDouble(2, score);
                stmt.setInt(3, workload);
                stmt.setBoolean(4, hasConflict);

                stmt.executeUpdate();
            }
        }
    }
}