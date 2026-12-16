package ec.edu.espe.frmcosmoclickapp.controller;

import com.mongodb.client.MongoCollection;
import ec.edu.espe.frmcosmoclickapp.model.PatientHistory;
import java.util.ArrayList;
import org.bson.Document;

/**
 * Collection "History".
 *
 * @author Verónica Ruiz, Code Crafters, @ESPE
 */
public class HistoryOperation {
    private static final String COLLECTION_NAME = "History";

    private static MongoCollection<Document> getCollection() {
        return MongoDBConnection.getDatabase().getCollection(COLLECTION_NAME);
    }

    // Create
    public static void create(PatientHistory entry) {
        Document doc = new Document("customerUsername", entry.getCustomerUsername())
                .append("date", DateConverter.toDate(entry.getDate()))
                .append("serviceName", entry.getServiceName())
                .append("notes", entry.getNotes());
        getCollection().insertOne(doc);
    }

    // Read all
    public static ArrayList<PatientHistory> findAll() {
        ArrayList<PatientHistory> entries = new ArrayList<>();
        for (Document doc : getCollection().find()) {
            entries.add(new PatientHistory(doc.getString("customerUsername"),
                    DateConverter.toCalendar(doc.getDate("date")), doc.getString("serviceName"),
                    doc.getString("notes")));
        }
        return entries;
    }
}
