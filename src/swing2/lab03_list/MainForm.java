package swing2.lab03_list;

import javax.swing.*;

public class MainForm {
    public JPanel mainPanel;
    private JScrollPane scrollPanel;
    private JList<String> taskList;
    private JPanel buttonPanel;
    private JButton addButton;
    private JButton removeButton;
    private JLabel infoLabel;

    private DefaultListModel<String> listModel;

    public MainForm() {
        listModel = new DefaultListModel<>();
        listModel.addElement("Zadanie 1");
        listModel.addElement("Zadanie 2");
        listModel.addElement("Zadanie 3");

        taskList.setModel(listModel);

        addButton.addActionListener(e -> {
            int nextNumber = listModel.getSize() + 1;
            listModel.addElement("Zadanie " + nextNumber);
        });

        removeButton.addActionListener(e -> {
            int selectedIndex = taskList.getSelectedIndex();
            if (selectedIndex >= 0) {
                listModel.remove(selectedIndex);
                infoLabel.setText("Usunięto element");
            }
        });

        taskList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                Object selected = taskList.getSelectedValue();
                if (selected != null) {
                    infoLabel.setText("Wybrano: " + selected);
                } else {
                    infoLabel.setText("Brak zaznaczenia");
                }
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Lista – przykład JList");
        frame.setContentPane(new MainForm().mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
