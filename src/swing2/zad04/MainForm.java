package swing2.zad04;

import javax.swing.*;

public class MainForm {
    public JPanel mainPanel;
    private JScrollPane scrollPane;
    private JList<String> taskList;
    private JTextField nameField;
    private JLabel priorityLabel;
    private JSpinner prioritySpinner;
    private JButton addButton;
    private JProgressBar progressBar;
    private JButton startButton;
    private JLabel infoLabel;

    private DefaultListModel<String> listModel;
    private Timer progressTimer;

    public MainForm() {
        listModel = new DefaultListModel<>();
        taskList.setModel(listModel);

        prioritySpinner.setModel(new SpinnerNumberModel(1, 1, 10, 1));

        // konfiguracja paska postępu
        progressBar.setMinimum(0);
        progressBar.setMaximum(100);
        progressBar.setValue(0);
        progressBar.setStringPainted(true); // wyświetla procent

        // dodawanie zadania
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

        // zaznaczenie elementu listy
        taskList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                String selected = taskList.getSelectedValue();
                if (selected != null) {
                    infoLabel.setText("Wybrano: " + selected);
                }
            }
        });

        // start symulacji procesu
        startButton.addActionListener(e -> {
            progressBar.setValue(0);
            startButton.setEnabled(false);
            infoLabel.setText("Trwa przetwarzanie danych...");

            progressTimer = new Timer(50, null);
            progressTimer.addActionListener(tick -> {
                int current = progressBar.getValue();
                if (current < 100) {
                    progressBar.setValue(current + 1);
                } else {
                    progressTimer.stop();
                    startButton.setEnabled(true);
                    infoLabel.setText("Proces zakończony");
                    JOptionPane.showMessageDialog(mainPanel,
                            "Operacja zakończona pomyślnie",
                            "Informacja",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            });
            progressTimer.start();
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Lista z priorytetem");
        frame.setContentPane(new MainForm().mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 450);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
