package ec.edu.espe.frmcosmoclickapp.controller;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import ec.edu.espe.frmcosmoclickapp.model.Account;
import ec.edu.espe.frmcosmoclickapp.model.Appointment;
import java.util.ArrayList;
import org.bson.Document;

/**
 * Collection "Appointments".
 *
 * @author Verónica Ruiz, Code Crafters, @ESPE
 */
public class AppointmentOperation {
    private static final String COLLECTION_NAME = "Appointments";

    private static MongoCollection<Document> getCollection() {
        return MongoDBConnection.getDatabase().getCollection(COLLECTION_NAME);
    }

    // Create
    public static void create(Appointment booking) {
        Document doc = new Document("id", booking.getId())
                .append("customerUsername", booking.getCustomer().getUsername())
                .append("customerName", booking.getCustomer().getFullName())
                .append("date", DateConverter.toDate(booking.getDate()))
                .append("time", booking.getTime())
                .append("serviceName", booking.getServiceName())
                .append("status", booking.getStatus());
        getCollection().insertOne(doc);
    }

    // Read all (the customer is looked up by username in the loaded accounts)
    public static ArrayList<Appointment> findAll(ArrayList<Account> accounts) {
        ArrayList<Appointment> bookings = new ArrayList<>();
        for (Document doc : getCollection().find()) {
            Account customer = AccountLookup.byUsername(accounts,
                    doc.getString("customerUsername"), doc.getString("customerName"));
            Appointment booking = new Appointment(doc.getInteger("id"), customer,
                    DateConverter.toCalendar(doc.getDate("date")), doc.getString("time"),
                    doc.getString("serviceName"));
            booking.setStatus(doc.getString("status"));
            bookings.add(booking);
        }
        return bookings;
    }

    // Update (the id identifies the appointment)
    public static void updateStatus(int id, String status) {
        getCollection().updateOne(Filters.eq("id", id), Updates.set("status", status));
    }
}
