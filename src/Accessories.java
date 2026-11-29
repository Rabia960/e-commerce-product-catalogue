
public class Accessories implements Discountable {

    private String name;
    private double price;
    private double discountRate;

    // Constructor
    public Accessories(String name, double price,
                       double discountRate) {
        this.name = name;
        this.price = price;
        this.discountRate = discountRate;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public double calculateDiscount() {
        return price * discountRate / 100;
    }

    @Override
    public double getFinalPrice() {
        return price - calculateDiscount();
    }
}
