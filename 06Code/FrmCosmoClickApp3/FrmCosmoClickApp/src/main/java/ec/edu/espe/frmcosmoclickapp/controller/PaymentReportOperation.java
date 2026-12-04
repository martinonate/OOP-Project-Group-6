package ec.edu.espe.frmcosmoclickapp.controller;

import com.mongodb.client.MongoCollection;
import ec.edu.espe.frmcosmoclickapp.model.Account;
import java.util.Date;
import org.bson.Document;

/**
 * Collection "PaymentReports": one document for every payments report that is
 * exported to PDF.
 *
 * @author Verónica Ruiz, Code Crafters, @ESPE
 */
public class PaymentReportOperation {
    private static final String COLLECTION_NAME = "PaymentReports";

    private static MongoCollection<Document> getCollection() {
        return MongoDBConnection.getDatabase().getCollection(COLLECTION_NAME);
    }

    // Create
    public static void create(String report, String method, int rowCount, double totalSold,
            String fileName, Account generatedBy) {
        Document doc = new Document("report", report)
                .append("method", method)
                .append("rowCount", rowCount)
                .append("totalSold", totalSold)
                .append("fileName", fileName)
                .append("generatedBy", generatedBy == null ? null : generatedBy.getUsername())
                .append("date", new Date());
        getCollection().insertOne(doc);
    }
}
