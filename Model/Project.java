package Model;

public class Project {
    String projectID;
    int studentID;
    String Status;

    public Project(String projectID, int studentID, String Status) {
        this.projectID = projectID;
        this.studentID = studentID;
        this.Status = Status;
    }   

    public String getProjectID() {
        return projectID;
    }

    public int getStudentID() {
        return studentID;
    }

    public String getStatus() {
        return Status;
    }

}
