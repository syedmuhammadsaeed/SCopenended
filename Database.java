import java.util.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Database class to handle all data persistence operations
 * Uses file-based storage instead of SQL server
 */
public class Database {
    private static Database instance;
    private List<Ticket> tickets;
    private List<Transaction> transactions;
    private List<User> users;
    private String adminPassword;
    private final String TICKETS_FILE = "tickets.dat";
    private final String TRANSACTIONS_FILE = "transactions.dat";
    private final String USERS_FILE = "users.dat";
    private final String ADMIN_FILE = "admin.dat";

    private Database() {
        tickets = new ArrayList<>();
        transactions = new ArrayList<>();
        users = new ArrayList<>();
        loadData();
        initializeTickets();
        initializeAdmin();
    }

    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    /**
     * Initialize available ticket types
     */
    private void initializeTickets() {
        if (tickets.isEmpty()) {
            tickets.add(new Ticket("T001", "Standard - Single Journey", 50.0, "Valid for 1 journey"));
            tickets.add(new Ticket("T002", "Standard - Day Pass", 150.0, "Unlimited rides for 1 day"));
            tickets.add(new Ticket("T003", "Premium - Weekly Pass", 500.0, "Unlimited rides for 7 days"));
            tickets.add(new Ticket("T004", "Premium - Monthly Pass", 1500.0, "Unlimited rides for 30 days"));
            tickets.add(new Ticket("T005", "Student - Single Journey", 30.0, "Valid for 1 journey (Student)"));
            tickets.add(new Ticket("T006", "Student - Monthly Pass", 800.0, "Unlimited rides for 30 days (Student)"));
            tickets.add(new Ticket("T007", "Senior Citizen - Day Pass", 100.0, "Unlimited rides for 1 day (Senior)"));
            tickets.add(new Ticket("T008", "VIP - Annual Pass", 15000.0, "Unlimited rides for 365 days"));
            saveData();
        }
    }

    /**
     * Get all available tickets
     */
    public List<Ticket> getAllTickets() {
        return new ArrayList<>(tickets);
    }

    /**
     * Get ticket by ID
     */
    public Ticket getTicketById(String id) {
        for (Ticket ticket : tickets) {
            if (ticket.getId().equals(id)) {
                return ticket;
            }
        }
        return null;
    }

    /**
     * Add a new transaction
     */
    public boolean addTransaction(Transaction transaction) {
        transactions.add(transaction);
        saveData();
        return true;
    }

    /**
     * Get all transactions
     */
    public List<Transaction> getAllTransactions() {
        return new ArrayList<>(transactions);
    }

    /**
     * Get transactions by date
     */
    public List<Transaction> getTransactionsByDate(String date) {
        List<Transaction> result = new ArrayList<>();
        for (Transaction trans : transactions) {
            if (trans.getTimestamp().startsWith(date)) {
                result.add(trans);
            }
        }
        return result;
    }

    /**
     * Get total revenue
     */
    public double getTotalRevenue() {
        double total = 0;
        for (Transaction trans : transactions) {
            total += trans.getAmount();
        }
        return total;
    }

    /**
     * Get revenue by date
     */
    public double getRevenueByDate(String date) {
        double total = 0;
        for (Transaction trans : getTransactionsByDate(date)) {
            total += trans.getAmount();
        }
        return total;
    }

    /**
     * Initialize admin password
     */
    private void initializeAdmin() {
        File adminFile = new File(ADMIN_FILE);
        if (!adminFile.exists()) {
            // Default admin password: "admin123"
            adminPassword = hashPassword("admin123");
            saveAdminPassword();
        } else {
            loadAdminPassword();
        }
    }

    /**
     * Register a new user
     */
    public boolean registerUser(String username, String password, String email, String phone, boolean isAdmin) {
        // Check if username already exists
        if (getUserByUsername(username) != null) {
            return false;
        }

        User newUser = new User(username, hashPassword(password), email, phone, isAdmin);
        users.add(newUser);
        saveData();
        return true;
    }

    /**
     * Login user
     */
    public User loginUser(String usernameOrEmail, String password) {
        User user = getUserByUsername(usernameOrEmail);
        if (user == null) {
            user = getUserByEmail(usernameOrEmail);
        }
        if (user != null && user.getPassword().equals(hashPassword(password))) {
            return user;
        }
        return null;
    }

    /**
     * Login admin
     */
    public boolean loginAdmin(String usernameOrEmail, String password) {
        User user = getUserByUsername(usernameOrEmail);
        if (user == null) {
            user = getUserByEmail(usernameOrEmail);
        }
        if (user != null && user.isAdmin() && user.getPassword().equals(hashPassword(password))) {
            return true;
        }
        return false;
    }

    /**
     * Get user by username
     */
    private User getUserByUsername(String username) {
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                return user;
            }
        }
        return null;
    }

    /**
     * Get user by email
     */
    private User getUserByEmail(String email) {
        for (User user : users) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                return user;
            }
        }
        return null;
    }

    /**
     * Verify admin password
     */
    public boolean verifyAdminPassword(String password) {
        return adminPassword.equals(hashPassword(password));
    }

    /**
     * Change admin password
     */
    public boolean changeAdminPassword(String oldPassword, String newPassword) {
        if (verifyAdminPassword(oldPassword)) {
            adminPassword = hashPassword(newPassword);
            saveAdminPassword();
            return true;
        }
        return false;
    }

    /**
     * Hash password using SHA-256
     */
    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1)
                    hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return password; // Fallback to plain text (not recommended)
        }
    }

    /**
     * Save admin password
     */
    private void saveAdminPassword() {
        try {
            ObjectOutputStream out = new ObjectOutputStream(
                    new FileOutputStream(ADMIN_FILE));
            out.writeObject(adminPassword);
            out.close();
        } catch (IOException e) {
            System.err.println("Error saving admin password: " + e.getMessage());
        }
    }

    /**
     * Load admin password
     */
    private void loadAdminPassword() {
        try {
            ObjectInputStream in = new ObjectInputStream(
                    new FileInputStream(ADMIN_FILE));
            adminPassword = (String) in.readObject();
            in.close();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading admin password: " + e.getMessage());
            adminPassword = hashPassword("admin123"); // Default
        }
    }

    /**
     * Save data to files
     */
    private void saveData() {
        try {
            // Save tickets
            ObjectOutputStream ticketsOut = new ObjectOutputStream(
                    new FileOutputStream(TICKETS_FILE));
            ticketsOut.writeObject(tickets);
            ticketsOut.close();

            // Save transactions
            ObjectOutputStream transOut = new ObjectOutputStream(
                    new FileOutputStream(TRANSACTIONS_FILE));
            transOut.writeObject(transactions);
            transOut.close();

            // Save users
            ObjectOutputStream usersOut = new ObjectOutputStream(
                    new FileOutputStream(USERS_FILE));
            usersOut.writeObject(users);
            usersOut.close();
        } catch (IOException e) {
            System.err.println("Error saving data: " + e.getMessage());
        }
    }

    /**
     * Load data from files
     */
    @SuppressWarnings("unchecked")
    private void loadData() {
        try {
            // Load tickets
            File ticketsFile = new File(TICKETS_FILE);
            if (ticketsFile.exists()) {
                ObjectInputStream ticketsIn = new ObjectInputStream(
                        new FileInputStream(TICKETS_FILE));
                tickets = (List<Ticket>) ticketsIn.readObject();
                ticketsIn.close();
            }

            // Load transactions
            File transFile = new File(TRANSACTIONS_FILE);
            if (transFile.exists()) {
                ObjectInputStream transIn = new ObjectInputStream(
                        new FileInputStream(TRANSACTIONS_FILE));
                transactions = (List<Transaction>) transIn.readObject();
                transIn.close();
            }

            // Load users
            File usersFile = new File(USERS_FILE);
            if (usersFile.exists()) {
                ObjectInputStream usersIn = new ObjectInputStream(
                        new FileInputStream(USERS_FILE));
                users = (List<User>) usersIn.readObject();
                usersIn.close();
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading data: " + e.getMessage());
        }
    }

    /**
     * Clear all transactions (for testing)
     */
    public void clearTransactions() {
        transactions.clear();
        saveData();
    }

    /**
     * Get all users (admin only)
     */
    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }

    /**
     * Add transaction for a user
     */
    public boolean addTransaction(Transaction transaction, String username) {
        // Update transaction with username
        transaction.setUsername(username);
        transactions.add(transaction);
        saveData();
        return true;
    }
}

/**
 * Ticket model class
 */
class Ticket implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
    private String name;
    private double price;
    private String description;

    public Ticket(String id, String name, double price, String description) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return name + " - Rs. " + String.format("%.2f", price);
    }
}

/**
 * Transaction model class
 */
class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;
    private String transactionId;
    private String ticketId;
    private String ticketName;
    private int quantity;
    private double amount;
    private String timestamp;
    private String paymentMethod;
    private String username; // User who made the transaction

    public Transaction(String ticketId, String ticketName, int quantity,
            double amount, String paymentMethod) {
        this.transactionId = generateTransactionId();
        this.ticketId = ticketId;
        this.ticketName = ticketName;
        this.quantity = quantity;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.timestamp = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.username = "Guest"; // Default
    }

    private String generateTransactionId() {
        return "TXN" + System.currentTimeMillis();
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getTicketId() {
        return ticketId;
    }

    public String getTicketName() {
        return ticketName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getAmount() {
        return amount;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}

/**
 * User model class
 */
class User implements Serializable {
    private static final long serialVersionUID = 1L;
    private String username;
    private String password; // Hashed password
    private String email;
    private String phone;
    private String registrationDate;
    private boolean isAdmin; // Admin flag

    public User(String username, String password, String email, String phone, boolean isAdmin) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.phone = phone;
        this.isAdmin = isAdmin;
        this.registrationDate = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getRegistrationDate() {
        return registrationDate;
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    @Override
    public String toString() {
        String role = isAdmin ? " [Admin]" : "";
        return username + role + " (" + email + ")";
    }
}
