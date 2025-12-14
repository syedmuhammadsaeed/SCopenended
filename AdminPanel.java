import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.geom.*;
import java.util.List;
import java.time.LocalDate;

/**
 * Admin Panel for managing and viewing ticket sales data
 */
public class AdminPanel extends JDialog {
    // Color scheme
    private static final Color PRIMARY_DARK = new Color(2, 54, 105);
    private static final Color PRIMARY_LIGHT = new Color(13, 110, 253);
    private static final Color ACCENT_TEAL = new Color(32, 201, 151);
    private static final Color ACCENT_PURPLE = new Color(111, 66, 193);
    private static final Color BACKGROUND = new Color(15, 23, 42);
    private static final Color CARD_BG = new Color(30, 41, 59);
    private static final Color TEXT_PRIMARY = new Color(248, 250, 252);
    private static final Color TEXT_SECONDARY = new Color(148, 163, 184);

    private Database db;
    private JTable transactionTable;
    private DefaultTableModel tableModel;
    private JLabel totalRevenueLabel;
    private JLabel totalTransactionsLabel;
    private JLabel todayRevenueLabel;

    public AdminPanel(JFrame parent) {
        super(parent, "Admin Panel - Transaction History", true);
        db = Database.getInstance();

        setSize(1000, 700);
        setLocationRelativeTo(parent);

        initializeUI();
        loadTransactions();
        updateStatistics();

        setVisible(true);
    }

    private void initializeUI() {
        JPanel mainPanel = new GradientPanel();
        mainPanel.setLayout(new BorderLayout(20, 20));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Header
        mainPanel.add(createHeader(), BorderLayout.NORTH);

        // Statistics cards
        mainPanel.add(createStatisticsPanel(), BorderLayout.CENTER);

        // Action buttons
        mainPanel.add(createActionPanel(), BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel titleLabel = new JLabel("📊 Admin Dashboard");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(TEXT_PRIMARY);

        JLabel subtitleLabel = new JLabel("Transaction History & Analytics");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(TEXT_SECONDARY);

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.add(titleLabel);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitleLabel);

        header.add(titlePanel, BorderLayout.WEST);

        return header;
    }

    private JPanel createStatisticsPanel() {
        JPanel container = new JPanel(new BorderLayout(15, 15));
        container.setOpaque(false);

        // Stats cards at top
        JPanel statsPanel = new JPanel(new GridLayout(1, 3, 15, 0));
        statsPanel.setOpaque(false);

        totalRevenueLabel = new JLabel();
        totalTransactionsLabel = new JLabel();
        todayRevenueLabel = new JLabel();

        statsPanel.add(createStatCard("💰 Total Revenue", totalRevenueLabel, ACCENT_TEAL));
        statsPanel.add(createStatCard("🎫 Total Transactions", totalTransactionsLabel, PRIMARY_LIGHT));
        statsPanel.add(createStatCard("📅 Today's Revenue", todayRevenueLabel, ACCENT_PURPLE));

        container.add(statsPanel, BorderLayout.NORTH);

        // Transaction table
        container.add(createTransactionTable(), BorderLayout.CENTER);

        return container;
    }

    private JPanel createStatCard(String title, JLabel valueLabel, Color accentColor) {
        JPanel card = new RoundedPanel(15, CARD_BG);
        card.setLayout(new BorderLayout(10, 10));
        card.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        titleLabel.setForeground(TEXT_SECONDARY);

        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        valueLabel.setForeground(accentColor);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    private JScrollPane createTransactionTable() {
        String[] columns = { "Transaction ID", "Ticket", "Quantity", "Amount", "Payment Method", "Date & Time" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        transactionTable = new JTable(tableModel);
        transactionTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        transactionTable.setRowHeight(35);
        transactionTable.setBackground(CARD_BG);
        transactionTable.setForeground(TEXT_PRIMARY);
        transactionTable.setGridColor(new Color(51, 65, 85));
        transactionTable.setSelectionBackground(PRIMARY_LIGHT);
        transactionTable.setSelectionForeground(Color.WHITE);

        // Header styling
        JTableHeader header = transactionTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(PRIMARY_DARK);
        header.setForeground(TEXT_PRIMARY);
        header.setPreferredSize(new Dimension(header.getWidth(), 40));

        // Column widths
        transactionTable.getColumnModel().getColumn(0).setPreferredWidth(150);
        transactionTable.getColumnModel().getColumn(1).setPreferredWidth(200);
        transactionTable.getColumnModel().getColumn(2).setPreferredWidth(80);
        transactionTable.getColumnModel().getColumn(3).setPreferredWidth(100);
        transactionTable.getColumnModel().getColumn(4).setPreferredWidth(120);
        transactionTable.getColumnModel().getColumn(5).setPreferredWidth(150);

        JScrollPane scrollPane = new JScrollPane(transactionTable);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(new LineBorder(new Color(51, 65, 85), 1, true));

        return scrollPane;
    }

    private void loadTransactions() {
        tableModel.setRowCount(0);
        List<Transaction> transactions = db.getAllTransactions();

        for (Transaction trans : transactions) {
            Object[] row = {
                    trans.getTransactionId(),
                    trans.getTicketName(),
                    trans.getQuantity(),
                    String.format("Rs. %.2f", trans.getAmount()),
                    trans.getPaymentMethod(),
                    trans.getTimestamp()
            };
            tableModel.addRow(row);
        }
    }

    private void updateStatistics() {
        List<Transaction> allTransactions = db.getAllTransactions();
        double totalRevenue = db.getTotalRevenue();

        String today = LocalDate.now().toString();
        double todayRevenue = db.getRevenueByDate(today);

        totalRevenueLabel.setText(String.format("Rs. %.2f", totalRevenue));
        totalTransactionsLabel.setText(String.valueOf(allTransactions.size()));
        todayRevenueLabel.setText(String.format("Rs. %.2f", todayRevenue));
    }

    private JPanel createActionPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        panel.setOpaque(false);

        JButton refreshBtn = createStyledButton("🔄 Refresh", PRIMARY_LIGHT);
        refreshBtn.addActionListener(e -> {
            loadTransactions();
            updateStatistics();
        });

        JButton exportBtn = createStyledButton("📥 Export to CSV", ACCENT_TEAL);
        exportBtn.addActionListener(e -> exportToCSV());

        JButton clearBtn = createStyledButton("🗑️ Clear All Data", new Color(220, 38, 38));
        clearBtn.addActionListener(e -> clearAllData());

        JButton closeBtn = createStyledButton("❌ Close", new Color(100, 116, 139));
        closeBtn.addActionListener(e -> dispose());

        panel.add(refreshBtn);
        panel.add(exportBtn);
        panel.add(clearBtn);
        panel.add(closeBtn);

        return panel;
    }

    private void exportToCSV() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Transaction Report");
        fileChooser.setSelectedFile(new java.io.File("transactions_" +
                LocalDate.now() + ".csv"));

        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            try {
                java.io.PrintWriter writer = new java.io.PrintWriter(
                        fileChooser.getSelectedFile());

                // Write header
                writer.println("Transaction ID,Ticket,Quantity,Amount,Payment Method,Date & Time");

                // Write data
                List<Transaction> transactions = db.getAllTransactions();
                for (Transaction trans : transactions) {
                    writer.printf("%s,%s,%d,%.2f,%s,%s%n",
                            trans.getTransactionId(),
                            trans.getTicketName(),
                            trans.getQuantity(),
                            trans.getAmount(),
                            trans.getPaymentMethod(),
                            trans.getTimestamp());
                }

                writer.close();

                JOptionPane.showMessageDialog(this,
                        "Transaction report exported successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Error exporting data: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearAllData() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to clear all transaction data?\n" +
                        "This action cannot be undone!",
                "Confirm Clear",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            db.clearTransactions();
            loadTransactions();
            updateStatistics();

            JOptionPane.showMessageDialog(this,
                    "All transaction data has been cleared.",
                    "Data Cleared",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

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

        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(160, 40));

        return button;
    }
}
