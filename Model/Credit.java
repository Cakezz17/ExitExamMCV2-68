package Model;

public class Credit {
    int studentID;
    int totalCredits;

    public Credit(int studentID, int totalCredits) {
        this.studentID = studentID;
        this.totalCredits = totalCredits;
    }

    public int getStudentID() {
        return studentID;
    }

    public int getTotalCredits() {
        return totalCredits;
    }
}
