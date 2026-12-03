package ec.edu.espe.frmcosmoclickapp.model;

import java.util.Calendar;

/**
 *
 * @author Verónica Ruiz, Code Crafters, @ESPE
 */
public class DiagnosticRecord {

    private int id;
    private String customerUsername;
    private Calendar date;
    private String diagnosis;
    private String recommendations;

    public DiagnosticRecord(int id, String customerUsername, Calendar date, String diagnosis, String recommendations) {
        this.id = id;
        this.customerUsername = customerUsername;
        this.date = date;
        this.diagnosis = diagnosis;
        this.recommendations = recommendations;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public String getRecommendations() {
        return recommendations;
    }

    public void setRecommendations(String recommendations) {
        this.recommendations = recommendations;
    }
}
