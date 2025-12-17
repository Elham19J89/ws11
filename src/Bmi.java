

import javax.swing.*;

import java.awt.*;

class Bmi extends JPanel {






    private JTextField heightField;
    private JTextField weightField;
    private JLabel resultLabel;
    private JLabel statusLabel;
    private JRadioButton male;
    private JRadioButton female;
    private JRadioButton child;
    private JRadioButton adult;



    public Bmi() {

        setLayout(new GridBagLayout());



        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10 , 10 , 10 , 10);



        //Height
        gbc.gridx = 0;
        gbc.gridy = 0;

        add(new JLabel("Height (cm):") , gbc);

        gbc.gridx = 1;
        heightField = new JTextField(5);
        add(heightField , gbc);



        //Weight
        gbc.gridx = 0;
        gbc.gridy = 1;

        add(new JLabel("Weight (kg):") , gbc);

        gbc.gridx = 1;
        weightField = new JTextField(5);
        add(weightField , gbc);



        //Gender
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JLabel("Gender:") , gbc);

        male = new JRadioButton("Male");
        female = new JRadioButton("Female");

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);

        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        genderPanel.add(male);
        genderPanel.add(female);

        gbc.gridx = 1;
        add(genderPanel , gbc);



        //Age
        gbc.gridx = 0;
        gbc.gridy = 3;
        add(new JLabel("Age group:") , gbc);

        child = new JRadioButton("Child");
        adult = new JRadioButton("Adult");

        ButtonGroup ageGroup = new ButtonGroup();
        ageGroup.add(child);
        ageGroup.add(adult);

        JPanel agePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        agePanel.add(child);
        agePanel.add(adult);

        gbc.gridx = 1;
        add(agePanel , gbc);



        //Button
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 3;

        JButton calculateButton = new JButton("Calculate BMI");
        add(calculateButton , gbc);



        //Result
        gbc.gridy = 5;

        resultLabel = new JLabel("");

        resultLabel.setFont(new Font("Arial" , Font.BOLD , 14));

        resultLabel.setForeground(Color.CYAN);

        add(resultLabel , gbc);


        // Status
        gbc.gridy = 6;

        statusLabel = new JLabel("");

        statusLabel.setForeground(Color.RED);

        add(statusLabel , gbc);

        calculateButton.addActionListener(e -> calculateBMI());


    }

    private void calculateBMI() {
        statusLabel.setText("");
        resultLabel.setText("");


        try{
            if(heightField.getText().trim().isEmpty() || weightField.getText().trim().isEmpty()){
                statusLabel.setText("Height and weight are required.");
                return;
            }

            if(!male.isSelected() && !female.isSelected()){
                statusLabel.setText("Please select gender.");
                return;
            }

            if(!child.isSelected() && !adult.isSelected()){
                statusLabel.setText("Please select age group.");
                return;
            }


            double heightCm = Double.parseDouble(heightField.getText());
            double weightKg = Double.parseDouble(weightField.getText());

            double heightM = heightCm / 100.0;
            double bmi = weightKg / (heightM * heightM);

            String status = BmiLogic.getStatus(
                    bmi,
                    male.isSelected(),
                    adult.isSelected()
            );

            resultLabel.setText(String.format("BMI = %.2f : %s", bmi, status));

            resultLabel.setForeground(Color.BLUE);

        }
        catch(NumberFormatException ex){
            statusLabel.setText("Please enter valid numbers.");
        }


    }





}