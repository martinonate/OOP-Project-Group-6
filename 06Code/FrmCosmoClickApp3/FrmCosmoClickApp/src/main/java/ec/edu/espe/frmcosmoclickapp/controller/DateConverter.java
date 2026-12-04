package ec.edu.espe.frmcosmoclickapp.controller;

import java.util.Calendar;
import java.util.Date;

/**
 * Converts between Calendar (used by the models) and Date (stored by MongoDB).
 *
 * @author Verónica Ruiz, Code Crafters, @ESPE
 */
public class DateConverter {

    private DateConverter() {
    }

    public static Date toDate(Calendar calendar) {
        return calendar == null ? null : calendar.getTime();
    }

    public static Calendar toCalendar(Date date) {
        Calendar calendar = Calendar.getInstance();
        if (date != null) {
            calendar.setTime(date);
        }
        return calendar;
    }
}
