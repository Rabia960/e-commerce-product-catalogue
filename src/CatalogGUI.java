
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Comparator;

public class CatalogGUI extends JFrame {

    private final Cart<Discountable> cart = new Cart<>();
    private final ArrayList<Discountable> products = new ArrayList<>();
    private final DefaultListModel<Discountable> cartModel =
            new DefaultListModel<>();

    private JList<Discountable> cartList;
    private JPanel productPanel;
    private JPanel cartItemsPanel;
    private CardLayout cartItemsLayout;

    private JTextField searchField;
    private JComboBox<String> sortBox;

    private JLabel itemCountLabel;
    private JLabel productCountLabel;
    private JLabel originalLabel;
    private JLabel discountLabel;
    private JLabel totalLabel;

    private String activeCategory = "All";

    // Theme
    private final Color NAVY = new Color(24, 35, 58);
    private final Color BLUE = new Color(55, 105, 210);
    private final Color BLUE_DARK = new Color(39, 83, 175);
    private final Color BACKGROUND = new Color(246, 248, 252);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = new Color(40, 48, 65);
    private final Color MUTED = new Color(120, 130, 148);
    private final Color GREEN = new Color(25, 145, 95);
    private final Color BORDER = new Color(225, 230, 239);

    public CatalogGUI() {
        setTitle("Shopify | E-Commerce Product Catalogue");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1400, 880);
        setMinimumSize(new Dimension(1100, 720));
        setLocationRelativeTo(null);

        initializeProducts();
        createInterface();
        displayProducts();
        updateCart();
    }

    // --------------------------------------------------
    // SAMPLE PRODUCTS
    // --------------------------------------------------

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

    // --------------------------------------------------
    // MAIN INTERFACE
    // --------------------------------------------------

    private void createInterface() {

        setLayout(new BorderLayout());

        add(createHeader(), BorderLayout.NORTH);

        JPanel main = new JPanel(new BorderLayout(22, 0));
        main.setBackground(BACKGROUND);
        main.setBorder(new EmptyBorder(24, 26, 24, 26));

        main.add(createCatalogue(), BorderLayout.CENTER);
        main.add(createCartPanel(), BorderLayout.EAST);

        add(main, BorderLayout.CENTER);
    }

    // --------------------------------------------------
    // HEADER
    // --------------------------------------------------

    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(20, 30, 20, 30));

        JPanel brandPanel = new JPanel();
        brandPanel.setLayout(new BoxLayout(brandPanel, BoxLayout.Y_AXIS));
        brandPanel.setOpaque(false);

        JLabel brand = new JLabel("SHOPIFY");
        brand.setFont(new Font("SansSerif", Font.BOLD, 28));
        brand.setForeground(WHITE);

        JLabel tagline = new JLabel(
                "Your one-stop online shopping destination"
        );
        tagline.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tagline.setForeground(new Color(195, 205, 225));

        brandPanel.add(brand);
        brandPanel.add(Box.createVerticalStrut(4));
        brandPanel.add(tagline);

        itemCountLabel = new JLabel("0 ITEMS IN CART");
        itemCountLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        itemCountLabel.setForeground(WHITE);

        header.add(brandPanel, BorderLayout.WEST);
        header.add(itemCountLabel, BorderLayout.EAST);

        return header;
    }

    // --------------------------------------------------
    // PRODUCT CATALOGUE
    // --------------------------------------------------

    private JPanel createCatalogue() {

        JPanel catalog = new JPanel(new BorderLayout(0, 18));
        catalog.setBackground(BACKGROUND);

        JPanel top = new JPanel();
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.setBackground(BACKGROUND);

        JLabel title = new JLabel("Explore Products");
        title.setFont(new Font("SansSerif", Font.BOLD, 26));
        title.setForeground(TEXT);

        JLabel subtitle = new JLabel(
                "Discover products and enjoy exclusive discounts."
        );
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(MUTED);

        top.add(title);
        top.add(Box.createVerticalStrut(5));
        top.add(subtitle);
        top.add(Box.createVerticalStrut(18));

        // Category filters
        JPanel filters = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        filters.setBackground(BACKGROUND);

        String[] categories = {
                "All", "Electronics", "Clothing", "Books", "Accessories"
        };

        for (String category : categories) {
            JButton button = new JButton(category);
            styleFilterButton(button, category.equals(activeCategory));

            button.addActionListener(e -> {
                activeCategory = category;
                updateFilterButtons(filters);
                displayProducts();
            });

            filters.add(button);
        }

        top.add(filters);
        top.add(Box.createVerticalStrut(16));

        // Search and sort controls
        JPanel tools = new JPanel(new BorderLayout(12, 0));
        tools.setBackground(BACKGROUND);

        searchField = new JTextField();
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 13));
        searchField.setPreferredSize(new Dimension(250, 38));
        searchField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        new EmptyBorder(8, 12, 8, 12)
                )
        );

        searchField.setToolTipText("Search products by name");

        searchField.getDocument().addDocumentListener(
                new DocumentListener() {
                    public void insertUpdate(DocumentEvent e) {
                        displayProducts();
                    }

                    public void removeUpdate(DocumentEvent e) {
                        displayProducts();
                    }

                    public void changedUpdate(DocumentEvent e) {
                        displayProducts();
                    }
                }
        );

        JPanel searchPanel = new JPanel(new BorderLayout(8, 0));
        searchPanel.setBackground(BACKGROUND);

        JLabel searchIcon = new JLabel("Search");
        searchIcon.setFont(new Font("SansSerif", Font.BOLD, 12));
        searchIcon.setForeground(MUTED);

        searchPanel.add(searchIcon, BorderLayout.WEST);
        searchPanel.add(searchField, BorderLayout.CENTER);

        sortBox = new JComboBox<>(new String[]{
                "Default order",
                "Price: Low to High",
                "Price: High to Low"
        });

        sortBox.setFont(new Font("SansSerif", Font.PLAIN, 12));
        sortBox.setBackground(WHITE);
        sortBox.setPreferredSize(new Dimension(175, 38));
        sortBox.addActionListener(e -> displayProducts());

        tools.add(searchPanel, BorderLayout.CENTER);
        tools.add(sortBox, BorderLayout.EAST);

        top.add(tools);

        catalog.add(top, BorderLayout.NORTH);

        // Product grid: GridBagLayout prevents card content being squeezed.
        productPanel = new JPanel(new GridBagLayout());
        productPanel.setBackground(BACKGROUND);
        productPanel.setBorder(new EmptyBorder(2, 2, 12, 2));

        JScrollPane scrollPane = new JScrollPane(productPanel);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(BACKGROUND);
        scrollPane.getVerticalScrollBar().setUnitIncrement(18);
        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        catalog.add(scrollPane, BorderLayout.CENTER);

        return catalog;
    }

    private void updateFilterButtons(JPanel filters) {

        for (Component component : filters.getComponents()) {
            if (component instanceof JButton) {
                JButton button = (JButton) component;
                styleFilterButton(
                        button,
                        button.getText().equals(activeCategory)
                );
            }
        }
    }

    // --------------------------------------------------
    // FILTER BUTTON STYLE
    // --------------------------------------------------

    private void styleFilterButton(JButton button, boolean active) {

        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(10, 17, 10, 17));
        button.setOpaque(true);

        if (active) {
            button.setBackground(BLUE);
            button.setForeground(WHITE);
        } else {
            button.setBackground(WHITE);
            button.setForeground(TEXT);
        }
    }

    // --------------------------------------------------
    // DISPLAY AND FILTER PRODUCTS
    // --------------------------------------------------

    private void displayProducts() {

        productPanel.removeAll();

        ArrayList<Discountable> filtered = new ArrayList<>();

        String search = searchField == null
                ? ""
                : searchField.getText().trim().toLowerCase();

        for (Discountable product : products) {

            boolean categoryMatches =
                    activeCategory.equals("All")
                    || getCategory(product).equals(activeCategory);

            boolean searchMatches =
                    product.getName().toLowerCase().contains(search);

            if (categoryMatches && searchMatches) {
                filtered.add(product);
            }
        }

        // Sorting
        if (sortBox != null) {
            String sort = (String) sortBox.getSelectedItem();

            if ("Price: Low to High".equals(sort)) {
                filtered.sort(
                        Comparator.comparingDouble(
                                Discountable::getFinalPrice
                        )
                );
            } else if ("Price: High to Low".equals(sort)) {
                filtered.sort(
                        Comparator.comparingDouble(
                                Discountable::getFinalPrice
                        ).reversed()
                );
            }
        }

        productCountLabelUpdate(filtered.size());

        if (filtered.isEmpty()) {

            JLabel empty = new JLabel("No products found.");
            empty.setFont(new Font("SansSerif", Font.BOLD, 17));
            empty.setForeground(MUTED);

            GridBagConstraints emptyConstraints =
                    new GridBagConstraints();

            emptyConstraints.gridx = 0;
            emptyConstraints.gridy = 0;
            emptyConstraints.gridwidth = 2;
            emptyConstraints.insets = new Insets(40, 10, 10, 10);

            productPanel.add(empty, emptyConstraints);

        } else {

            for (int i = 0; i < filtered.size(); i++) {

                GridBagConstraints gbc = new GridBagConstraints();

                gbc.gridx = i % 2;
                gbc.gridy = i / 2;
                gbc.weightx = 1.0;
                gbc.fill = GridBagConstraints.HORIZONTAL;
                gbc.anchor = GridBagConstraints.NORTH;
                gbc.insets = new Insets(8, 8, 8, 8);

                productPanel.add(
                        createProductCard(filtered.get(i)),
                        gbc
                );
            }

            // Filler keeps cards aligned to the top.
            GridBagConstraints filler = new GridBagConstraints();
            filler.gridx = 0;
            filler.gridy = (filtered.size() + 1) / 2;
            filler.gridwidth = 2;
            filler.weighty = 1.0;
            filler.fill = GridBagConstraints.VERTICAL;

            productPanel.add(Box.createVerticalGlue(), filler);
        }

        productPanel.revalidate();
        productPanel.repaint();
    }

    private void productCountLabelUpdate(int count) {
        if (productCountLabel != null) {
            productCountLabel.setText(count + " products");
        }
    }

    // --------------------------------------------------
    // PRODUCT CARD
    // --------------------------------------------------

    private JPanel createProductCard(Discountable product) {

        JPanel card = new JPanel(new BorderLayout(0, 12));
        card.setBackground(WHITE);
        card.setPreferredSize(new Dimension(300, 220));
        card.setMinimumSize(new Dimension(240, 220));

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        new EmptyBorder(17, 17, 17, 17)
                )
        );

        // Product details
        JPanel details = new JPanel();
        details.setLayout(new BoxLayout(details, BoxLayout.Y_AXIS));
        details.setBackground(WHITE);

        JLabel category = new JLabel(getCategory(product).toUpperCase());
        category.setFont(new Font("SansSerif", Font.BOLD, 10));
        category.setForeground(BLUE);

        JLabel name = new JLabel(product.getName());
        name.setFont(new Font("SansSerif", Font.BOLD, 18));
        name.setForeground(TEXT);

        JLabel original = new JLabel(
                String.format(
                        "Original price: Rs. %.2f",
                        product.getPrice()
                )
        );
        original.setFont(new Font("SansSerif", Font.PLAIN, 12));
        original.setForeground(MUTED);

        JLabel saving = new JLabel(
                String.format(
                        "You save: Rs. %.2f",
                        product.calculateDiscount()
                )
        );
        saving.setFont(new Font("SansSerif", Font.PLAIN, 12));
        saving.setForeground(GREEN);

        JLabel finalPrice = new JLabel(
                String.format(
                        "Rs. %.2f",
                        product.getFinalPrice()
                )
        );
        finalPrice.setFont(new Font("SansSerif", Font.BOLD, 20));
        finalPrice.setForeground(GREEN);

        details.add(category);
        details.add(Box.createVerticalStrut(7));
        details.add(name);
        details.add(Box.createVerticalStrut(13));
        details.add(original);
        details.add(Box.createVerticalStrut(5));
        details.add(saving);
        details.add(Box.createVerticalStrut(8));
        details.add(finalPrice);

        // Add button
        JButton addButton = new JButton("Add to Cart");
        stylePrimaryButton(addButton);

        addButton.addActionListener(e -> addProduct(product));

        card.add(details, BorderLayout.CENTER);
        card.add(addButton, BorderLayout.SOUTH);

        // Hover effect
        card.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                card.setBorder(
                        BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(BLUE, 1),
                                new EmptyBorder(17, 17, 17, 17)
                        )
                );
            }

            public void mouseExited(MouseEvent e) {
                card.setBorder(
                        BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(BORDER),
                                new EmptyBorder(17, 17, 17, 17)
                        )
                );
            }
        });

        return card;
    }

    private String getCategory(Discountable product) {

        if (product instanceof Electronics) {
            return "Electronics";
        }

        if (product instanceof Clothing) {
            return "Clothing";
        }

        if (product instanceof Books) {
            return "Books";
        }

        if (product instanceof Accessories) {
            return "Accessories";
        }

        return "Other";
    }

    // --------------------------------------------------
    // CART PANEL
    // --------------------------------------------------

    private JPanel createCartPanel() {

        JPanel panel = new JPanel(new BorderLayout(0, 14));
        panel.setBackground(WHITE);
        panel.setPreferredSize(new Dimension(345, 0));

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        new EmptyBorder(20, 18, 18, 18)
                )
        );

        // Cart heading
        JPanel heading = new JPanel();
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        heading.setBackground(WHITE);

        JLabel title = new JLabel("Shopping Cart");
        title.setFont(new Font("SansSerif", Font.BOLD, 21));
        title.setForeground(TEXT);

        JLabel subtitle = new JLabel("Your selected products");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));
        subtitle.setForeground(MUTED);

        heading.add(title);
        heading.add(Box.createVerticalStrut(5));
        heading.add(subtitle);

        panel.add(heading, BorderLayout.NORTH);

        // Cart list
        cartList = new JList<>(cartModel);
        cartList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        cartList.setFixedCellHeight(65);
        cartList.setBackground(WHITE);
        cartList.setCellRenderer((list, value, index, selected, focused) -> {

            JPanel item = new JPanel(new BorderLayout(5, 5));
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

        // Empty cart view
        cartItemsLayout = new CardLayout();
        cartItemsPanel = new JPanel(cartItemsLayout);
        cartItemsPanel.setBackground(WHITE);

        JScrollPane cartScroll = new JScrollPane(cartList);
        cartScroll.setBorder(
                BorderFactory.createMatteBorder(1, 0, 1, 0, BORDER)
        );

        JPanel emptyPanel = new JPanel(new GridBagLayout());
        emptyPanel.setBackground(WHITE);

        JLabel emptyLabel = new JLabel(
                "<html><div style='text-align:center;'>"
                + "<b>Your cart is empty</b><br>"
                + "<span style='color:gray;'>Add products to get started.</span>"
                + "</div></html>"
        );
        emptyLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        emptyLabel.setForeground(MUTED);

        emptyPanel.add(emptyLabel);

        cartItemsPanel.add(emptyPanel, "EMPTY");
        cartItemsPanel.add(cartScroll, "ITEMS");

        panel.add(cartItemsPanel, BorderLayout.CENTER);

        // Summary and buttons
        JPanel bottom = new JPanel();
        bottom.setLayout(new BoxLayout(bottom, BoxLayout.Y_AXIS));
        bottom.setBackground(WHITE);
        bottom.setBorder(new EmptyBorder(10, 0, 0, 0));

        originalLabel = createSummaryLabel("Original Total: Rs. 0.00");
        discountLabel = createSummaryLabel("Total Discount: Rs. 0.00");

        totalLabel = createSummaryLabel("Final Total: Rs. 0.00");
        totalLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        totalLabel.setForeground(GREEN);

        JButton removeButton = new JButton("Remove Selected");
        JButton clearButton = new JButton("Clear Cart");
        JButton checkoutButton = new JButton("Proceed to Checkout");

        styleSecondaryButton(removeButton);
        styleSecondaryButton(clearButton);
        stylePrimaryButton(checkoutButton);

        removeButton.addActionListener(e -> removeProduct());
        clearButton.addActionListener(e -> clearCart());
        checkoutButton.addActionListener(e -> checkout());

        bottom.add(originalLabel);
        bottom.add(Box.createVerticalStrut(10));
        bottom.add(discountLabel);
        bottom.add(Box.createVerticalStrut(15));
        bottom.add(new JSeparator());
        bottom.add(Box.createVerticalStrut(15));
        bottom.add(totalLabel);
        bottom.add(Box.createVerticalStrut(18));
        bottom.add(removeButton);
        bottom.add(Box.createVerticalStrut(8));
        bottom.add(clearButton);
        bottom.add(Box.createVerticalStrut(8));
        bottom.add(checkoutButton);

        panel.add(bottom, BorderLayout.SOUTH);

        return panel;
    }

    private JLabel createSummaryLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.PLAIN, 13));
        label.setForeground(TEXT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    // --------------------------------------------------
    // BUTTON STYLES
    // --------------------------------------------------

    private void stylePrimaryButton(JButton button) {

        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setForeground(WHITE);
        button.setBackground(BLUE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(12, 12, 12, 12));
        button.setOpaque(true);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));

        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(BLUE_DARK);
            }

            public void mouseExited(MouseEvent e) {
                button.setBackground(BLUE);
            }
        });
    }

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

    // --------------------------------------------------
    // CART OPERATIONS
    // --------------------------------------------------

    private void addProduct(Discountable product) {

        cart.addItem(product);
        cartModel.addElement(product);

        updateCart();

        JOptionPane.showMessageDialog(
                this,
                product.getName() + " added to your cart!",
                "Product Added",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void removeProduct() {

        int index = cartList.getSelectedIndex();

        if (index == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Select a product from your cart first.",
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

    private void clearCart() {

        if (cartModel.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Your cart is already empty."
            );
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to remove all products?",
                "Clear Cart",
                JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        cart.getItems().clear();
        cartModel.clear();

        updateCart();
    }

    // --------------------------------------------------
    // UPDATE TOTALS
    // --------------------------------------------------

    private void updateCart() {

        double original = cart.getTotalOriginalPrice();
        double discount = cart.getTotalDiscount();
        double total = original - discount;

        originalLabel.setText(
                String.format("Original Total: Rs. %.2f", original)
        );

        discountLabel.setText(
                String.format("Total Discount: Rs. %.2f", discount)
        );

        totalLabel.setText(
                String.format("Final Total: Rs. %.2f", total)
        );

        itemCountLabel.setText(
                cartModel.size() + " ITEMS IN CART"
        );

        cartItemsLayout.show(
                cartItemsPanel,
                cartModel.isEmpty() ? "EMPTY" : "ITEMS"
        );

        cartList.repaint();
    }

    // --------------------------------------------------
    // CHECKOUT
    // --------------------------------------------------

    private void checkout() {

        if (cartModel.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Your shopping cart is empty!",
                    "Checkout",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        double original = cart.getTotalOriginalPrice();
        double discount = cart.getTotalDiscount();
        double total = original - discount;

        StringBuilder receipt = new StringBuilder();

        receipt.append("SHOPIFY - ORDER SUMMARY\n");
        receipt.append("----------------------------------\n\n");

        for (Discountable item : cart.getItems()) {

            receipt.append(item.getName()).append("\n");

            receipt.append(String.format(
                    "Original: Rs. %.2f\n",
                    item.getPrice()
            ));

            receipt.append(String.format(
                    "Discount: Rs. %.2f\n",
                    item.calculateDiscount()
            ));

            receipt.append(String.format(
                    "Final: Rs. %.2f\n\n",
                    item.getFinalPrice()
            ));
        }

        receipt.append("----------------------------------\n");

        receipt.append(String.format(
                "Original Total: Rs. %.2f\n",
                original
        ));

        receipt.append(String.format(
                "Total Savings: Rs. %.2f\n",
                discount
        ));

        receipt.append(String.format(
                "Amount Payable: Rs. %.2f\n",
                total
        ));

        int choice = JOptionPane.showConfirmDialog(
                this,
                receipt.toString() + "\nConfirm this order?",
                "Checkout",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.INFORMATION_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {

            JOptionPane.showMessageDialog(
                    this,
                    "Your order has been placed successfully!",
                    "Order Confirmed",
                    JOptionPane.INFORMATION_MESSAGE
            );

            cart.getItems().clear();
            cartModel.clear();
            updateCart();
        }
    }

    // --------------------------------------------------
    // MAIN METHOD IS IN Main.java
    // --------------------------------------------------
}
