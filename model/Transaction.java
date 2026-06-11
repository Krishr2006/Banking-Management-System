package model;
import java.time.LocalDateTime;
public class Transaction 
{
    private final String type;
    private final double amount;
    private final String description;
    private final LocalDateTime time;
    public Transaction(String type, double amount, String description){
        if(amount<=0){
            throw new IllegalArgumentException("Transaction amount must be grater than zero");
        }
        this.type = type;
        this.amount = amount; 
        this.description = description;
        this.time = LocalDateTime.now();
    }
    public Transaction(
            String type,
            double amount,
            String description,
            LocalDateTime time
    ) {
        if(amount <= 0){
            throw new IllegalArgumentException(
                    "Transaction amount must be greater than zero"
            );
        }

        this.type = type;
        this.amount = amount;
        this.description = description;
        this.time = time;
    }
    public String getType(){
        return type;
    }
    public double getAmount(){
        return amount;
    }
    public String getDescription(){
        return description;
    }
    public LocalDateTime getTime(){
        return time;
    }
    public String toString(){
        return "[" + time + "] " + type + " : $" + amount + " (" + description + ")";
    }
}
