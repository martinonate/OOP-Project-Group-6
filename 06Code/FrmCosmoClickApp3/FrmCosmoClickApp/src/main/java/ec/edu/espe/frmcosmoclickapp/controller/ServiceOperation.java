package ec.edu.espe.frmcosmoclickapp.controller;

import com.mongodb.client.MongoCollection;
import ec.edu.espe.frmcosmoclickapp.model.CatalogItem;
import java.util.ArrayList;
import java.util.List;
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
                .append("price", service.getPrice())
                .append("imageName", service.getImageName());
    }

    private static CatalogItem toService(Document doc) {
        return new CatalogItem(doc.getString("name"), doc.getDouble("price"),
                doc.getString("imageName"));
    }

    // Create
    public static void create(CatalogItem service) {
        getCollection().insertOne(toDocument(service));
    }

    // Fills the collection the first time (when it is empty)
    public static void seed(List<CatalogItem> services) {
        if (getCollection().countDocuments() > 0 || services.isEmpty()) {
            return;
        }
        List<Document> docs = new ArrayList<>();
        for (CatalogItem service : services) {
            docs.add(toDocument(service));
        }
        getCollection().insertMany(docs);
    }

    // Read all
    public static ArrayList<CatalogItem> findAll() {
        ArrayList<CatalogItem> services = new ArrayList<>();
        for (Document doc : getCollection().find()) {
            services.add(toService(doc));
        }
        return services;
    }
}
