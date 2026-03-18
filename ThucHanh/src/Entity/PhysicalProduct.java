package Entity;

public class PhysicalProduct implements Product {
    private String id;
    private String name;
    private double price;

    public PhysicalProduct(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public void displayInfo() {
        System.out.println("Thong tin san pham la "+id +name +price);
    }
}
