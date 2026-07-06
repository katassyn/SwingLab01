package swing2.lab03_tabs;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MainForm {
    public JPanel mainPanel;
    private JTabbedPane tabbedPane;

    // Zakładka Lista
    private JPanel listPanel;
    private JScrollPane listScrollPane;
    private JList<String> taskList;
    private JPanel listButtonPanel;
    private JButton listAddButton;
    private JButton listRemoveButton;
    private JLabel listInfoLabel;

    // Zakładka Tabela
    private JPanel tablePanel;
    private JScrollPane tableScrollPane;
    private JTable table;
    private JPanel tableButtonPanel;
    private JButton tableAddButton;
    private JButton tableRemoveButton;
    private JLabel tableInfoLabel;

    private DefaultListModel<String> listModel;
    private DefaultTableModel tableModel;

    public MainForm() {
        // --- Lista ---
        listModel = new DefaultListModel<>();
        listModel.addElement("Zadanie 1");
        listModel.addElement("Zadanie 2");
        listModel.addElement("Zadanie 3");
        taskList.setModel(listModel);

        listAddButton.addActionListener(e -> {
            listModel.addElement("Zadanie " + (listModel.getSize() + 1));
        });

        listRemoveButton.addActionListener(e -> {
            int idx = taskList.getSelectedIndex();
            if (idx >= 0) {
                listModel.remove(idx);
                listInfoLabel.setText("Usunięto element");
            }
        });

        taskList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                Object selected = taskList.getSelectedValue();
                listInfoLabel.setText(selected != null ? "Wybrano: " + selected : "Brak zaznaczenia");
            }
        });

        // --- Tabela ---
        tableModel = new DefaultTableModel();
        tableModel.addColumn("Imię");
        tableModel.addColumn("Nazwisko");
        tableModel.addColumn("Wiek");
        tableModel.addRow(new Object[]{"Anna", "Kowalska", 20});
        tableModel.addRow(new Object[]{"Jan", "Nowak", 22});
        tableModel.addRow(new Object[]{"Piotr", "Wesołowski", 21});
        table.setModel(tableModel);

        tableAddButton.addActionListener(e -> {
            tableModel.addRow(new Object[]{"", "", 0});
        });

        tableRemoveButton.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                tableModel.removeRow(row);
                tableInfoLabel.setText("Usunięto wiersz");
            } else {
                tableInfoLabel.setText("Nie wybrano wiersza");
            }
        });

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    tableInfoLabel.setText("Wybrano: " + table.getValueAt(row, 0)
                            + " " + table.getValueAt(row, 1)
                            + ", wiek: " + table.getValueAt(row, 2));
                }
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Zakładki – przykład JTabbedPane");
        frame.setContentPane(new MainForm().mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 350);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
