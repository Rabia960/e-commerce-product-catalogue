import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;

public class CatalogGUI extends JFrame {

    private Cart<Discountable> cart = new Cart<>();

    private ArrayList<Discountable> products = new ArrayList<>();

    private DefaultListModel<Discountable> cartModel =
            new DefaultListModel<>();

    private JList<Discountable> cartList =
            new JList<>(cartModel);

    private JPanel productPanel;

    private JLabel itemCountLabel;
    private JLabel originalLabel;
    private JLabel discountLabel;
    private JLabel totalLabel;

    private final Color DARK = new Color(25, 35, 55);
    private final Color BLUE = new Color(55, 110, 220);
    private final Color BACKGROUND = new Color(245, 247, 251);
    private final Color GREEN = new Color(30, 145, 90);

    public CatalogGUI() {

        setTitle("E-Commerce Product Catalog");
        setSize(1150, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initializeProducts();
        createInterface();
        displayProducts("All");
    }

    // Initialize products
    private void initializeProducts() {

        products.add(new Electronics("Laptop", 50000, 10));
        products.add(new Electronics("Smartphone", 25000, 8));
        products.add(new Electronics("Headphones", 3000, 15));

        products.add(new Clothing("T-Shirt", 1000, 10));
        products.add(new Clothing("Jeans", 2000, 15));
        products.add(new Clothing("Jacket", 3500, 20));

        products.add(new Books("Java Programming", 800, 5));
        products.add(new Books("Python Basics", 600, 10));
        products.add(new Books("Clean Code", 950, 12));

        products.add(new Accessories("Watch", 2000, 15));
        products.add(new Accessories("Backpack", 1500, 10));
        products.add(new Accessories("Sunglasses", 1200, 8));
    }

    // Create GUI
    private void createInterface() {

        setLayout(new BorderLayout());

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(DARK);
        header.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel heading = new JLabel("SHOPIFY");
        heading.setFont(new Font("Arial", Font.BOLD, 27));
        heading.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
                "Your one-stop online shopping catalog"
        );
        subtitle.setForeground(Color.LIGHT_GRAY);

        JPanel titlePanel = new JPanel(new GridLayout(2, 1));
        titlePanel.setOpaque(false);
        titlePanel.add(heading);
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);

        itemCountLabel = new JLabel("Cart: 0 items");
        itemCountLabel.setForeground(Color.WHITE);
        itemCountLabel.setFont(new Font("Arial", Font.BOLD, 16));

        header.add(itemCountLabel, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // Main area
        JPanel main = new JPanel(new BorderLayout(20, 10));
        main.setBackground(BACKGROUND);
        main.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Product catalog
        JPanel catalog = new JPanel(new BorderLayout(10, 15));
        catalog.setBackground(BACKGROUND);

        JLabel catalogTitle = new JLabel("Explore Products");
        catalogTitle.setFont(new Font("Arial", Font.BOLD, 23));

        catalog.add(catalogTitle, BorderLayout.NORTH);

        // Category filters
        JPanel filters = new JPanel(
                new FlowLayout(FlowLayout.LEFT)
        );
        filters.setBackground(BACKGROUND);

        String[] categories = {
                "All", "Electronics", "Clothing",
                "Books", "Accessories"
        };

        for (String category : categories) {

            JButton button = new JButton(category);
            button.setFocusPainted(false);

            button.addActionListener(
                    e -> displayProducts(category)
            );

            filters.add(button);
        }

        catalog.add(filters, BorderLayout.CENTER);

        // Product cards
        productPanel = new JPanel(
                new GridLayout(0, 2, 15, 15)
        );
        productPanel.setBackground(BACKGROUND);

        JScrollPane productScroll = new JScrollPane(productPanel);
        productScroll.setBorder(null);
        productScroll.getVerticalScrollBar().setUnitIncrement(15);

        catalog.add(productScroll, BorderLayout.SOUTH);

        // Shopping cart
        JPanel cartPanel = new JPanel(new BorderLayout(10, 12));
        cartPanel.setBackground(Color.WHITE);

        cartPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 225, 235)
                        ),
                        new EmptyBorder(15, 15, 15, 15)
                )
        );

        cartPanel.setPreferredSize(new Dimension(330, 0));

        JLabel cartTitle = new JLabel("Your Shopping Cart");
        cartTitle.setFont(new Font("Arial", Font.BOLD, 19));

        cartPanel.add(cartTitle, BorderLayout.NORTH);

        cartList.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        cartList.setFixedCellHeight(55);

        cartList.setCellRenderer((list, value, index,
                                  selected, focused) -> {

            JPanel item = new JPanel(new BorderLayout());

            item.setBackground(
                    selected ? new Color(220, 232, 255)
                              : Color.WHITE
            );

            item.setBorder(new EmptyBorder(8, 8, 8, 8));

            JLabel name = new JLabel(value.getName());
            name.setFont(new Font("Arial", Font.BOLD, 13));

            JLabel price = new JLabel(
                    String.format(
                            "Rs. %.2f", value.getFinalPrice()
                    )
            );

            item.add(name, BorderLayout.CENTER);
            item.add(price, BorderLayout.EAST);

            return item;
        });

        JScrollPane cartScroll = new JScrollPane(cartList);
        cartPanel.add(cartScroll, BorderLayout.CENTER);

        // Cart summary
        JPanel bottom = new JPanel(new GridLayout(0, 1, 8, 8));
        bottom.setBackground(Color.WHITE);

        originalLabel = new JLabel("Original Total: Rs. 0.00");
        discountLabel = new JLabel("Total Discount: Rs. 0.00");
        totalLabel = new JLabel("Final Total: Rs. 0.00");

        totalLabel.setFont(
                new Font("Arial", Font.BOLD, 18)
        );
        totalLabel.setForeground(GREEN);

        JButton removeButton = new JButton("Remove Selected");
        JButton clearButton = new JButton("Clear Cart");
        JButton checkoutButton = new JButton("Checkout");

        checkoutButton.setBackground(BLUE);
        checkoutButton.setForeground(Color.WHITE);
        checkoutButton.setFocusPainted(false);

        removeButton.addActionListener(e -> removeProduct());
        clearButton.addActionListener(e -> clearCart());
        checkoutButton.addActionListener(e -> checkout());

        bottom.add(originalLabel);
        bottom.add(discountLabel);
        bottom.add(totalLabel);
        bottom.add(removeButton);
        bottom.add(clearButton);
        bottom.add(checkoutButton);

        cartPanel.add(bottom, BorderLayout.SOUTH);

        main.add(catalog, BorderLayout.CENTER);
        main.add(cartPanel, BorderLayout.EAST);

        add(main, BorderLayout.CENTER);
    }

    // Display products by category
    private void displayProducts(String category) {

        productPanel.removeAll();

        for (Discountable product : products) {

            boolean matches =
                    category.equals("All")
                    || (category.equals("Electronics")
                        && product instanceof Electronics)
                    || (category.equals("Clothing")
                        && product instanceof Clothing)
                    || (category.equals("Books")
                        && product instanceof Books)
                    || (category.equals("Accessories")
                        && product instanceof Accessories);

            if (matches) {
                productPanel.add(createProductCard(product));
            }
        }

        productPanel.revalidate();
        productPanel.repaint();
    }

    // Create product card
    private JPanel createProductCard(Discountable product) {

        JPanel card = new JPanel(new GridLayout(0, 1, 6, 6));

        card.setBackground(Color.WHITE);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 225, 235)
                        ),
                        new EmptyBorder(12, 12, 12, 12)
                )
        );

        JLabel name = new JLabel(product.getName());
        name.setFont(new Font("Arial", Font.BOLD, 17));

        JLabel price = new JLabel(
                String.format(
                        "Original Price: Rs. %.2f",
                        product.getPrice()
                )
        );

        JLabel discount = new JLabel(
                String.format(
                        "Discount: Rs. %.2f",
                        product.calculateDiscount()
                )
        );

        JLabel finalPrice = new JLabel(
                String.format(
                        "Final Price: Rs. %.2f",
                        product.getFinalPrice()
                )
        );

        finalPrice.setForeground(GREEN);
        finalPrice.setFont(new Font("Arial", Font.BOLD, 14));

        JButton addButton = new JButton("Add to Cart");

        addButton.setBackground(BLUE);
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);

        addButton.addActionListener(
                e -> addProduct(product)
        );

        card.add(name);
        card.add(price);
        card.add(discount);
        card.add(finalPrice);
        card.add(addButton);

        return card;
    }

    // Add product using generic Cart
    private void addProduct(Discountable product) {

        cart.addItem(product);
        cartModel.addElement(product);

        updateCart();
    }

    // Remove selected product
    private void removeProduct() {

        int index = cartList.getSelectedIndex();

        if (index == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a product to remove."
            );

            return;
        }

        Discountable selected = cartModel.getElementAt(index);

        cart.removeItem(selected);
        cartModel.remove(index);

        updateCart();
    }

    // Clear all products
    private void clearCart() {

        for (Discountable item :
                new ArrayList<>(cart.getItems())) {

            cart.removeItem(item);
        }

        cartModel.clear();

        updateCart();
    }

    // Update cart totals
    private void updateCart() {

        originalLabel.setText(
                String.format(
                        "Original Total: Rs. %.2f",
                        cart.getTotalOriginalPrice()
                )
        );

        discountLabel.setText(
                String.format(
                        "Total Discount: Rs. %.2f",
                        cart.getTotalDiscount()
                )
        );

        totalLabel.setText(
                String.format(
                        "Final Total: Rs. %.2f",
                        cart.getTotalOriginalPrice()
                        - cart.getTotalDiscount()
                )
        );

        itemCountLabel.setText(
                "Cart: " + cartModel.size() + " items"
        );

        cartList.repaint();
    }

    // Checkout
    private void checkout() {

        if (cart.getItems().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Your shopping cart is empty!"
            );

            return;
        }

        double total =
                cart.getTotalOriginalPrice()
                - cart.getTotalDiscount();

        StringBuilder receipt = new StringBuilder();

        receipt.append("ORDER SUMMARY\n\n");

        for (Discountable item : cart.getItems()) {

            receipt.append(item.getName())
                    .append(" - Rs. ")
                    .append(String.format(
                            "%.2f", item.getFinalPrice()
                    ))
                    .append("\n");
        }

        receipt.append("\nTotal Discount: Rs. ")
                .append(String.format(
                        "%.2f", cart.getTotalDiscount()
                ));

        receipt.append("\nFinal Amount: Rs. ")
                .append(String.format("%.2f", total));

        JOptionPane.showMessageDialog(
                this,
                receipt.toString(),
                "Checkout Successful",
                JOptionPane.INFORMATION_MESSAGE
        );

        clearCart();
    }
}
