package ec.edu.espe.frmcosmoclickapp.controller;

import com.mongodb.client.MongoCollection;
import ec.edu.espe.frmcosmoclickapp.model.Account;
import java.util.Date;
import org.bson.Document;

/**
 * Collection "InventoryReports": one document for every inventory report that
 * is exported to PDF.
 *
 * @author Verónica Ruiz, Code Crafters, @ESPE
 */
public class InventoryReportOperation {
    private static final String COLLECTION_NAME = "InventoryReports";

    private static MongoCollection<Document> getCollection() {
        return MongoDBConnection.getDatabase().getCollection(COLLECTION_NAME);
    }

    // Create
    public static void create(String report, int rowCount, int lowStockCount,
            String fileName, Account generatedBy) {
        Document doc = new Document("report", report)
                .append("rowCount", rowCount)
                .append("lowStockCount", lowStockCount)
                .append("fileName", fileName)
                .append("generatedBy", generatedBy == null ? null : generatedBy.getUsername())
                .append("date", new Date());
        getCollection().insertOne(doc);
    }
}
