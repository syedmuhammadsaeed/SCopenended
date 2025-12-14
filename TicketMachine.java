import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.util.List;

/**
 * Main Ticket Machine GUI Application
 * Features a modern gradient design inspired by bookkaru.com
 */
public class TicketMachine extends JFrame {
    // Color scheme inspired by bookkaru.com
    private static final Color PRIMARY_DARK = new Color(2, 54, 105); // #023669
    private static final Color PRIMARY_LIGHT = new Color(13, 110, 253); // #0d6efd
    private static final Color ACCENT_TEAL = new Color(32, 201, 151); // #20c997
    private static final Color ACCENT_PURPLE = new Color(111, 66, 193); // #6f42c1
    private static final Color BACKGROUND = new Color(15, 23, 42); // Dark background
    private static final Color CARD_BG = new Color(30, 41, 59); // Card background
    private static final Color TEXT_PRIMARY = new Color(248, 250, 252); // Light text
    private static final Color TEXT_SECONDARY = new Color(148, 163, 184); // Gray text

    private Database db;
    private JPanel mainPanel;
    private JPanel ticketPanel;
    private JLabel totalLabel;
    private JLabel userLabel;
    private double currentTotal = 0;
    private Ticket selectedTicket = null;
    private int quantity = 1;
    private User currentUser; // Current logged-in user

    public TicketMachine(User user) {
        this.currentUser = user;
        db = Database.getInstance();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Ticket Vending Machine");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create main panel with gradient background
        mainPanel = new GradientPanel();
        mainPanel.setLayout(new BorderLayout(20, 20));
        mainPanel.setBorder(new EmptyBorder(30, 30, 30, 30));

        // Add header
        mainPanel.add(createHeader(), BorderLayout.NORTH);

        // Add ticket selection area
        mainPanel.add(createTicketArea(), BorderLayout.CENTER);

        // Add footer with total and actions
        mainPanel.add(createFooter(), BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    /**
     * Create header panel
     */
    private JPanel createHeader() {
        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("🎫 Smart Ticket Vending Machine");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        titleLabel.setForeground(TEXT_PRIMARY);

        JLabel subtitleLabel = new JLabel("Select your ticket and complete purchase");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitleLabel.setForeground(TEXT_SECONDARY);

        // User welcome label
        userLabel = new JLabel("👤 Welcome, " + currentUser.getUsername());
        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        userLabel.setForeground(ACCENT_TEAL);

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.add(titleLabel);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitleLabel);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(userLabel);

        header.add(titlePanel, BorderLayout.WEST);

        // Add logout and admin buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setOpaque(false);

        JButton logoutBtn = createStyledButton("Logout", new Color(239, 68, 68));
        logoutBtn.addActionListener(e -> logout());

        JButton adminBtn = createStyledButton("Admin Panel", ACCENT_PURPLE);
        adminBtn.addActionListener(e -> openAdminPanel());

        buttonPanel.add(logoutBtn);
        buttonPanel.add(adminBtn);
        header.add(buttonPanel, BorderLayout.EAST);

        return header;
    }

    /**
     * Create ticket selection area
     */
    private JPanel createTicketArea() {
        JPanel container = new JPanel(new BorderLayout(20, 20));
        container.setOpaque(false);

        // Ticket grid
        ticketPanel = new JPanel(new GridLayout(0, 2, 20, 20));
        ticketPanel.setOpaque(false);

        List<Ticket> tickets = db.getAllTickets();
        for (Ticket ticket : tickets) {
            ticketPanel.add(createTicketCard(ticket));
        }

        JScrollPane scrollPane = new JScrollPane(ticketPanel);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);

        container.add(scrollPane, BorderLayout.CENTER);

        return container;
    }

    /**
     * Create individual ticket card
     */
    private JPanel createTicketCard(Ticket ticket) {
        JPanel card = new RoundedPanel(20, CARD_BG);
        card.setLayout(new BorderLayout(15, 15));
        card.setBorder(new EmptyBorder(20, 20, 20, 20));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Title and price
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);

        JLabel nameLabel = new JLabel(ticket.getName());
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        nameLabel.setForeground(TEXT_PRIMARY);

        JLabel priceLabel = new JLabel("Rs. " + String.format("%.2f", ticket.getPrice()));
        priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        priceLabel.setForeground(ACCENT_TEAL);

        topPanel.add(nameLabel, BorderLayout.WEST);
        topPanel.add(priceLabel, BorderLayout.EAST);

        // Description
        JLabel descLabel = new JLabel("<html>" + ticket.getDescription() + "</html>");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        descLabel.setForeground(TEXT_SECONDARY);

        // Select button
        JButton selectBtn = createStyledButton("Select Ticket", PRIMARY_LIGHT);
        selectBtn.addActionListener(e -> selectTicket(ticket));

        card.add(topPanel, BorderLayout.NORTH);
        card.add(descLabel, BorderLayout.CENTER);
        card.add(selectBtn, BorderLayout.SOUTH);

        // Hover effect
        card.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                card.setBackground(new Color(51, 65, 85));
            }

            public void mouseExited(MouseEvent e) {
                card.setBackground(CARD_BG);
            }
        });

        return card;
    }

    /**
     * Select a ticket
     */
    private void selectTicket(Ticket ticket) {
        selectedTicket = ticket;

        // Show quantity dialog
        String input = JOptionPane.showInputDialog(this,
                "Enter quantity for " + ticket.getName() + ":", "1");

        if (input != null && !input.trim().isEmpty()) {
            try {
                quantity = Integer.parseInt(input.trim());
                if (quantity > 0) {
                    currentTotal = ticket.getPrice() * quantity;
                    updateTotal();
                    showPurchaseDialog();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Please enter a valid quantity!", "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a valid number!", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Show purchase confirmation dialog
     */
    private void showPurchaseDialog() {
        JDialog dialog = new JDialog(this, "Complete Purchase", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new GradientPanel();
        panel.setLayout(new BorderLayout(20, 20));
        panel.setBorder(new EmptyBorder(30, 30, 30, 30));

        // Purchase details
        JPanel detailsPanel = new JPanel();
        detailsPanel.setOpaque(false);
        detailsPanel.setLayout(new BoxLayout(detailsPanel, BoxLayout.Y_AXIS));

        addDetailLabel(detailsPanel, "Ticket:", selectedTicket.getName());
        addDetailLabel(detailsPanel, "Quantity:", String.valueOf(quantity));
        addDetailLabel(detailsPanel, "Unit Price:", "Rs. " + String.format("%.2f", selectedTicket.getPrice()));
        addDetailLabel(detailsPanel, "Total Amount:", "Rs. " + String.format("%.2f", currentTotal));

        panel.add(detailsPanel, BorderLayout.CENTER);

        // Payment buttons
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        buttonPanel.setOpaque(false);

        JButton cashBtn = createStyledButton("💵 Cash", ACCENT_TEAL);
        cashBtn.addActionListener(e -> {
            completePurchase("Cash");
            dialog.dispose();
        });

        JButton cardBtn = createStyledButton("💳 Card", PRIMARY_LIGHT);
        cardBtn.addActionListener(e -> {
            completePurchase("Card");
            dialog.dispose();
        });

        JButton mobileBtn = createStyledButton("📱 Mobile Wallet", ACCENT_PURPLE);
        mobileBtn.addActionListener(e -> {
            completePurchase("Mobile Wallet");
            dialog.dispose();
        });

        JButton cancelBtn = createStyledButton("❌ Cancel", new Color(220, 38, 38));
        cancelBtn.addActionListener(e -> dialog.dispose());

        buttonPanel.add(cashBtn);
        buttonPanel.add(cardBtn);
        buttonPanel.add(mobileBtn);
        buttonPanel.add(cancelBtn);

        panel.add(buttonPanel, BorderLayout.SOUTH);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    /**
     * Complete the purchase
     */
    private void completePurchase(String paymentMethod) {
        Transaction transaction = new Transaction(
                selectedTicket.getId(),
                selectedTicket.getName(),
                quantity,
                currentTotal,
                paymentMethod);

        // Add transaction with username
        db.addTransaction(transaction, currentUser.getUsername());

        // Show success message
        JOptionPane.showMessageDialog(this,
                String.format("<html><center><h2>✅ Purchase Successful!</h2>" +
                        "<p>Transaction ID: %s</p>" +
                        "<p>Ticket: %s x %d</p>" +
                        "<p>Amount Paid: Rs. %.2f</p>" +
                        "<p>Payment Method: %s</p>" +
                        "<p>User: %s</p></center></html>",
                        transaction.getTransactionId(),
                        selectedTicket.getName(),
                        quantity,
                        currentTotal,
                        paymentMethod,
                        currentUser.getUsername()),
                "Success",
                JOptionPane.INFORMATION_MESSAGE);

        // Reset
        selectedTicket = null;
        quantity = 1;
        currentTotal = 0;
        updateTotal();
    }

    /**
     * Create footer panel
     */
    private JPanel createFooter() {
        JPanel footer = new JPanel(new BorderLayout(20, 0));
        footer.setOpaque(false);

        totalLabel = new JLabel("Total: Rs. 0.00");
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        totalLabel.setForeground(ACCENT_TEAL);

        JButton resetBtn = createStyledButton("🔄 Reset", new Color(239, 68, 68));
        resetBtn.addActionListener(e -> {
            selectedTicket = null;
            quantity = 1;
            currentTotal = 0;
            updateTotal();
        });

        footer.add(totalLabel, BorderLayout.WEST);
        footer.add(resetBtn, BorderLayout.EAST);

        return footer;
    }

    /**
     * Update total display
     */
    private void updateTotal() {
        totalLabel.setText(String.format("Total: Rs. %.2f", currentTotal));
    }

    /**
     * Add detail label to panel
     */
    private void addDetailLabel(JPanel panel, String label, String value) {
        JPanel row = new JPanel(new BorderLayout());
        row.setOpaque(false);
        row.setBorder(new EmptyBorder(5, 0, 5, 0));

        JLabel labelComp = new JLabel(label);
        labelComp.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        labelComp.setForeground(TEXT_SECONDARY);

        JLabel valueComp = new JLabel(value);
        valueComp.setFont(new Font("Segoe UI", Font.BOLD, 16));
        valueComp.setForeground(TEXT_PRIMARY);

        row.add(labelComp, BorderLayout.WEST);
        row.add(valueComp, BorderLayout.EAST);

        panel.add(row);
    }

    /**
     * Open admin panel
     */
    private void openAdminPanel() {
        // Prompt for admin password
        JPasswordField passwordField = new JPasswordField();
        int option = JOptionPane.showConfirmDialog(this,
                passwordField,
                "Enter Admin Password",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);

        if (option == JOptionPane.OK_OPTION) {
            String password = new String(passwordField.getPassword());
            if (db.verifyAdminPassword(password)) {
                new AdminPanel(this);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Incorrect admin password!",
                        "Access Denied",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Logout current user
     */
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to logout?",
                "Confirm Logout",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            new LoginScreen();
        }
    }

    /**
     * Create styled button
     */
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                if (getModel().isPressed()) {
                    g2.setColor(bgColor.darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(bgColor.brighter());
                } else {
                    g2.setColor(bgColor);
                }

                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.dispose();

                super.paintComponent(g);
            }
        };

        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(150, 45));

        return button;
    }

    /**
     * Main method - now starts with LoginScreen
     */
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> new LoginScreen());
    }
}

/**
 * Custom panel with gradient background
 */
class GradientPanel extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING,
                RenderingHints.VALUE_RENDER_QUALITY);

        int w = getWidth();
        int h = getHeight();

        Color color1 = new Color(15, 23, 42);
        Color color2 = new Color(30, 41, 59);

        GradientPaint gp = new GradientPaint(0, 0, color1, w, h, color2);
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, w, h);
    }
}

/**
 * Custom rounded panel
 */
class RoundedPanel extends JPanel {
    private int cornerRadius;
    private Color bgColor;

    public RoundedPanel(int radius, Color bg) {
        super();
        this.cornerRadius = radius;
        this.bgColor = bg;
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(bgColor);
        g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(),
                cornerRadius, cornerRadius));
        g2.dispose();
    }
}
