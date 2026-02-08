package Controller;
import Model.*;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class CSVLoader {
        public static List<Student> loadStudents(String path) {
        List<Student> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            br.readLine(); //skip header

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                int studentID = Integer.parseInt(data[0]);
                String firstName = data[1];
                String lastName = data[2];
                String department = data[3];
                String faculty = data[4];
                String status = data[5];

                list.add(new Student(
                        studentID,
                        firstName,
                        lastName,
                        department,
                        faculty,
                        status
                ));
            }
        } catch (Exception e) {
            System.out.println("Error loading students.csv");
            e.printStackTrace();
        }

        return list;
    }

    //Load Credits
    public static List<Credit> loadCredits(String path) {
        List<Credit> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            br.readLine();

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                int studentID = Integer.parseInt(data[0]);
                int totalCredits = Integer.parseInt(data[1]);

                list.add(new Credit(studentID, totalCredits));
            }
        } catch (Exception e) {
            System.out.println("Error loading credits.csv");
            e.printStackTrace();
        }

        return list;
    }

    //Load Projects
    public static List<Project> loadProjects(String path) {
        List<Project> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            br.readLine();

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                String projectId = data[0];
                int studentID = Integer.parseInt(data[1]);
                String status = data[2];

                list.add(new Project(projectId, studentID, status));
            }
        } catch (Exception e) {
            System.out.println("Error loading projects.csv");
            e.printStackTrace();
        }
        return list;
    }

    // Save Result
    public static void saveResult(String filename, GraduationResult result) {
    try (FileWriter fw = new FileWriter(filename, true);
         BufferedWriter bw = new BufferedWriter(fw);
         PrintWriter out = new PrintWriter(bw)) {

        out.println(
            result.getStudentID() + "," +
            result.getResult() + "," +
            result.getEvaluationDate()
        );

    } catch (IOException e) {
        System.out.println("Error saving results.csv");
        e.printStackTrace();
    }
}
}
