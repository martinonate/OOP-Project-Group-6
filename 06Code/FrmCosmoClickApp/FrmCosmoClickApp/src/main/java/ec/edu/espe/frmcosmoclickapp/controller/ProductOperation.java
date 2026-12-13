package ec.edu.espe.frmcosmoclickapp.controller;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import ec.edu.espe.frmcosmoclickapp.model.Product;
import java.util.ArrayList;
import org.bson.Document;

/**
 * Collection "Products".
 *
 * @author Verónica Ruiz, Code Crafters, @ESPE
 */
public class ProductOperation {
    private static final String COLLECTION_NAME = "Products";

    private static MongoCollection<Document> getCollection() {
        return MongoDBConnection.getDatabase().getCollection(COLLECTION_NAME);
    }

    private static Document toDocument(Product product) {
        return new Document("name", product.getName())
                .append("price", product.getPrice())
                .append("stock", product.getStock())
                .append("minimumStock", product.getMinimumStock());
    }

    private static Product toProduct(Document doc) {
        return new Product(doc.getString("name"), doc.get("price", Number.class).doubleValue(),
                doc.getInteger("stock"), doc.getInteger("minimumStock"));
    }

    // Create
    public static void create(Product product) {
        getCollection().insertOne(toDocument(product));
    }

    // Read all
    public static ArrayList<Product> findAll() {
        ArrayList<Product> products = new ArrayList<>();
        for (Document doc : getCollection().find()) {
            products.add(toProduct(doc));
        }
        return products;
    }

    // Update (the name identifies the product)
    public static void updateStock(String name, int stock) {
        getCollection().updateOne(Filters.eq("name", name), Updates.set("stock", stock));
    }

    // Update price, stock and minimum stock (the name identifies the product)
    public static void update(Product product) {
        getCollection().updateOne(Filters.eq("name", product.getName()), Updates.combine(
                Updates.set("price", product.getPrice()),
                Updates.set("stock", product.getStock()),
                Updates.set("minimumStock", product.getMinimumStock())));
    }

    // Delete (the name identifies the product)
    public static void delete(String name) {
        getCollection().deleteOne(Filters.eq("name", name));
    }
}
