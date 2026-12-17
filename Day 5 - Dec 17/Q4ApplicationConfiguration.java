// Prepared: 17/12/2026
// A static initialization block runs once when this class is initialized.
public class Q4ApplicationConfiguration {
    private static final String APP_NAME;
    private static final String VERSION;
    private static final int MAX_USER_SESSIONS;
    static {
        APP_NAME = "CampusConnect";
        VERSION = "2.1";
        MAX_USER_SESSIONS = 500;
        System.out.println("Application configuration initialized.");
    }
    static void displayConfiguration() {
        System.out.println("Application: " + APP_NAME);
        System.out.println("Version: " + VERSION);
        System.out.println("Maximum user sessions: " + MAX_USER_SESSIONS);
    }
    static boolean supportsVersion(String requestedVersion) { return VERSION.equals(requestedVersion); }
    public static void main(String[] args) {
        displayConfiguration();
        System.out.println("Supports version 2.1? " + supportsVersion("2.1"));
        System.out.println("Supports version 3.0? " + supportsVersion("3.0"));
    }
}
