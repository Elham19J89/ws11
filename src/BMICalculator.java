import javax.swing.*;
import java.awt.*;

public class BMICalculator {

    public static void main(String[] args) {
        JFrame frame = new JFrame("BMI Calculator");

        CardLayout cardLayout = new CardLayout();
        JPanel mainPanel = new JPanel(cardLayout);

        mainPanel.setBackground(Color.BLACK);

        Welcome welcomePanel = new Welcome(cardLayout , mainPanel);
        Bmi bmiPanel = new Bmi();

        mainPanel.add(welcomePanel, "welcome");
        mainPanel.add(bmiPanel, "bmi");

        cardLayout.show(mainPanel, "welcome");

        frame.add(mainPanel);
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

}