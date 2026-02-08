package Model;

public class Student {
    int studentID;
    String FName, LName, Department, Faculty, Status;

    public Student(int studentID, String FName, String LName, String Department, String Faculty, String Status) {
        this.studentID = studentID;
        this.FName = FName;
        this.LName = LName;
        this.Department = Department;
        this.Faculty = Faculty;
        this.Status = Status;
    }

    public int getStudentID() {
        return studentID;
    }

    public String getFName() {
        return FName;
    }

    public String getLName() {
        return LName;
    }

    public String getDepartment() {
        return Department;
    }

    public String getFaculty() {
        return Faculty;
    }

    public String getStatus() {
        return Status;
    }
    
    public void setStatus(String Status) {
        this.Status = Status;
    }

}
