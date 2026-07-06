package swing2.lab03_table;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MainForm {
    public JPanel mainPanel;
    private JScrollPane scrollPane;
    private JTable table;
    private JPanel buttonPanel; 
    private JButton addButton;
    private JButton removeButton;
    private JLabel infoLabel;

    private DefaultTableModel tableModel;

    public MainForm() {
        tableModel = new DefaultTableModel();

        // nazwy kolumn
        tableModel.addColumn("Imię");
        tableModel.addColumn("Nazwisko");
        tableModel.addColumn("Wiek");

        // przykładowe dane
        tableModel.addRow(new Object[]{"Anna", "Kowalska", 20});
        tableModel.addRow(new Object[]{"Jan", "Nowak", 22});
        tableModel.addRow(new Object[]{"Piotr", "Wesołowski", 21});

        // powiązanie modelu z JTable
        table.setModel(tableModel);

        // obsługa przycisku "Dodaj wiersz"
        addButton.addActionListener(e -> {
            tableModel.addRow(new Object[]{"", "", 0});
        });

        // obsługa przycisku "Usuń wiersz"
        removeButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                tableModel.removeRow(selectedRow);
                infoLabel.setText("Usunięto wiersz");
            } else {
                infoLabel.setText("Nie wybrano wiersza");
            }
        });

        // obsługa zaznaczenia wiersza
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    Object name = table.getValueAt(row, 0);
                    Object surname = table.getValueAt(row, 1);
                    Object age = table.getValueAt(row, 2);
                    infoLabel.setText("Wybrano: " + name + " " + surname + ", wiek: " + age);
                }
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Tabela – przykład JTable");
        frame.setContentPane(new MainForm().mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 300);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
