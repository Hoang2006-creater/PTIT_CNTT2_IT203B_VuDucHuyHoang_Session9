package Entity;

public class DigitalProduct extends Product {
    private double size; // MB

    public DigitalProduct(String id, String name, double price, double size) {
        super(id, name, price);
        this.size = size;
    }

    @Override
    public void displayInfo() {
        System.out.println("Digital Product | ID: " + id +
                " | Name: " + name +
                " | Price: " + price +
                " | Size: " + size + " MB");
    }
}