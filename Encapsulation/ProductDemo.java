abstract class Product {
    private int productId;
    private String name;
    private double price;

    public Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public abstract double calculateDiscount();
}

interface Taxable {
    double calculateTax();
    String getTaxDetails();
}

class Electronics extends Product implements Taxable {
    public Electronics(int productId, String name, double price) {
        super(productId, name, price);
    }

    public double calculateDiscount() {
        return getPrice() * 0.10;
    }

    public double calculateTax() {
        return (getPrice() - calculateDiscount()) * 0.18;
    }

    public String getTaxDetails() {
        return "Electronics Tax: 18%";
    }
}

class Clothing extends Product implements Taxable {
    public Clothing(int productId, String name, double price) {
        super(productId, name, price);
    }

    public double calculateDiscount() {
        return getPrice() * 0.20;
    }

    public double calculateTax() {
        return (getPrice() - calculateDiscount()) * 0.05;
    }

    public String getTaxDetails() {
        return "Clothing Tax: 5%";
    }
}

class Groceries extends Product {
    public Groceries(int productId, String name, double price) {
        super(productId, name, price);
    }

    public double calculateDiscount() {
        return getPrice() * 0.05;
    }
}

public class ProductDemo {
    public static void main(String[] args) {
        Product[] products = {
            new Electronics(101, "Laptop", 50000),
            new Clothing(102, "T-Shirt", 800),
            new Groceries(103, "Rice", 500)
        };

        for (Product p : products) {
            System.out.println("ID: " + p.getProductId() + ", Name: " + p.getName() + ", Price: " + p.getPrice());
            System.out.println("Discount: " + p.calculateDiscount());
            if (p instanceof Taxable) {
                Taxable t = (Taxable) p;
                System.out.println("Tax: " + t.calculateTax());
                System.out.println(t.getTaxDetails());
            }
            System.out.println();
        }
    }
}