package Project;

public class Transaction 
{
    private String type;
    private double amount;

    public Transaction(String type, double amount) 
    {
        this.type = type;
        this.amount = amount;
    }   
    @Override
    public String toString()
    {
        return String.format("%-15s | %.2f", type, amount);
    }
}