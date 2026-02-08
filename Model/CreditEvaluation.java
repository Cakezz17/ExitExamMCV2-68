package Model;

public class CreditEvaluation {
    static final int REQUIRED_CREDITS = 135;
    
    public boolean evaluate(int totalCredits) {
        return totalCredits >= REQUIRED_CREDITS;
    }
}
