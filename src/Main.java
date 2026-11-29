public class Main {
    public static void main(String[] args) {
        // 1. Mixed Cart accepting any Discountable product
        Cart<Discountable> mixedCart = new Cart<>();
        mixedCart.addItem(new Electronics("Laptop", 1200.00, 10.0));
        mixedCart.addItem(new Clothing("Winter Jacket", 150.00, 20.0));
        mixedCart.addItem(new Books("Effective Java", 45.00, 15.0));
        mixedCart.addItem(new Accessories("Smart Watch Band", 30.00, 5.0));

        System.out.println("\n=== Mixed Cart ===");
        mixedCart.checkout();

        // 2. Single-Category Cart proving bounded generic type safety
        Cart<Electronics> electronicsCart = new Cart<>();
        electronicsCart.addItem(new Electronics("Headphones", 200.00, 15.0));
        electronicsCart.addItem(new Electronics("Mechanical Keyboard", 120.00, 10.0));
        // electronicsCart.addItem(new Books("Clean Code", 40.00, 10.0)); // Compile-time error!

        System.out.println("\n=== Electronics-Only Cart ===");
        electronicsCart.checkout();
    }
}