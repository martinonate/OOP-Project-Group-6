package ec.edu.espe.frmcosmoclickapp.view;

import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JTable;
import javax.swing.Timer;

/**
 * Keeps a screen up to date with MongoDB: it reloads the data every few
 * seconds and each time the window gets the focus again.
 *
 * @author Code Crafters, @ESPE
 */
public class AutoRefresh {

    // How often (in seconds) the open screen asks MongoDB for the data again
    public static final int SECONDS = 5;

    private AutoRefresh() {
    }

    /**
     * Starts the automatic reload of a screen. The timer stops when the screen
     * is closed (dispose).
     */
    public static void install(JFrame frame, Runnable reload) {
        Timer timer = new Timer(SECONDS * 1000, e -> {
            if (frame.isShowing()) {
                reload.run();
            }
        });
        timer.start();
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowActivated(WindowEvent e) {
                reload.run();
            }

            @Override
            public void windowClosed(WindowEvent e) {
                timer.stop();
            }
        });
    }

    /**
     * Fills a combo again keeping the item that was selected (if it still exists).
     * Its listeners are not fired while it is being filled.
     *
     * @return true if the selected item changed
     */
    public static boolean refill(JComboBox<String> combo, ArrayList<String> items) {
        Object before = combo.getSelectedItem();
        ActionListener[] listeners = combo.getActionListeners();
        for (ActionListener listener : listeners) {
            combo.removeActionListener(listener);
        }
        combo.removeAllItems();
        for (String item : items) {
            combo.addItem(item);
        }
        if (before != null && items.contains(before.toString())) {
            combo.setSelectedItem(before);
        }
        for (ActionListener listener : listeners) {
            combo.addActionListener(listener);
        }
        Object after = combo.getSelectedItem();
        if (before == null) {
            return after != null;
        }
        return !before.equals(after);
    }

    /** Text of the given column in the selected row, or null if no row is selected. */
    public static String selectedValue(JTable table, int column) {
        int row = table.getSelectedRow();
        if (row < 0 || row >= table.getRowCount()) {
            return null;
        }
        return String.valueOf(table.getValueAt(row, column));
    }

    /** Selects again the row whose column has the given text. */
    public static void selectRow(JTable table, int column, String value) {
        if (value == null) {
            return;
        }
        for (int row = 0; row < table.getRowCount(); row++) {
            if (value.equals(String.valueOf(table.getValueAt(row, column)))) {
                table.setRowSelectionInterval(row, row);
                return;
            }
        }
    }
}
