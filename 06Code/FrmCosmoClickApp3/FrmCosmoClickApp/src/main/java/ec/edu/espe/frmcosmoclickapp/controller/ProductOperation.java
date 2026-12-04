package ec.edu.espe.frmcosmoclickapp.controller;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import ec.edu.espe.frmcosmoclickapp.model.Product;
import java.util.ArrayList;
import java.util.List;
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

    // Fills the collection the first time (when it is empty)
    public static void seed(List<Product> products) {
        if (getCollection().countDocuments() > 0 || products.isEmpty()) {
            return;
        }
        List<Document> docs = new ArrayList<>();
        for (Product product : products) {
            docs.add(toDocument(product));
        }
        getCollection().insertMany(docs);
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
}
