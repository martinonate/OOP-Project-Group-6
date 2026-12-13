package ec.edu.espe.frmcosmoclickapp.controller;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import ec.edu.espe.frmcosmoclickapp.model.CatalogItem;
import java.util.ArrayList;
import org.bson.Document;

/**
 * Collection "Services".
 *
 * @author Verónica Ruiz, Code Crafters, @ESPE
 */
public class ServiceOperation {
    private static final String COLLECTION_NAME = "Services";

    private static MongoCollection<Document> getCollection() {
        return MongoDBConnection.getDatabase().getCollection(COLLECTION_NAME);
    }

    private static Document toDocument(CatalogItem service) {
        return new Document("name", service.getName())
                .append("price", service.getPrice());
    }

    private static CatalogItem toService(Document doc) {
        return new CatalogItem(doc.getString("name"), doc.get("price", Number.class).doubleValue());
    }

    // Create
    public static void create(CatalogItem service) {
        getCollection().insertOne(toDocument(service));
    }

    // Read all
    public static ArrayList<CatalogItem> findAll() {
        ArrayList<CatalogItem> services = new ArrayList<>();
        for (Document doc : getCollection().find()) {
            services.add(toService(doc));
        }
        return services;
    }

    // Update the price (the name identifies the service)
    public static void update(CatalogItem service) {
        getCollection().updateOne(Filters.eq("name", service.getName()),
                Updates.set("price", service.getPrice()));
    }

    // Delete (the name identifies the service)
    public static void delete(String name) {
        getCollection().deleteOne(Filters.eq("name", name));
    }
}
