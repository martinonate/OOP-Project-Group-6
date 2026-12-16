package ec.edu.espe.frmcosmoclickapp.model;

import java.util.Calendar;

/**
 * 
 *
 * @author Code Crafters, @ESPE
 */
public class Booking {

    public static final String STATUS_SCHEDULED = "Agendada";
    public static final String STATUS_CANCELLED = "Cancelada";

    private int id;
    private Account customer;
    private Calendar date;
    private String time;
    private String serviceName;
    private String status;

    public Booking() {
    }

    public Booking(int id, Account customer, Calendar date, String time, String serviceName) {
        this.id = id;
        this.customer = customer;
        this.date = date;
        this.time = time;
        this.serviceName = serviceName;
        this.status = STATUS_SCHEDULED;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Account getCustomer() {
        return customer;
    }

    public void setCustomer(Account customer) {
        this.customer = customer;
    }

    public Calendar getDate() {
        return date;
    }

    public void setDate(Calendar date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
