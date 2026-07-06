package swing2.zad01;

import javax.swing.*;

public class MainForm {
    public JPanel mainPanel;
    private JScrollPane scrollPane;
    private JList<String> taskList;
    private JTextField nameField;
    private JLabel priorityLabel;
    private JSpinner prioritySpinner;
    private JButton addButton;
    private JLabel infoLabel;

    private DefaultListModel<String> listModel;

    public MainForm() {
        listModel = new DefaultListModel<>();
        taskList.setModel(listModel);

        // model spinnera: wartość domyślna 1, min 1, max 10, krok 1
        prioritySpinner.setModel(new SpinnerNumberModel(1, 1, 10, 1));

        // obsługa przycisku "Dodaj zadanie"
        addButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                infoLabel.setText("Podaj nazwę zadania!");
                return;
            }
            int priority = (int) prioritySpinner.getValue();
            listModel.addElement(name + " (priorytet: " + priority + ")");
            nameField.setText("");
            infoLabel.setText("Dodano zadanie");
        });

        // obsługa zaznaczenia elementu listy
        taskList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                String selected = taskList.getSelectedValue();
                if (selected != null) {
                    infoLabel.setText("Wybrano: " + selected);
                }
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Lista z priorytetem");
        frame.setContentPane(new MainForm().mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 350);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
