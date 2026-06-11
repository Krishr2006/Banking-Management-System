package database;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Sorts;

import org.bson.Document;
import model.Transaction;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TransactionRepository {

    private MongoCollection<Document> transactions;

    public TransactionRepository() {

        MongoDatabase database =
                MongoConnection.getDatabase();

        transactions =
                database.getCollection("transactions");
    }

    public void saveTransaction(
            String accountNumber,
            String type,
            double amount,
            String description
    ) {

        Document document = new Document()
                .append("accountNumber", accountNumber)
                .append("type", type)
                .append("amount", amount)
                .append("description", description)
                .append("time",
                        java.time.LocalDateTime.now()
                                .toString());

        transactions.insertOne(document);
    }
    public List<Transaction> getTransactionHistory(
        String accountNumber
) {

    List<Transaction> result =
            new ArrayList<>();

    List<Document> docs =
            getTransactions(accountNumber);

    for(Document doc : docs){
        Transaction transaction =
        new Transaction(
                doc.getString("type"),
                doc.getDouble("amount"),
                doc.getString("description"),
                LocalDateTime.parse(
                        doc.getString("time")
                )
        );

        result.add(transaction);
    }

    return result;
}

    public List<Document> getTransactions(
            String accountNumber
    ) {

        List<Document> result =
                new ArrayList<>();

        transactions.find(
        new Document(
                "accountNumber",
                accountNumber
        )
)
.sort(
        Sorts.descending("time")
)
.into(result);

        return result;
    }
}