package shared;

public class Counter {

    private static int sqlCount = 0;
    private static int methodCount = 0;

    public static void resetCounter() {
        methodCount = 0;
        sqlCount = 0;
    }

    public static void incrementMethodCount() {
        methodCount += 1;
    }

    public static int getMethodCount() {
        return methodCount;
    }

    public static void incrementSqlCount() {
        sqlCount += 1;
    }

    public static int getSqlCount() {
        return sqlCount;
    }
}
