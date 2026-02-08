package View;

import Controller.Controller;
import Model.Student;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class StudentView extends JFrame{
    Controller controller;
    JTable table;
    JList<String> studentList;
    DefaultListModel<String> listModel;

    public StudentView(Controller controller) {
        this.controller = controller;

        setTitle("Student List");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        listModel = new DefaultListModel<>();
        studentList = new JList<>(listModel);

        loadStudents();

        JButton evaluateButton = new JButton("Evaluate");

        evaluateButton.addActionListener(e -> {
            int index = studentList.getSelectedIndex();
            if (index >= 0) {
                int studentId = controller.getAllStudents().get(index).getStudentID();
                new EvaluationView(controller, studentId, this);
                setVisible(false);
            }
        });
        add(new JScrollPane(studentList), BorderLayout.CENTER);
        add(evaluateButton, BorderLayout.SOUTH);
    }

    private void loadStudents() {
        List<Student> students = controller.getAllStudents();
        for (Student s : students) {
            listModel.addElement(
                    s.getStudentID() + " - " + s.getFName() + " " + s.getLName()
            );
        }
    }
}
 