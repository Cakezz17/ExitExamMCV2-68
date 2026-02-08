package Model;

import java.time.LocalDate;

public class GraduationResult {
    int studentID;
    String result;
    LocalDate evaluationDate;

    public GraduationResult(int studentID, String result, LocalDate evaluationDate) {
        this.studentID = studentID;
        this.result = result;
        this.evaluationDate = evaluationDate;
    }

    public int getStudentID() {
        return studentID;
    }

    public String getResult() {
        return result;
    }

    public LocalDate getEvaluationDate() {
        return evaluationDate;
    }
}
