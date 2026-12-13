package ec.edu.espe.frmcosmoclickapp.model;

/**
 *
 * @author Verónica Ruiz, Code Crafters, @ESPE
 */
public class Product {

    private String name;
    private double price;
    private int stock;
    private int minimumStock;

    public Product() {
    }

    public Product(String name, double price, int stock, int minimumStock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.minimumStock = minimumStock;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getMinimumStock() {
        return minimumStock;
    }

    public void setMinimumStock(int minimumStock) {
        this.minimumStock = minimumStock;
    }

    public boolean isLowStock() {
        return stock <= minimumStock;
    }
}
