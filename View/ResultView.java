package View;

import Model.GraduationResult;

import javax.swing.*;
import java.awt.*;

public class ResultView extends JFrame {
    public ResultView(GraduationResult result, StudentView parentView) {
        setTitle("Evaluation Result");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel resultLabel = new JLabel(
                "Result: " + result.getResult(), SwingConstants.CENTER
        );
        JButton backButton = new JButton("Back to Student List");

        backButton.addActionListener(e -> {
            parentView.setVisible(true);
            dispose();
        });

        add(resultLabel, BorderLayout.CENTER);
        add(backButton, BorderLayout.SOUTH);

        setVisible(true);
    }
    
}
