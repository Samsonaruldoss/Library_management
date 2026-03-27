package library;

public class Student extends User {
    
    public Student(String userId, String name) {
        super(userId, name);
    }

    @Override
    public int getMaxBooksAllowed() {
        // Students can borrow a limited number of books
        return 3;
    }

    @Override
    public double getDailyFineRate() {
        // Students pay a fixed fine per day of delay
        return 10.0;
    }
}
