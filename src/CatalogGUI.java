
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;

public class CatalogGUI extends JFrame {

    private final Cart<Discountable> cart = new Cart<>();
    private final ArrayList<Discountable> products = new ArrayList<>();

    private final DefaultListModel<Discountable> cartModel =
            new DefaultListModel<>();

    private final JList<Discountable> cartList =
            new JList<>(cartModel);

    private JPanel productPanel;

    private JLabel itemCountLabel;
    private JLabel originalLabel;
    private JLabel discountLabel;
    private JLabel totalLabel;

    // Theme colours
    private final Color NAVY = new Color(24, 35, 58);
    private final Color BLUE = new Color(55, 105, 210);
    private final Color BACKGROUND = new Color(245, 247, 251);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = new Color(40, 48, 65);
    private final Color MUTED = new Color(115, 125, 145);
    private final Color GREEN = new Color(25, 145, 95);
    private final Color BORDER = new Color(225, 229, 237);

    public CatalogGUI() {
        setTitle("Shopify | E-Commerce Product Catalogue");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setSize(1350, 850);
        setMinimumSize(new Dimension(1100, 720));
        setLocationRelativeTo(null);

        initializeProducts();
        createInterface();
        displayProducts("All");
    }

    // Add sample products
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

    // Main interface
    private void createInterface() {

        setLayout(new BorderLayout());

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(20, 30, 20, 30));

        JPanel brandPanel = new JPanel();
        brandPanel.setLayout(new BoxLayout(brandPanel, BoxLayout.Y_AXIS));
        brandPanel.setOpaque(false);

        JLabel brand = new JLabel("SHOPIFY");
        brand.setFont(new Font("SansSerif", Font.BOLD, 27));
        brand.setForeground(WHITE);

        JLabel tagline = new JLabel(
                "Your one-stop online shopping destination"
        );
        tagline.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tagline.setForeground(new Color(195, 205, 225));

        brandPanel.add(brand);
        brandPanel.add(Box.createVerticalStrut(5));
        brandPanel.add(tagline);

        itemCountLabel = new JLabel("0 ITEMS IN CART");
        itemCountLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        itemCountLabel.setForeground(WHITE);

        header.add(brandPanel, BorderLayout.WEST);
        header.add(itemCountLabel, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // MAIN CONTENT
        JPanel main = new JPanel(new BorderLayout(22, 0));
        main.setBackground(BACKGROUND);
        main.setBorder(new EmptyBorder(24, 25, 24, 25));

        // LEFT: PRODUCT CATALOGUE
        JPanel catalog = new JPanel(new BorderLayout(0, 18));
        catalog.setBackground(BACKGROUND);

        // Catalogue heading
        JPanel catalogTop = new JPanel();
        catalogTop.setLayout(new BoxLayout(catalogTop, BoxLayout.Y_AXIS));
        catalogTop.setBackground(BACKGROUND);

        JLabel catalogTitle = new JLabel("Explore Products");
        catalogTitle.setFont(new Font("SansSerif", Font.BOLD, 25));
        catalogTitle.setForeground(TEXT);

        JLabel catalogSubtitle = new JLabel(
                "Browse our collection and find something you love."
        );
        catalogSubtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        catalogSubtitle.setForeground(MUTED);

        catalogTop.add(catalogTitle);
        catalogTop.add(Box.createVerticalStrut(5));
        catalogTop.add(catalogSubtitle);
        catalogTop.add(Box.createVerticalStrut(18));

        // Category filters
        JPanel filters = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        filters.setBackground(BACKGROUND);

        String[] categories = {
                "All", "Electronics", "Clothing", "Books", "Accessories"
        };

        for (String category : categories) {

            JButton button = new JButton(category);
            styleFilterButton(button, category.equals("All"));

            button.addActionListener(e -> {
                for (Component component : filters.getComponents()) {
                    if (component instanceof JButton) {
                        JButton filterButton = (JButton) component;
                        boolean selected =
                                filterButton.getText().equals(category);
                        styleFilterButton(filterButton, selected);
                    }
                }

                displayProducts(category);
            });

            filters.add(button);
        }

        catalogTop.add(filters);

        catalog.add(catalogTop, BorderLayout.NORTH);

        // Product grid
        productPanel = new JPanel(new GridLayout(0, 2, 16, 16));
        productPanel.setBackground(BACKGROUND);
        productPanel.setBorder(new EmptyBorder(2, 2, 10, 2));

        JScrollPane productScroll = new JScrollPane(productPanel);
        productScroll.setBorder(null);
        productScroll.getViewport().setBackground(BACKGROUND);
        productScroll.getVerticalScrollBar().setUnitIncrement(18);
        productScroll.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        catalog.add(productScroll, BorderLayout.CENTER);

        // RIGHT: SHOPPING CART
        JPanel cartPanel = new JPanel(new BorderLayout(0, 15));
        cartPanel.setBackground(WHITE);
        cartPanel.setPreferredSize(new Dimension(330, 0));

        cartPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        new EmptyBorder(20, 18, 18, 18)
                )
        );

        JLabel cartTitle = new JLabel("Shopping Cart");
        cartTitle.setFont(new Font("SansSerif", Font.BOLD, 21));
        cartTitle.setForeground(TEXT);

        JLabel cartSubtitle = new JLabel("Your selected products");
        cartSubtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));
        cartSubtitle.setForeground(MUTED);

        JPanel cartHeading = new JPanel();
        cartHeading.setLayout(new BoxLayout(cartHeading, BoxLayout.Y_AXIS));
        cartHeading.setBackground(WHITE);

        cartHeading.add(cartTitle);
        cartHeading.add(Box.createVerticalStrut(5));
        cartHeading.add(cartSubtitle);

        cartPanel.add(cartHeading, BorderLayout.NORTH);

        // Cart list
        cartList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        cartList.setFixedCellHeight(65);
        cartList.setBackground(WHITE);
        cartList.setBorder(null);

        cartList.setCellRenderer((list, value, index, selected, focused) -> {

            JPanel item = new JPanel(new BorderLayout(8, 4));
            item.setBackground(
                    selected ? new Color(232, 239, 255) : WHITE
            );
            item.setBorder(new EmptyBorder(10, 8, 10, 8));

            JLabel name = new JLabel(value.getName());
            name.setFont(new Font("SansSerif", Font.BOLD, 13));
            name.setForeground(TEXT);

            JLabel price = new JLabel(
                    String.format("Rs. %.2f", value.getFinalPrice())
            );
            price.setFont(new Font("SansSerif", Font.BOLD, 12));
            price.setForeground(GREEN);

            item.add(name, BorderLayout.CENTER);
            item.add(price, BorderLayout.EAST);

            return item;
        });

        JScrollPane cartScroll = new JScrollPane(cartList);
        cartScroll.setBorder(
                BorderFactory.createMatteBorder(1, 0, 1, 0, BORDER)
        );

        cartPanel.add(cartScroll, BorderLayout.CENTER);

        // Cart summary
        JPanel bottom = new JPanel();
        bottom.setLayout(new BoxLayout(bottom, BoxLayout.Y_AXIS));
        bottom.setBackground(WHITE);
        bottom.setBorder(new EmptyBorder(12, 0, 0, 0));

        originalLabel = createSummaryLabel("Original Total: Rs. 0.00");
        discountLabel = createSummaryLabel("Total Discount: Rs. 0.00");

        totalLabel = createSummaryLabel("Final Total: Rs. 0.00");
        totalLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        totalLabel.setForeground(GREEN);

        bottom.add(originalLabel);
        bottom.add(Box.createVerticalStrut(10));
        bottom.add(discountLabel);
        bottom.add(Box.createVerticalStrut(15));
        bottom.add(new JSeparator());
        bottom.add(Box.createVerticalStrut(15));
        bottom.add(totalLabel);
        bottom.add(Box.createVerticalStrut(20));

        JButton removeButton = new JButton("Remove Selected");
        JButton clearButton = new JButton("Clear Cart");
        JButton checkoutButton = new JButton("Proceed to Checkout");

        styleSecondaryButton(removeButton);
        styleSecondaryButton(clearButton);
        stylePrimaryButton(checkoutButton);

        removeButton.addActionListener(e -> removeProduct());
        clearButton.addActionListener(e -> clearCart());
        checkoutButton.addActionListener(e -> checkout());

        bottom.add(removeButton);
        bottom.add(Box.createVerticalStrut(9));
        bottom.add(clearButton);
        bottom.add(Box.createVerticalStrut(9));
        bottom.add(checkoutButton);

        cartPanel.add(bottom, BorderLayout.SOUTH);

        // Combine catalogue and cart
        main.add(catalog, BorderLayout.CENTER);
        main.add(cartPanel, BorderLayout.EAST);

        add(main, BorderLayout.CENTER);
    }

    // Style category filter buttons
    private void styleFilterButton(JButton button, boolean active) {

        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(9, 16, 9, 16));
        button.setOpaque(true);

        if (active) {
            button.setBackground(BLUE);
            button.setForeground(WHITE);
        } else {
            button.setBackground(WHITE);
            button.setForeground(TEXT);
        }
    }

    // Create summary labels
    private JLabel createSummaryLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.PLAIN, 13));
        label.setForeground(TEXT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    // Style secondary buttons
    private void styleSecondaryButton(JButton button) {

        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setForeground(TEXT);
        button.setBackground(new Color(242, 244, 248));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(11, 10, 11, 10));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
    }

    // Style primary button
    private void stylePrimaryButton(JButton button) {

        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setForeground(WHITE);
        button.setBackground(BLUE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(13, 10, 13, 10));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
    }

    // Display products according to category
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

    // Create an individual product card
    private JPanel createProductCard(Discountable product) {

        JPanel card = new JPanel(new BorderLayout(0, 10));
        card.setBackground(WHITE);
        card.setPreferredSize(new Dimension(280, 205));

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        new EmptyBorder(16, 16, 16, 16)
                )
        );

        JPanel details = new JPanel();
        details.setLayout(new BoxLayout(details, BoxLayout.Y_AXIS));
        details.setBackground(WHITE);

        String category = getCategory(product);

        JLabel categoryLabel = new JLabel(category.toUpperCase());
        categoryLabel.setFont(new Font("SansSerif", Font.BOLD, 10));
        categoryLabel.setForeground(BLUE);

        JLabel name = new JLabel(product.getName());
        name.setFont(new Font("SansSerif", Font.BOLD, 17));
        name.setForeground(TEXT);

        JLabel originalPrice = new JLabel(
                String.format("Original price: Rs. %.2f", product.getPrice())
        );
        originalPrice.setFont(new Font("SansSerif", Font.PLAIN, 12));
        originalPrice.setForeground(MUTED);

        JLabel discount = new JLabel(
                String.format("You save: Rs. %.2f",
                        product.calculateDiscount())
        );
        discount.setFont(new Font("SansSerif", Font.PLAIN, 12));
        discount.setForeground(GREEN);

        JLabel finalPrice = new JLabel(
                String.format("Rs. %.2f", product.getFinalPrice())
        );
        finalPrice.setFont(new Font("SansSerif", Font.BOLD, 19));
        finalPrice.setForeground(GREEN);

        details.add(categoryLabel);
        details.add(Box.createVerticalStrut(9));
        details.add(name);
        details.add(Box.createVerticalStrut(12));
        details.add(originalPrice);
        details.add(Box.createVerticalStrut(5));
        details.add(discount);
        details.add(Box.createVerticalStrut(8));
        details.add(finalPrice);

        JButton addButton = new JButton("Add to Cart");
        stylePrimaryButton(addButton);

        addButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        addButton.addActionListener(e -> addProduct(product));

        card.add(details, BorderLayout.CENTER);
        card.add(addButton, BorderLayout.SOUTH);

        return card;
    }

    // Identify product category
    private String getCategory(Discountable product) {

        if (product instanceof Electronics) {
            return "Electronics";
        } else if (product instanceof Clothing) {
            return "Clothing";
        } else if (product instanceof Books) {
            return "Books";
        } else if (product instanceof Accessories) {
            return "Accessories";
        }

        return "Product";
    }

    // Add product to generic cart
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
                    "Please select a product to remove.",
                    "No Product Selected",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        Discountable selected = cartModel.getElementAt(index);

        cart.removeItem(selected);
        cartModel.remove(index);

        updateCart();
    }

    // Clear all cart items
    private void clearCart() {

        for (Discountable item : new ArrayList<>(cart.getItems())) {
            cart.removeItem(item);
        }

        cartModel.clear();
        updateCart();
    }

    // Update cart totals
    private void updateCart() {

        originalLabel.setText(
                String.format("Original Total: Rs. %.2f",
                        cart.getTotalOriginalPrice())
        );

        discountLabel.setText(
                String.format("Total Discount: Rs. %.2f",
                        cart.getTotalDiscount())
        );

        double finalTotal =
                cart.getTotalOriginalPrice() - cart.getTotalDiscount();

        totalLabel.setText(
                String.format("Final Total: Rs. %.2f", finalTotal)
        );

        itemCountLabel.setText(
                cartModel.size() + " ITEMS IN CART"
        );

        cartList.repaint();
    }

    // Checkout
    private void checkout() {

        if (cart.getItems().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Your shopping cart is empty!",
                    "Checkout",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        double total =
                cart.getTotalOriginalPrice() - cart.getTotalDiscount();

        StringBuilder receipt = new StringBuilder();

        receipt.append("SHOPIFY - ORDER SUMMARY\n");
        receipt.append("--------------------------------\n\n");

        for (Discountable item : cart.getItems()) {

            receipt.append(item.getName())
                    .append("\n");

            receipt.append(String.format(
                    "Original: Rs. %.2f | Discount: Rs. %.2f\n",
                    item.getPrice(),
                    item.calculateDiscount()
            ));

            receipt.append(String.format(
                    "Final: Rs. %.2f\n\n",
                    item.getFinalPrice()
            ));
        }

        receipt.append("--------------------------------\n");

        receipt.append(String.format(
                "Total Savings: Rs. %.2f\n",
                cart.getTotalDiscount()
        ));

        receipt.append(String.format(
                "Amount Payable: Rs. %.2f",
                total
        ));

        JOptionPane.showMessageDialog(
                this,
                receipt.toString(),
                "Order Summary",
                JOptionPane.INFORMATION_MESSAGE
        );

        clearCart();
    }
}
