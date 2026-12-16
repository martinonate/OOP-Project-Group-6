package ec.edu.espe.frmcosmoclickapp.controller;

import com.mongodb.client.MongoCollection;
import ec.edu.espe.frmcosmoclickapp.model.Product;
import java.util.Date;
import org.bson.Document;

/**
 * Collection "Inventory": one document for every stock movement of a product
 * (initial stock, restock, sale, cancelled sale).
 *
 * @author Verónica Ruiz, Code Crafters, @ESPE
 */
public class InventoryOperation {
    public static final String MOVEMENT_INITIAL = "Stock inicial";
    public static final String MOVEMENT_RESTOCK = "Reabastecimiento";
    public static final String MOVEMENT_SALE = "Venta";
    public static final String MOVEMENT_SALE_CANCELLED = "Venta cancelada";
    public static final String MOVEMENT_ADJUSTMENT = "Ajuste de inventario";

    private static final String COLLECTION_NAME = "Inventory";

    private static MongoCollection<Document> getCollection() {
        return MongoDBConnection.getDatabase().getCollection(COLLECTION_NAME);
    }

    // Create (quantity: units that came in or went out; stock: stock after the movement)
    public static void record(Product product, String movement, int quantity) {
        Document doc = new Document("productName", product.getName())
                .append("movement", movement)
                .append("quantity", quantity)
                .append("stock", product.getStock())
                .append("minimumStock", product.getMinimumStock())
                .append("date", new Date());
        getCollection().insertOne(doc);
    }
}
