// Prepared: 17/12/2026
// Static policy applies to every user. The static block loads the policy before main operations.
public class Q9LoginSecurityManagement {
    static class LoginUser {
        private static final int MAX_ATTEMPTS;
        static {
            MAX_ATTEMPTS = 3;
            System.out.println("Security policy loaded: maximum attempts = " + MAX_ATTEMPTS);
        }
        private final String username;
        private final String password; // Demo only: real applications must hash passwords.
        private int failedAttempts = 0;
        private boolean locked = false;
        LoginUser(String username, String password) { this.username = username; this.password = password; }
        boolean login(String enteredPassword) {
            if (!isEligibleForLogin(this)) {
                System.out.println(username + " is locked; login denied."); return false;
            }
            if (password.equals(enteredPassword)) {
                failedAttempts = 0;
                System.out.println(username + " logged in successfully."); return true;
            }
            failedAttempts++;
            System.out.println("Incorrect password for " + username + ". Attempts: " + failedAttempts);
            if (failedAttempts >= MAX_ATTEMPTS) { locked = true; System.out.println(username + " account locked."); }
            return false;
        }
        static boolean isEligibleForLogin(LoginUser user) { return user != null && !user.locked && user.failedAttempts < MAX_ATTEMPTS; }
        void displayStatus() { System.out.println(username + " | failed attempts: " + failedAttempts + " | locked: " + locked); }
    }
    public static void main(String[] args) {
        LoginUser alice = new LoginUser("alice", "a123");
        LoginUser bob = new LoginUser("bob", "b123");
        LoginUser chitra = new LoginUser("chitra", "c123");
        alice.login("wrong"); alice.login("a123");
        bob.login("bad1"); bob.login("bad2"); bob.login("bad3"); bob.login("b123");
        chitra.login("c123");
        alice.displayStatus(); bob.displayStatus(); chitra.displayStatus();
    }
}
