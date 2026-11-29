
import java.util.ArrayList;

public class Cart<T extends Discountable> {

    private ArrayList<T> products = new ArrayList<>();

    // Add product to cart
    public void addProduct(T product) {
        products.add(product);
        System.out.println(product.getName() + " added to cart.");
    }

    // Remove product from cart
    public void removeProduct(int index) {
        if (index >= 0 && index < products.size()) {
            System.out.println(
                products.get(index).getName() + " removed."
            );
            products.remove(index);
        } else {
            System.out.println("Invalid product index.");
        }
    }

    // Display cart products
    public void displayCart() {

        System.out.println("\n========== SHOPPING CART ==========");

        if (products.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        for (T product : products) {

            System.out.println("\nProduct: " + product.getName());
            System.out.println("Original Price: Rs. " + product.getPrice());
            System.out.println("Discount: Rs. " + product.calculateDiscount());
            System.out.println("Final Price: Rs. " + product.getFinalPrice());
        }

        System.out.println("\nTotal Discount: Rs. " + getTotalDiscount());
        System.out.println("Total Amount: Rs. " + getTotal());
    }

    // Calculate total discount
    public double getTotalDiscount() {

        double discount = 0;

        for (T product : products) {
            discount += product.calculateDiscount();
        }

        return discount;
    }

    // Calculate final cart amount
    public double getTotal() {

        double total = 0;

        for (T product : products) {
            total += product.getFinalPrice();
        }

        return total;
    }

    // Clear cart
    public void clearCart() {
        products.clear();
        System.out.println("Cart cleared successfully.");
    }
}
