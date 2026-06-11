package database;
import com.mongodb.client.model.IndexOptions;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import model.*;

import org.bson.Document;

public class UserRepository {

    private MongoCollection<Document> users;

    public UserRepository() {

        MongoDatabase database =
                MongoConnection.getDatabase();

        users = database.getCollection("users");
        users.createIndex(
                new Document("userId", 1),
                new IndexOptions()
                        .unique(true)
        );

        users.createIndex(
                new Document("pin", 1),
                new IndexOptions()
                        .unique(true)
        );

        users.createIndex(
                new Document("accountNumber", 1),
                new IndexOptions()
                        .unique(true)
        );
    }
    public boolean userIdExists(String userId) {

    return users.find(
            new Document("userId", userId)
    ).first() != null;
}
public boolean pinExists(String pin) {

    return users.find(
            new Document("pin", pin)
    ).first() != null;
}
public boolean accountNumberExists(
        String accountNumber
) {

    return users.find(
            new Document(
                    "accountNumber",
                    accountNumber
            )
    ).first() != null;
}
    public User authenticateUser(
        String userId,
        String pin
) {

    Document document = users.find(
            new Document("userId", userId)
                    .append("pin", pin)
    ).first();

    if (document == null) {
        return null;
    }

    Account account = new Account(
            document.getString("accountNumber"),
            document.getString("accountType"),
            document.getDouble("balance")
    );

    return new User(
            document.getString("userId"),
            document.getString("pin"),
            document.getString("phone"),
            document.getString("email"),
            account
    );
}
public void updateBalance(
        String accountNumber,
        double newBalance
) {

    users.updateOne(
            new Document("accountNumber", accountNumber),
            new Document(
                    "$set",
                    new Document(
                            "balance",
                            newBalance
                    )
            )
    );
}
public double getBalance(
        String accountNumber
) {

    Document document = users.find(
            new Document(
                    "accountNumber",
                    accountNumber
            )
    ).first();

    if(document == null){
        return 0;
    }

    return document.getDouble(
            "balance"
    );
}
public User findByAccountNumber(String accountNumber) {

    Document document = users.find(
            new Document(
                    "accountNumber",
                    accountNumber
            )
    ).first();

    if(document == null){
        return null;
    }

    Account account = new Account(
            document.getString("accountNumber"),
            document.getString("accountType"),
            document.getDouble("balance")
    );

    return new User(
            document.getString("userId"),
            document.getString("pin"),
            document.getString("phone"),
            document.getString("email"),
            account
    );
}
public void depositToAccount(
        String accountNumber,
        double amount
) {

    double currentBalance =
            getBalance(accountNumber);

    updateBalance(
            accountNumber,
            currentBalance + amount
    );
}
public boolean withdrawFromAccount(
        String accountNumber,
        double amount
) {

    double currentBalance =
            getBalance(accountNumber);

    if(currentBalance < amount){
        return false;
    }

    updateBalance(
            accountNumber,
            currentBalance - amount
    );

    return true;
}
    public void saveUser(
            String userId,
            String pin,
            String phone,
            String email,
            String accountNumber,
            String accountType,
            double balance
    ) {

        Document document = new Document()
                .append("userId", userId)
                .append("pin", pin)
                .append("phone", phone)
                .append("email", email)
                .append("accountNumber", accountNumber)
                .append("accountType", accountType)
                .append("balance", balance);

        users.insertOne(document);

        System.out.println(
                "User saved to MongoDB!"
        );
    }
    public User findByUserId(String userId) {

    Document document = users.find(
            new Document(
                    "userId",
                    userId
            )
    ).first();

    if(document == null){
        return null;
    }

    Account account = new Account(
            document.getString("accountNumber"),
            document.getString("accountType"),
            document.getDouble("balance")
    );

    return new User(
            document.getString("userId"),
            document.getString("pin"),
            document.getString("phone"),
            document.getString("email"),
            account
    );
}
}