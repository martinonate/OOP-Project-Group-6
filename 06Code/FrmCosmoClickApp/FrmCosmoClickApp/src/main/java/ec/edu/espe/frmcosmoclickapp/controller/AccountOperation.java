package ec.edu.espe.frmcosmoclickapp.controller;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import ec.edu.espe.frmcosmoclickapp.model.Account;
import java.util.ArrayList;
import org.bson.Document;

/**
 *
 * @author Verónica Ruiz, Code Crafters, @ESPE
 */
public class AccountOperation {
    private static final String COLLECTION_NAME = "Accounts";

    private static MongoCollection<Document> getCollection() {
        return MongoDBConnection.getDatabase().getCollection(COLLECTION_NAME);
    }

    private static Account toAccount(Document doc) {
        return new Account(doc.getString("fullName"), doc.getString("email"),
                doc.getString("phone"), doc.getString("username"),
                doc.getString("password"), doc.getString("role"));
    }

    // Create
    public static void create(Account account) {
        Document doc = new Document("fullName", account.getFullName())
                .append("email", account.getEmail())
                .append("phone", account.getPhone())
                .append("username", account.getUsername())
                .append("password", account.getPassword())
                .append("role", account.getRole());
        getCollection().insertOne(doc);
    }

    // Read all
    public static ArrayList<Account> findAll() {
        ArrayList<Account> accounts = new ArrayList<>();
        for (Document doc : getCollection().find()) {
            accounts.add(toAccount(doc));
        }
        return accounts;
    }

    // Find customers by name or username
    public static ArrayList<Account> searchCustomers(String text) {
        ArrayList<Account> found = new ArrayList<>();
        String pattern = java.util.regex.Pattern.quote(text.trim());
        for (Document doc : getCollection().find(Filters.and(
                Filters.eq("role", Account.ROLE_CUSTOMER),
                Filters.or(Filters.regex("fullName", pattern, "i"),
                        Filters.regex("username", pattern, "i"))))) {
            found.add(toAccount(doc));
        }
        return found;
    }

    // Update (the username identifies the account)
    public static void update(Account account) {
        getCollection().updateOne(Filters.eq("username", account.getUsername()),
                Updates.combine(
                        Updates.set("fullName", account.getFullName()),
                        Updates.set("email", account.getEmail()),
                        Updates.set("phone", account.getPhone())));
    }

    // Delete
    public static void delete(String username) {
        getCollection().deleteOne(Filters.eq("username", username));
    }
}

