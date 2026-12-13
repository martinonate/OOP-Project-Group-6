package ec.edu.espe.frmcosmoclickapp.view;

import ec.edu.espe.frmcosmoclickapp.controller.AppController;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.function.Consumer;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 *
 * @author Code Crafters, @ESPE
 */
public class CalendarPanel extends JPanel {

    private static final String[] MONTHS = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
        "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};
    private static final String[] DAYS = {"Lu", "Ma", "Mi", "Ju", "Vi", "Sá", "Do"};

    private Calendar shownMonth;
    private Calendar selectedDate = null;
    private Consumer<Calendar> onDateSelected = null;
    private final JLabel lblMonth = new JLabel("", SwingConstants.CENTER);
    private final JPanel grid = new JPanel(new GridLayout(7, 7, 2, 2));

    public CalendarPanel() {
        shownMonth = new GregorianCalendar();
        shownMonth.set(Calendar.DAY_OF_MONTH, 1);

        setLayout(new BorderLayout(0, 6));
        setBorder(BorderFactory.createEtchedBorder());

        JButton btnPrevious = new JButton("<");
        JButton btnNext = new JButton(">");
        btnPrevious.addActionListener(e -> changeMonth(-1));
        btnNext.addActionListener(e -> changeMonth(1));

        JPanel header = new JPanel(new BorderLayout());
        header.add(btnPrevious, BorderLayout.WEST);
        header.add(lblMonth, BorderLayout.CENTER);
        header.add(btnNext, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);
        add(grid, BorderLayout.CENTER);
        drawMonth();
    }

    public void setOnDateSelected(Consumer<Calendar> listener) {
        this.onDateSelected = listener;
    }

    public Calendar getSelectedDate() {
        if (selectedDate == null) {
            return null;
        }
        return (Calendar) selectedDate.clone();
    }

    public void clearSelection() {
        selectedDate = null;
        drawMonth();
    }

    private void changeMonth(int amount) {
        shownMonth.add(Calendar.MONTH, amount);
        drawMonth();
    }

    private void drawMonth() {
        grid.removeAll();
        lblMonth.setText(MONTHS[shownMonth.get(Calendar.MONTH)] + " " + shownMonth.get(Calendar.YEAR));

        for (String day : DAYS) {
            grid.add(new JLabel(day, SwingConstants.CENTER));
        }

        int offset = (shownMonth.get(Calendar.DAY_OF_WEEK) + 5) % 7;
        for (int i = 0; i < offset; i++) {
            grid.add(new JLabel(""));
        }

        int daysInMonth = shownMonth.getActualMaximum(Calendar.DAY_OF_MONTH);
        for (int day = 1; day <= daysInMonth; day++) {
            Calendar date = new GregorianCalendar(shownMonth.get(Calendar.YEAR),
                    shownMonth.get(Calendar.MONTH), day);
            grid.add(createDayButton(date));
        }

        int filled = 7 + offset + daysInMonth;
        for (int i = filled; i < 49; i++) {
            grid.add(new JLabel(""));
        }
        grid.revalidate();
        grid.repaint();
    }

    private JButton createDayButton(Calendar date) {
        boolean isSelected = selectedDate != null
                && AppController.formatDate(selectedDate).equals(AppController.formatDate(date));
        String text = String.valueOf(date.get(Calendar.DAY_OF_MONTH));
        if (isSelected) {
            text = "[" + text + "]";
        }
        JButton button = new JButton(text);
        button.setMargin(new java.awt.Insets(1, 1, 1, 1));
        button.setEnabled(!date.before(AppController.today()));
        button.addActionListener(e -> {
            selectedDate = date;
            drawMonth();
            if (onDateSelected != null) {
                onDateSelected.accept((Calendar) date.clone());
            }
        });
        return button;
    }
}
