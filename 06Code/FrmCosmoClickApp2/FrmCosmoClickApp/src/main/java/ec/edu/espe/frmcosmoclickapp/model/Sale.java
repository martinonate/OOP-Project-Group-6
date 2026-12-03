package ec.edu.espe.frmcosmoclickapp.model;

import java.util.Calendar;

/**
 *
 * @author Verónica Ruiz, Code Crafters, @ESPE
 */
public class Sale {

    public static final String TYPE_PRODUCT = "Producto";
    public static final String TYPE_SERVICE = "Servicio";
    public static final String STATUS_PAID = "Pagada";
    public static final String STATUS_CANCELLED = "Cancelada";

    private int id;
    private Account customer;
    private String itemType;
    private String itemName;
    private int quantity;
    private double unitPrice;
    private Calendar date;
    private Payment payment;
    private String status;

    public Sale() {
    }

    public Sale(int id, Account customer, String itemType, String itemName, int quantity,
            double unitPrice, Calendar date, Payment payment) {
        this.id = id;
        this.customer = customer;
        this.itemType = itemType;
        this.itemName = itemName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.date = date;
        this.payment = payment;
        this.status = STATUS_PAID;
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

    public String getItemType() {
        return itemType;
    }

    public void setItemType(String itemType) {
        this.itemType = itemType;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Calendar getDate() {
        return date;
    }

    public void setDate(Calendar date) {
        this.date = date;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getTotal() {
        return quantity * unitPrice;
    }
}
