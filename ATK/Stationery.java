public class Stationery extends Item {
    private String brand;

    public Stationery(int id, String name, int stock, double price, String brand) {
        super(id, name, stock, price);
        this.brand = brand;
    }

    public String getInfo() {
        return name.toUpperCase() + " - " + brand.toLowerCase();
    }
}
