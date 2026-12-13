package ec.edu.espe.frmcosmoclickapp.model;

/**
 *
 * @author Verónica Ruiz, Code Crafters, @ESPE
 */
public class CatalogItem {

    private String name;
    private double price;

    public CatalogItem(String name, double price) {
        this.name = name;
        this.price = price;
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
}
