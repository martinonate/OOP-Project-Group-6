package ec.edu.espe.frmcosmoclickapp.controller;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import ec.edu.espe.frmcosmoclickapp.model.Account;
import ec.edu.espe.frmcosmoclickapp.model.Payment;
import ec.edu.espe.frmcosmoclickapp.model.Sale;
import java.util.ArrayList;
import org.bson.Document;

/**
 * Collection "Sales". The payment of each sale is saved in "Payments".
 *
 * @author Verónica Ruiz, Code Crafters, @ESPE
 */
public class SaleOperation {
    private static final String COLLECTION_NAME = "Sales";

    private static MongoCollection<Document> getCollection() {
        return MongoDBConnection.getDatabase().getCollection(COLLECTION_NAME);
    }

    // Create
    public static void create(Sale sale) {
        Document doc = new Document("id", sale.getId())
                .append("customerUsername", sale.getCustomer().getUsername())
                .append("customerName", sale.getCustomer().getFullName())
                .append("itemType", sale.getItemType())
                .append("itemName", sale.getItemName())
                .append("quantity", sale.getQuantity())
                .append("unitPrice", sale.getUnitPrice())
                .append("subtotal", sale.getSubtotal())
                .append("vatRate", sale.getVatRate())
                .append("vat", sale.getVatAmount())
                .append("total", sale.getTotal())
                .append("date", DateConverter.toDate(sale.getDate()))
                .append("status", sale.getStatus());
        getCollection().insertOne(doc);
    }

    // Read all (the payment comes from "Payments", the customer from the loaded accounts)
    public static ArrayList<Sale> findAll(ArrayList<Account> accounts) {
        ArrayList<Sale> sales = new ArrayList<>();
        for (Document doc : getCollection().find()) {
            int id = doc.getInteger("id");
            Account customer = AccountLookup.byUsername(accounts,
                    doc.getString("customerUsername"), doc.getString("customerName"));
            Payment payment = PaymentOperation.findBySale(id);
            // Sales saved before the VAT field existed have no "vatRate": they count as 0%.
            Number vatRate = doc.get("vatRate", Number.class);
            Sale sale = new Sale(id, customer, doc.getString("itemType"), doc.getString("itemName"),
                    doc.getInteger("quantity"), doc.get("unitPrice", Number.class).doubleValue(),
                    vatRate == null ? 0 : vatRate.doubleValue(),
                    DateConverter.toCalendar(doc.getDate("date")), payment);
            sale.setStatus(doc.getString("status"));
            sales.add(sale);
        }
        return sales;
    }

    // Update (the id identifies the sale)
    public static void updateStatus(int id, String status) {
        getCollection().updateOne(Filters.eq("id", id), Updates.set("status", status));
    }
}
