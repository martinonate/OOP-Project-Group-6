package ec.edu.espe.frmcosmoclickapp.model;

/**
 *
 * @author Verónica Ruiz, Code Crafters, @ESPE
 */
public class Payment {

    private String method;
    private double amount;

    public Payment() {
    }

    public Payment(String method, double amount) {
        this.method = method;
        this.amount = amount;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
