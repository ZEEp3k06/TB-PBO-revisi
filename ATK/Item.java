public class Item {
    public int id;
    public String name;
    public int stock;
    public double price;

    public Item(int id, String name, int stock, double price) {
        this.id = id;
        this.name = name;
        this.stock = stock;
        this.price = price;
    }

    public double totalValue() {
        return stock * price;
    }
}
