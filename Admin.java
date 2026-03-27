package library;

public class Admin extends User {

    public Admin(String userId, String name) {
        super(userId, name);
    }

    @Override
    public int getMaxBooksAllowed() {
        // Admins might have a higher limit
        return 10;
    }

    @Override
    public double getDailyFineRate() {
        // Admins might not pay fines
        return 0.0;
    }
}
