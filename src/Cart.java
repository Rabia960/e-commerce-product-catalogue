import java.util.ArrayList;
import java.util.List;

public class Cart<T extends Discountable> {
    private List<T> items = new ArrayList<>();

    public void addItem(T item) {
        items.add(item);
        System.out.println("Added: " + item.getName());
    }

    public void removeItem(T item) {
        items.remove(item);
        System.out.println("Removed: " + item.getName());
    }

    public List<T> getItems() {
        return items;
    }

    public double getTotalOriginalPrice() {
        double total = 0.0;
        for (T item : items) {
            total += item.getPrice();
        }
        return total;
    }

    public double getTotalDiscount() {
        double totalDiscount = 0.0;
        for (T item : items) {
            totalDiscount += item.calculateDiscount();
        }
        return totalDiscount;
    }

    public double checkout() {
        double finalTotal = 0.0;
        System.out.println("\n--- Checkout Receipt ---");
        for (T item : items) {
            System.out.printf("%s | Original: $%.2f | Discount: -$%.2f | Final: $%.2f%n",
                    item.getName(),
                    item.getPrice(),
                    item.calculateDiscount(),
                    item.getFinalPrice());
            finalTotal += item.getFinalPrice();
        }
        System.out.println("------------------------");
        System.out.printf("Total Savings: $%.2f%n", getTotalDiscount());
        System.out.printf("Total Due:     $%.2f%n", finalTotal);
        return finalTotal;
    }
}