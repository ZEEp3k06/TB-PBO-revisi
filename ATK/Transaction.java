import java.util.Date;

public class Transaction {
    public int id;
    public Item item;
    public int quantity;
    public Date date;

    public Transaction(Item item, int quantity) {
        this.item = item;
        this.quantity = quantity;
        this.date = new Date();
    }

    public double getTotalPrice() {
        return quantity * item.price;
    }
}
