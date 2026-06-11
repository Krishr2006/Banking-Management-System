package database;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class MongoConnection {

    private static final String URI =
            "mongodb://localhost:27017";

    private static MongoDatabase database;

    static {
        try {
            MongoClient client =MongoClients.create(URI);

            database = client.getDatabase("BankingSystem");

            System.out.println(
                    "MongoDB Connected Successfully!"
            );

        } catch (Exception e) {

            System.out.println(
                    "MongoDB Connection Failed!"
            );

            e.printStackTrace();
        }
    }

    public static MongoDatabase getDatabase() {
        return database;
    }
}