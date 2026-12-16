package ec.edu.espe.frmcosmoclickapp.controller;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import ec.edu.espe.frmcosmoclickapp.model.Payment;
import ec.edu.espe.frmcosmoclickapp.model.Sale;
import org.bson.Document;

/**
 * Collection "Payments": one payment for every sale.
 *
 * @author Verónica Ruiz, Code Crafters, @ESPE
 */
public class PaymentOperation {
    private static final String COLLECTION_NAME = "Payments";

    private static MongoCollection<Document> getCollection() {
        return MongoDBConnection.getDatabase().getCollection(COLLECTION_NAME);
    }

    // Create
    public static void create(Sale sale) {
        Payment payment = sale.getPayment();
        Document doc = new Document("saleId", sale.getId())
                .append("customerUsername", sale.getCustomer().getUsername())
                .append("method", payment.getMethod())
                .append("amount", payment.getAmount())
                .append("subtotal", sale.getSubtotal())
                .append("vatRate", sale.getVatRate())
                .append("total", sale.getTotal())
                .append("change", payment.getAmount() - sale.getTotal())
                .append("date", DateConverter.toDate(sale.getDate()))
                .append("status", sale.getStatus());
        getCollection().insertOne(doc);
    }

    // Read the payment of one sale
    public static Payment findBySale(int saleId) {
        Document doc = getCollection().find(Filters.eq("saleId", saleId)).first();
        if (doc == null) {
            return new Payment("Efectivo", 0);
        }
        return new Payment(doc.getString("method"), doc.get("amount", Number.class).doubleValue());
    }

    // Update (the sale id identifies the payment)
    public static void updateStatus(int saleId, String status) {
        getCollection().updateOne(Filters.eq("saleId", saleId), Updates.set("status", status));
    }
}
