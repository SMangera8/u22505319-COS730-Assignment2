package comparison;

import shared.Counter;
import shared.DBConnection;
import shared.Data;

import java.util.Random;

public class Comparison {

    private static final int RUNS = 100;

    public static void main(String[] args) {

        long totalOriginalTime = 0;
        long totalOriginalMethods = 0;
        long totalOriginalSql = 0;

        long totalOptimisedTime = 0;
        long totalOptimisedMethods = 0;
        long totalOptimisedSql = 0;

        Random random = new Random();

        Data data = new Data(
                "Valid Research Paper",
                "Content"
        );

        for (int i = 0; i < RUNS; i++) {

            int seed = random.nextInt();

            /*
             * ==================== ORIGINAL ====================
             */

            DBConnection.init(seed);

            long startOriginal = System.nanoTime();

            original.UI originalUI = new original.UI();
            originalUI.submitResearchOutput(data);

            long endOriginal = System.nanoTime();

            totalOriginalTime += (endOriginal - startOriginal);
            totalOriginalMethods += Counter.getMethodCount();
            totalOriginalSql += Counter.getSqlCount();

            /*
             * ==================== OPTIMISED ====================
             */

            DBConnection.init(seed);

            long startOptimised = System.nanoTime();

            optimised.boundary.UI optimisedUI = new optimised.boundary.UI();
            optimisedUI.submitResearchOutput(data);

            long endOptimised = System.nanoTime();

            totalOptimisedTime += (endOptimised - startOptimised);
            totalOptimisedMethods += Counter.getMethodCount();
            totalOptimisedSql += Counter.getSqlCount();
        }

        printComparisonTable(
                totalOriginalTime,
                totalOptimisedTime,
                totalOriginalMethods,
                totalOptimisedMethods,
                totalOriginalSql,
                totalOptimisedSql
        );
    }

    private static void printComparisonTable(
            long totalOriginalTime,
            long totalOptimisedTime,
            long totalOriginalMethods,
            long totalOptimisedMethods,
            long totalOriginalSql,
            long totalOptimisedSql
    ) {

        double averageOriginalTime = (totalOriginalTime / 1_000_000.0) / RUNS;
        double averageOptimisedTime = (totalOptimisedTime / 1_000_000.0) / RUNS;

        long averageOriginalMethods = totalOriginalMethods / RUNS;
        long averageOptimisedMethods = totalOptimisedMethods / RUNS;

        long averageOriginalSql = totalOriginalSql / RUNS;
        long averageOptimisedSql = totalOptimisedSql / RUNS;

        String integerRowFormat = "%-30s %-15d %-15d%n";

        String doubleRowFormat = "%-30s %-15.3f %-15.3f%n";

        System.out.println("\n==============================================================");
        System.out.printf("%-30s %-15s %-15s%n", "Metric", "ORIGINAL", "OPTIMISED");
        System.out.println("==============================================================");
        System.out.printf(integerRowFormat, "Runs", RUNS, RUNS);
        System.out.printf(integerRowFormat, "Total Method Calls", totalOriginalMethods, totalOptimisedMethods);
        System.out.printf(integerRowFormat, "Average Method Calls", averageOriginalMethods, averageOptimisedMethods);
        System.out.printf(integerRowFormat, "Total SQL Queries", totalOriginalSql, totalOptimisedSql);
        System.out.printf(integerRowFormat, "Average SQL Queries", averageOriginalSql, averageOptimisedSql);
        System.out.printf(doubleRowFormat, "Total Execution Time (ms)", totalOriginalTime / 1_000_000.0, totalOptimisedTime / 1_000_000.0);
        System.out.printf(doubleRowFormat, "Average Execution Time (ms)", averageOriginalTime, averageOptimisedTime);
        System.out.println("==============================================================");
    }
}