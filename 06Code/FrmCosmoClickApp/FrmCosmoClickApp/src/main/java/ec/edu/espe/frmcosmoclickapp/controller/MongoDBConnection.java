package ec.edu.espe.frmcosmoclickapp.controller;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

/**
 *
 * @author Verónica Ruiz, Code Crafters, @ESPE
 */
public class MongoDBConnection {
    private static final String URI = "mongodb+srv://veroruizg01_db_user:XIDj5ljE72G7cTLu@cluster0.kgxwsbl.mongodb.net/";
    private static final String DATABASE_NAME = "CosmoClick";
    private static MongoClient client = null;

    private MongoDBConnection () {
    }

    public static MongoDatabase getDatabase() {
        if (client == null) {
            client = MongoClients.create(URI);
        }
        return client.getDatabase(DATABASE_NAME);
    }

    public static void main(String[] args) {
        for (String name : getDatabase().listCollectionNames()) {
            System.out.println(name);
        }
    }
}
