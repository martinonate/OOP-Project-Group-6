package ec.edu.espe.frmcosmoclickapp.model;

import java.util.Calendar;

/**
 *
 * @author Verónica Ruiz, Code Crafters, @ESPE
 */
public class PatientHistory {

    private String customerUsername;
    private Calendar date;
    private String serviceName;
    private String notes;

    public PatientHistory() {
    }

    public PatientHistory(String customerUsername, Calendar date, String serviceName, String notes) {
        this.customerUsername = customerUsername;
        this.date = date;
        this.serviceName = serviceName;
        this.notes = notes;
    }

    public String getCustomerUsername() {
        return customerUsername;
    }

    public void setCustomerUsername(String customerUsername) {
        this.customerUsername = customerUsername;
    }

    public Calendar getDate() {
        return date;
    }

    public void setDate(Calendar date) {
        this.date = date;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
