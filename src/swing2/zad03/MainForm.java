package swing2.zad03;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainForm {
    public JPanel mainPanel;
    private JScrollPane scrollPane;
    private JTable table;
    private JLabel spacerLabel;
    private JSpinner valueSpinner;
    private JButton confirmButton;
    private JLabel infoLabel;
    private JSlider fontSlider;

    private DefaultTableModel tableModel;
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

        // spinner do edycji ilości
        valueSpinner.setModel(new SpinnerNumberModel(0, 0, 999, 1));

        // suwak: zakres 8–24, domyślnie 12
        fontSlider.setMinimum(8);
        fontSlider.setMaximum(24);
        fontSlider.setValue(12);
        fontSlider.setMajorTickSpacing(4);
        fontSlider.setPaintTicks(true);
        fontSlider.setPaintLabels(true);

        // zaznaczenie wiersza → wczytaj wartość do spinnera
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    valueSpinner.setValue((int) tableModel.getValueAt(row, ILOSC_COL));
                    infoLabel.setText("Wybrano: " + tableModel.getValueAt(row, 0));
                }
            }
        });

        // zatwierdzenie → aktualizuj wiersz
        confirmButton.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                tableModel.setValueAt((int) valueSpinner.getValue(), row, ILOSC_COL);
                infoLabel.setText("Zaktualizowano ilość na: " + valueSpinner.getValue());
            } else {
                infoLabel.setText("Nie wybrano wiersza");
            }
        });

        // suwak → zmiana rozmiaru czcionki w czasie rzeczywistym
        fontSlider.addChangeListener(e -> {
            int size = fontSlider.getValue();
            table.setFont(new Font(table.getFont().getName(), Font.PLAIN, size));
            table.setRowHeight(size + 6);
            infoLabel.setText("Rozmiar czcionki: " + size);
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Edycja danych – JTable + JSpinner");
        frame.setContentPane(new MainForm().mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(450, 420);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
