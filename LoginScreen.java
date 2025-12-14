import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.geom.*;

/**
 * Modern Login and Registration Screen
 * Split design with image panel and form panel
 * Supports User and Admin login
 */
public class LoginScreen extends JFrame {
    // Modern color scheme
    private static final Color PRIMARY_PURPLE = new Color(109, 93, 255);
    private static final Color ACCENT_BLUE = new Color(75, 123, 236);
    private static final Color BG_WHITE = new Color(255, 255, 255);
    private static final Color BG_LIGHT = new Color(248, 249, 252);
    private static final Color TEXT_DARK = new Color(31, 41, 55);
    private static final Color TEXT_GRAY = new Color(107, 114, 128);
    private static final Color BORDER_COLOR = new Color(229, 231, 235);

    private Database db;
    private JPanel formPanel;
    private boolean showingLogin = true;
    private String selectedRole = "User"; // "User" or "Admin"

    // Login fields
    private JTextField loginEmailField;
    private JPasswordField loginPasswordField;
    private JComboBox<String> loginRoleCombo;

    // Register fields
    private JTextField regUsernameField;
    private JTextField regEmailField;
    private JTextField regPhoneField;
    private JPasswordField regPasswordField;
    private JPasswordField regConfirmPasswordField;
    private JComboBox<String> regRoleCombo;

    public LoginScreen() {
        db = Database.getInstance();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Ticket Machine - Welcome");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main container with split design
        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBackground(BG_WHITE);

        // Left panel with gradient image
        JPanel leftPanel = createImagePanel();
        leftPanel.setPreferredSize(new Dimension(450, 700));

        // Right panel with forms
        formPanel = new JPanel(new BorderLayout());
        formPanel.setBackground(BG_WHITE);
        formPanel.setBorder(new EmptyBorder(60, 60, 60, 60));

        // Show login form initially
        showLoginForm();

        mainContainer.add(leftPanel, BorderLayout.WEST);
        mainContainer.add(formPanel, BorderLayout.CENTER);

        add(mainContainer);
        setVisible(true);
    }

    private JPanel createImagePanel() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING,
                        RenderingHints.VALUE_RENDER_QUALITY);

                // Create gradient from purple to blue
                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(139, 92, 246),
                        getWidth(), getHeight(), new Color(59, 130, 246));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());

                // Add overlay pattern
                g2d.setColor(new Color(255, 255, 255, 20));
                for (int i = 0; i < getWidth(); i += 40) {
                    g2d.fillOval(i - 100, getHeight() / 2 - 100, 200, 200);
                }
            }
        };

        panel.setLayout(new BorderLayout());

        // Add branding text
        JPanel textPanel = new JPanel();
        textPanel.setOpaque(false);
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setBorder(new EmptyBorder(80, 50, 80, 50));

        JLabel brandLabel = new JLabel("🎫");
        brandLabel.setFont(new Font("Segoe UI", Font.BOLD, 72));
        brandLabel.setForeground(Color.WHITE);
        brandLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel titleLabel = new JLabel("Ticket Vending");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 42));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel titleLabel2 = new JLabel("Machine");
        titleLabel2.setFont(new Font("Segoe UI", Font.BOLD, 42));
        titleLabel2.setForeground(Color.WHITE);
        titleLabel2.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Fast, Secure & Easy Ticket Booking");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        subtitleLabel.setForeground(new Color(255, 255, 255, 200));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        textPanel.add(Box.createVerticalGlue());
        textPanel.add(brandLabel);
        textPanel.add(Box.createVerticalStrut(20));
        textPanel.add(titleLabel);
        textPanel.add(titleLabel2);
        textPanel.add(Box.createVerticalStrut(15));
        textPanel.add(subtitleLabel);
        textPanel.add(Box.createVerticalGlue());

        panel.add(textPanel, BorderLayout.CENTER);

        return panel;
    }

    private void showLoginForm() {
        formPanel.removeAll();

        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBackground(BG_WHITE);

        // Header icon
        JLabel iconLabel = new JLabel("🔐");
        iconLabel.setFont(new Font("Segoe UI", Font.BOLD, 48));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Title
        JLabel titleLabel = new JLabel("Welcome Back");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(TEXT_DARK);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Login to your account");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(TEXT_GRAY);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        form.add(iconLabel);
        form.add(Box.createVerticalStrut(15));
        form.add(titleLabel);
        form.add(Box.createVerticalStrut(5));
        form.add(subtitleLabel);
        form.add(Box.createVerticalStrut(40));

        // Role selection
        form.add(createFieldLabel("Login As"));
        String[] roles = { "User", "Admin" };
        loginRoleCombo = new JComboBox<>(roles);
        styleComboBox(loginRoleCombo);
        form.add(loginRoleCombo);
        form.add(Box.createVerticalStrut(15));

        // Email/Username field
        form.add(createFieldLabel("Email or Username"));
        loginEmailField = createStyledTextField();
        form.add(loginEmailField);
        form.add(Box.createVerticalStrut(15));

        // Password field
        form.add(createFieldLabel("Password"));
        loginPasswordField = createStyledPasswordField();
        form.add(loginPasswordField);
        form.add(Box.createVerticalStrut(25));

        // Login button
        JButton loginBtn = createPrimaryButton("Login");
        loginBtn.addActionListener(e -> performLogin());
        form.add(loginBtn);

        form.add(Box.createVerticalStrut(20));

        // Switch to register
        JPanel switchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        switchPanel.setOpaque(false);

        JLabel switchLabel = new JLabel("Don't have an account? ");
        switchLabel.setForeground(TEXT_GRAY);
        switchLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JButton switchBtn = new JButton("Sign Up");
        switchBtn.setForeground(PRIMARY_PURPLE);
        switchBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        switchBtn.setBorderPainted(false);
        switchBtn.setContentAreaFilled(false);
        switchBtn.setFocusPainted(false);
        switchBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        switchBtn.addActionListener(e -> showRegisterForm());

        switchPanel.add(switchLabel);
        switchPanel.add(switchBtn);
        form.add(switchPanel);

        formPanel.add(form, BorderLayout.CENTER);
        formPanel.revalidate();
        formPanel.repaint();
        showingLogin = true;
    }

    private void showRegisterForm() {
        formPanel.removeAll();

        // Create scrollable container for the form
        JPanel scrollContent = new JPanel();
        scrollContent.setLayout(new BoxLayout(scrollContent, BoxLayout.Y_AXIS));
        scrollContent.setBackground(BG_WHITE);
        scrollContent.setBorder(new EmptyBorder(20, 0, 20, 0));

        // Header icon
        JLabel iconLabel = new JLabel("🎫");
        iconLabel.setFont(new Font("Segoe UI", Font.BOLD, 42));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Title
        JLabel titleLabel = new JLabel("Create an account");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titleLabel.setForeground(TEXT_DARK);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Join us today and start booking tickets");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitleLabel.setForeground(TEXT_GRAY);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        scrollContent.add(iconLabel);
        scrollContent.add(Box.createVerticalStrut(8));
        scrollContent.add(titleLabel);
        scrollContent.add(Box.createVerticalStrut(5));
        scrollContent.add(subtitleLabel);
        scrollContent.add(Box.createVerticalStrut(25));

        // Register as
        scrollContent.add(createFieldLabel("Register As"));
        scrollContent.add(Box.createVerticalStrut(5));
        String[] roles = { "User", "Admin" };
        regRoleCombo = new JComboBox<>(roles);
        styleComboBox(regRoleCombo);
        scrollContent.add(regRoleCombo);
        scrollContent.add(Box.createVerticalStrut(12));

        // Username
        scrollContent.add(createFieldLabel("Username"));
        scrollContent.add(Box.createVerticalStrut(5));
        regUsernameField = createStyledTextField();
        regUsernameField.setToolTipText("Choose a unique username");
        scrollContent.add(regUsernameField);
        scrollContent.add(Box.createVerticalStrut(12));

        // Email
        scrollContent.add(createFieldLabel("Email Address"));
        scrollContent.add(Box.createVerticalStrut(5));
        regEmailField = createStyledTextField();
        regEmailField.setToolTipText("example@email.com");
        scrollContent.add(regEmailField);
        scrollContent.add(Box.createVerticalStrut(12));

        // Phone
        scrollContent.add(createFieldLabel("Phone Number"));
        scrollContent.add(Box.createVerticalStrut(5));
        regPhoneField = createStyledTextField();
        regPhoneField.setToolTipText("03001234567");
        scrollContent.add(regPhoneField);
        scrollContent.add(Box.createVerticalStrut(12));

        // Password
        scrollContent.add(createFieldLabel("Password"));
        scrollContent.add(Box.createVerticalStrut(5));
        regPasswordField = createStyledPasswordField();
        regPasswordField.setToolTipText("Minimum 6 characters");
        scrollContent.add(regPasswordField);
        scrollContent.add(Box.createVerticalStrut(12));

        // Confirm password
        scrollContent.add(createFieldLabel("Confirm Password"));
        scrollContent.add(Box.createVerticalStrut(5));
        regConfirmPasswordField = createStyledPasswordField();
        regConfirmPasswordField.setToolTipText("Re-enter your password");
        scrollContent.add(regConfirmPasswordField);
        scrollContent.add(Box.createVerticalStrut(20));

        // Register button
        JButton registerBtn = createPrimaryButton("Create an account");
        registerBtn.addActionListener(e -> performRegister());
        scrollContent.add(registerBtn);

        scrollContent.add(Box.createVerticalStrut(15));

        // Switch to login
        JPanel switchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        switchPanel.setOpaque(false);

        JLabel switchLabel = new JLabel("Already have an account? ");
        switchLabel.setForeground(TEXT_GRAY);
        switchLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JButton switchBtn = new JButton("Login");
        switchBtn.setForeground(PRIMARY_PURPLE);
        switchBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        switchBtn.setBorderPainted(false);
        switchBtn.setContentAreaFilled(false);
        switchBtn.setFocusPainted(false);
        switchBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        switchBtn.addActionListener(e -> showLoginForm());

        switchPanel.add(switchLabel);
        switchPanel.add(switchBtn);
        scrollContent.add(switchPanel);

        // Add extra space at bottom
        scrollContent.add(Box.createVerticalStrut(20));

        // Create scroll pane
        JScrollPane scrollPane = new JScrollPane(scrollContent);
        scrollPane.setBorder(null);
        scrollPane.setBackground(BG_WHITE);
        scrollPane.getViewport().setBackground(BG_WHITE);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        formPanel.add(scrollPane, BorderLayout.CENTER);
        formPanel.revalidate();
        formPanel.repaint();
        showingLogin = false;
    }

    private JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(TEXT_DARK);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBackground(BG_LIGHT);
        field.setForeground(TEXT_DARK);
        field.setCaretColor(TEXT_DARK);
        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_COLOR, 1, true),
                new EmptyBorder(12, 15, 12, 15)));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        return field;
    }

    private JPasswordField createStyledPasswordField() {
        JPasswordField field = new JPasswordField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBackground(BG_LIGHT);
        field.setForeground(TEXT_DARK);
        field.setCaretColor(TEXT_DARK);
        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_COLOR, 1, true),
                new EmptyBorder(12, 15, 12, 15)));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        return field;
    }

    private void styleComboBox(JComboBox<String> combo) {
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        combo.setBackground(BG_LIGHT);
        combo.setForeground(TEXT_DARK);
        combo.setBorder(new EmptyBorder(10, 10, 10, 10));
        combo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        combo.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private JButton createPrimaryButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                Color color1 = PRIMARY_PURPLE;
                Color color2 = ACCENT_BLUE;

                if (getModel().isPressed()) {
                    color1 = color1.darker();
                    color2 = color2.darker();
                } else if (getModel().isRollover()) {
                    color1 = color1.brighter();
                    color2 = color2.brighter();
                }

                GradientPaint gp = new GradientPaint(0, 0, color1, getWidth(), 0, color2);
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();

                super.paintComponent(g);
            }
        };

        button.setFont(new Font("Segoe UI", Font.BOLD, 15));
        button.setForeground(Color.WHITE);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        return button;
    }

    private void performLogin() {
        String emailOrUsername = loginEmailField.getText().trim();
        String password = new String(loginPasswordField.getPassword());
        String role = (String) loginRoleCombo.getSelectedItem();

        if (emailOrUsername.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter both email/username and password!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (role.equals("Admin")) {
            // Admin login - check admin credentials
            if (db.loginAdmin(emailOrUsername, password)) {
                JOptionPane.showMessageDialog(this,
                        "Welcome Admin!",
                        "Login Successful",
                        JOptionPane.INFORMATION_MESSAGE);
                new AdminPanel(null);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Invalid admin credentials!",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE);
                loginPasswordField.setText("");
            }
        } else {
            // Regular user login
            User user = db.loginUser(emailOrUsername, password);

            if (user != null) {
                if (user.isAdmin()) {
                    JOptionPane.showMessageDialog(this,
                            "This is an admin account. Please login as Admin.",
                            "Wrong Login Type",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                JOptionPane.showMessageDialog(this,
                        "Welcome back, " + user.getUsername() + "!",
                        "Login Successful",
                        JOptionPane.INFORMATION_MESSAGE);

                new TicketMachine(user);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Invalid username or password!",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE);
                loginPasswordField.setText("");
            }
        }
    }

    private void performRegister() {
        String username = regUsernameField.getText().trim();
        String email = regEmailField.getText().trim();
        String phone = regPhoneField.getText().trim();
        String password = new String(regPasswordField.getPassword());
        String confirmPassword = new String(regConfirmPasswordField.getPassword());
        String role = (String) regRoleCombo.getSelectedItem();
        boolean isAdmin = role.equals("Admin");

        // Validation
        if (username.isEmpty() || email.isEmpty() || phone.isEmpty() ||
                password.isEmpty() || confirmPassword.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please fill in all fields!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this,
                    "Passwords do not match!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            regPasswordField.setText("");
            regConfirmPasswordField.setText("");
            return;
        }

        if (password.length() < 6) {
            JOptionPane.showMessageDialog(this,
                    "Password must be at least 6 characters long!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!email.contains("@") || !email.contains(".")) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid email address!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Attempt registration
        boolean success = db.registerUser(username, password, email, phone, isAdmin);

        if (success) {
            String roleText = isAdmin ? "Admin" : "User";
            JOptionPane.showMessageDialog(this,
                    "Registration successful as " + roleText + "!\nPlease login to continue.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

            // Clear fields and switch to login
            regUsernameField.setText("");
            regEmailField.setText("");
            regPhoneField.setText("");
            regPasswordField.setText("");
            regConfirmPasswordField.setText("");
            showLoginForm();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Username already exists!\nPlease choose a different username.",
                    "Registration Failed",
                    JOptionPane.ERROR_MESSAGE);
            regUsernameField.requestFocus();
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> new LoginScreen());
    }
}
