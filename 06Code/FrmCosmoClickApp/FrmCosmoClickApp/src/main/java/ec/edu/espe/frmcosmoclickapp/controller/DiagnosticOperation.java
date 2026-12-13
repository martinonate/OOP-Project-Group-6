package ec.edu.espe.frmcosmoclickapp.controller;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import ec.edu.espe.frmcosmoclickapp.model.DiagnosticRecord;
import java.util.ArrayList;
import org.bson.Document;

/**
 * Collection "Diagnostics".
 *
 * @author Verónica Ruiz, Code Crafters, @ESPE
 */
public class DiagnosticOperation {
    private static final String COLLECTION_NAME = "Diagnostics";

    private static MongoCollection<Document> getCollection() {
        return MongoDBConnection.getDatabase().getCollection(COLLECTION_NAME);
    }

    // Create
    public static void create(DiagnosticRecord record) {
        Document doc = new Document("id", record.getId())
                .append("customerUsername", record.getCustomerUsername())
                .append("date", DateConverter.toDate(record.getDate()))
                .append("diagnosis", record.getDiagnosis())
                .append("recommendations", record.getRecommendations());
        getCollection().insertOne(doc);
    }

    // Read all
    public static ArrayList<DiagnosticRecord> findAll() {
        ArrayList<DiagnosticRecord> records = new ArrayList<>();
        for (Document doc : getCollection().find()) {
            records.add(new DiagnosticRecord(doc.getInteger("id"), doc.getString("customerUsername"),
                    DateConverter.toCalendar(doc.getDate("date")), doc.getString("diagnosis"),
                    doc.getString("recommendations")));
        }
        return records;
    }

    // Update (the id identifies the diagnostic)
    public static void update(DiagnosticRecord record) {
        getCollection().updateOne(Filters.eq("id", record.getId()),
                Updates.combine(
                        Updates.set("diagnosis", record.getDiagnosis()),
                        Updates.set("recommendations", record.getRecommendations())));
    }
}
