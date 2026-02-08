package View;

import javax.swing.*;
import java.awt.*;
import Controller.Controller;
import Model.GraduationResult;
import Model.Student;

public class EvaluationView extends JFrame{
    Controller controller;
    int studentId;
    StudentView parentView;

    public EvaluationView(Controller controller, int studentId, StudentView parentView) {
        this.controller = controller;
        this.studentId = studentId;
        this.parentView = parentView;

        setTitle("Evaluate Student");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // ตรวจสอบและแสดงผลการประเมิน
        Student student = controller.getStudentById(studentId);
        boolean creditPassed = controller.isCreditPassed(studentId);
        boolean projectPassed = controller.isProjectPassed(studentId);
        boolean canGraduate = controller.canGraduate(studentId);

        JLabel nameLabel = new JLabel(
            "Student: " + student.getFName() + " " + student.getLName()
        );
        JLabel creditLabel = new JLabel(
            "Credits = " + (creditPassed ? "Passed" : " Not Passed")
        );
        JLabel projectLabel = new JLabel(
            "Project = " + (projectPassed ? "Passed" : " Not Passed")
        );
        JLabel resultLabel = new JLabel(
            "Result = " + (canGraduate ? "Able to graduate" : "Not yet able to graduate")
        );
       
        JButton evaluateButton = new JButton("Confirm Evaluation");
        JButton backButton = new JButton("Back");

        evaluateButton.addActionListener(e -> {
            GraduationResult result = controller.evaluateStudent(studentId);
            new ResultView(result, parentView);
            dispose();
        });

        backButton.addActionListener(e -> {
            parentView.setVisible(true);
            dispose();
        });

        JPanel panel = new JPanel(new GridLayout(6, 1, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(nameLabel);
        panel.add(creditLabel);
        panel.add(projectLabel);
        panel.add(resultLabel);
        panel.add(evaluateButton);
        panel.add(backButton);

        add(panel);
        setVisible(true);
    }
}
