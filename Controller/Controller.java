package Controller;
import Model.*;
import java.time.LocalDate;
import java.util.List;

public class Controller {
    private List<Student> students;
    private List<Credit> credits;
    private List<Project> projects;
    private CreditEvaluation creditEvaluation;
    private ProjectEvaluation projectEvaluation;

    public Controller() {
        students = CSVLoader.loadStudents("students.csv");
        credits  = CSVLoader.loadCredits("credits.csv");
        projects = CSVLoader.loadProjects("projects.csv");

        creditEvaluation = new CreditEvaluation();
        projectEvaluation = new ProjectEvaluation();
    }

    // ส่งข้อมูลให้ View
    public List<Student> getAllStudents() {
        return students;
    }
    public Student getStudentById(int studentId) {
        return students.stream().filter(s -> s.getStudentID() == studentId).findFirst().orElse(null);
    }

    // ตรวจเงื่อนไข
    public boolean isCreditPassed(int studentId) {
        Credit credit = getCreditByStudentId(studentId);
        return credit != null && creditEvaluation.evaluate(credit.getTotalCredits());
    }
    public boolean isProjectPassed(int studentId) {
        Project project = getProjectByStudentId(studentId);
        return project != null && projectEvaluation.evaluate(project.getStatus());
    }
    public boolean canGraduate(int studentId) {
        return isCreditPassed(studentId) && isProjectPassed(studentId);
    }

    // ประเมินว่าพร้อมจบ?
    public GraduationResult evaluateStudent(int studentId) {
        Student student = getStudentById(studentId);
        Credit credit = getCreditByStudentId(studentId);
        Project project = getProjectByStudentId(studentId);

        if (student == null || credit == null || project == null) { return null;}

        boolean creditPassed = creditEvaluation.evaluate(credit.getTotalCredits());
        boolean projectPassed = projectEvaluation.evaluate(project.getStatus());
        boolean graduated = creditPassed && projectPassed;
        
        String resultText = graduated ? "Pass" : "Failed";
        if (graduated) {
            student.setStatus("graduated");
        }

        GraduationResult result = new GraduationResult(studentId, resultText, LocalDate.now());
        CSVLoader.saveResult("results.csv", result);
        return result;
    }

    // หาหน่วยกิตกับ project
    private Credit getCreditByStudentId(int studentId) {
        return credits.stream().filter(c -> c.getStudentID() == studentId).findFirst().orElse(null);
    }
    private Project getProjectByStudentId(int studentId) {
        return projects.stream().filter(p -> p.getStudentID() == studentId).findFirst().orElse(null);
    } 
}
