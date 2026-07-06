package swing.lab01;

import javax.swing.*;

public class MainForm {
    public JPanel mainPanel;
    private JLabel helloLable;
    private JButton clickMeButton;
    private JTextField nameTextField;
    private JCheckBox upperCaseCheckBox;
    private JComboBox languageComboBox;
    private JRadioButton studentRadioButton;
    private JRadioButton teacherRadioButton;

    public MainForm() {
        ButtonGroup group = new ButtonGroup();
        group.add(studentRadioButton);
        group.add(teacherRadioButton);

        clickMeButton.addActionListener(e -> {
            String name = nameTextField.getText();
            String lang = (String) languageComboBox.getSelectedItem();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(mainPanel, "Podaj imie");
                return;
            }
            String displayName = upperCaseCheckBox.isSelected() ? name.toUpperCase() : name;
            String greeting = "";
            if ("Polski".equals(lang))  greeting = "Witaj";
            if ("English".equals(lang)) greeting = "Hello";
            if ("Deutsch".equals(lang)) greeting = "Hallo";

            String role = "";
            if (studentRadioButton.isSelected())  role = " Powitanie studenta.";
            if (teacherRadioButton.isSelected())   role = " Powitanie prowadzacego.";

            JOptionPane.showMessageDialog(mainPanel, greeting + " " + displayName + role);
        });
    }

}
