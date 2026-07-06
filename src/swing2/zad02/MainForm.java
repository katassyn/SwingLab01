package swing2.zad02;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MainForm {
    public JPanel mainPanel;
    private JScrollPane scrollPane;
    private JTable table;
    private JLabel spacerLabel;
    private JSpinner valueSpinner;
    private JButton confirmButton;
    private JLabel infoLabel;

    private DefaultTableModel tableModel;

    // indeks kolumny z wartością liczbową
    private static final int ILOSC_COL = 2;

    public MainForm() {
        tableModel = new DefaultTableModel();
        tableModel.addColumn("Produkt");
        tableModel.addColumn("Kategoria");
        tableModel.addColumn("Ilość");
        tableModel.addRow(new Object[]{"Długopis", "Artykuły biurowe", 16});
        tableModel.addRow(new Object[]{"Zeszyt", "Artykuły szkolne", 25});
        tableModel.addRow(new Object[]{"Marker", "Artykuły biurowe", 4});
        table.setModel(tableModel);

        // model spinnera: min 0, max 999, krok 1
        valueSpinner.setModel(new SpinnerNumberModel(0, 0, 999, 1));

        // zaznaczenie wiersza → wczytaj wartość do spinnera
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    int ilosc = (int) tableModel.getValueAt(row, ILOSC_COL);
                    valueSpinner.setValue(ilosc);
                    infoLabel.setText("Wybrano: " + tableModel.getValueAt(row, 0));
                }
            }
        });

        // zatwierdzenie zmiany → aktualizuj zaznaczony wiersz
        confirmButton.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int nowaIlosc = (int) valueSpinner.getValue();
                tableModel.setValueAt(nowaIlosc, row, ILOSC_COL);
                infoLabel.setText("Zaktualizowano ilość na: " + nowaIlosc);
            } else {
                infoLabel.setText("Nie wybrano wiersza");
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Edycja danych – JTable + JSpinner");
        frame.setContentPane(new MainForm().mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(450, 380);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
