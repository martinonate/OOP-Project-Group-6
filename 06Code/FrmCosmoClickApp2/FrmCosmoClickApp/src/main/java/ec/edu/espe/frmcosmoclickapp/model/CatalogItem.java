package ec.edu.espe.frmcosmoclickapp.model;

/**
 *
 * @author Verónica Ruiz, Code Crafters, @ESPE
 */
public class CatalogItem {

    private String name;
    private double price;
    private String imageName;

    public CatalogItem(String name, double price, String imageName) {
        this.name = name;
        this.price = price;
        this.imageName = imageName;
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

    public String getImageName() {
        return imageName;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }
}
