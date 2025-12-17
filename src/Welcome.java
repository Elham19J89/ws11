import javax.swing.*;
import java.awt.*;

class Welcome extends JPanel {

    public Welcome(CardLayout cardLayout , JPanel mainPanel) {

        setLayout(new BorderLayout());
        setBackground(Color.GRAY);

        JLabel title = new JLabel("Welcome to BMI Calculator" , SwingConstants.CENTER);

        title.setFont(new Font("Arial" , Font.BOLD , 20));
        //title.setForeground(Color.WHITE);

        JButton startButton = new JButton("Start");

        startButton.setBackground(Color.DARK_GRAY);
        startButton.setForeground(Color.WHITE);
        startButton.setFocusPainted(false);

        startButton.addActionListener(e -> cardLayout.show(mainPanel , "bmi"));

        add(title , BorderLayout.CENTER);
        add(startButton , BorderLayout.SOUTH);

    }


}