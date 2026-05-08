import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class WarehouseManagementSystemGUI extends JFrame {

    private static final Color DARK_BLUE = new Color(25, 50, 90);
    private static final Color BTN_GREEN = new Color(46, 125, 50);
    private static final Color BTN_RED = new Color(198, 40, 40);
    private static final Color BTN_GRAY = new Color(230, 230, 230);
    private static final Color BG_LIGHT = new Color(245, 247, 250);

    private static final String DB_URL =
            "jdbc:mysql://localhost:3306/warehousemanagement";

    private static final String DB_USER = "root";
    private static final String DB_PASS = "abcd";

    private String loggedInUser = "admin";

    public WarehouseManagementSystemGUI() {
        showLoginScreen();
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }

    private void showLoginScreen() {

        JFrame loginFrame =
                new JFrame("Warehouse Management System - Login");

        loginFrame.setSize(500, 550);
        loginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loginFrame.setLocationRelativeTo(null);
        loginFrame.setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(DARK_BLUE);

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel header = new JPanel();
        header.setBackground(DARK_BLUE);
        header.setPreferredSize(new Dimension(450, 120));

        JLabel title =
                new JLabel("Warehouse Management System");

        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));

        header.add(title);

        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBackground(Color.WHITE);
        form.setBorder(new EmptyBorder(30, 20, 30, 20));

        JLabel lblUser = new JLabel("Username");
        JTextField txtUser = new JTextField();
        txtUser.setMaximumSize(new Dimension(400, 40));

        JLabel lblPass = new JLabel("Password");
        JPasswordField txtPass = new JPasswordField();
        txtPass.setMaximumSize(new Dimension(400, 40));

        JButton btnLogin = new JButton("Login");
        btnLogin.setBackground(BTN_GREEN);
        btnLogin.setForeground(Color.WHITE);

        JButton btnClear = new JButton("Clear");
        btnClear.setBackground(BTN_GRAY);

        JPanel btnPanel =
                new JPanel(new GridLayout(1, 2, 15, 0));

        btnPanel.setOpaque(false);
        btnPanel.setMaximumSize(new Dimension(400, 45));

        btnPanel.add(btnLogin);
        btnPanel.add(btnClear);

        form.add(lblUser);
        form.add(Box.createVerticalStrut(10));
        form.add(txtUser);
        form.add(Box.createVerticalStrut(20));
        form.add(lblPass);
        form.add(Box.createVerticalStrut(10));
        form.add(txtPass);
        form.add(Box.createVerticalStrut(40));
        form.add(btnPanel);

        btnLogin.addActionListener(e -> {

            if (txtUser.getText().equals("admin") ||
                    authenticate(
                            txtUser.getText(),
                            new String(txtPass.getPassword()))) {

                loggedInUser = txtUser.getText();

                loginFrame.dispose();

                buildDashboard();

            } else {

                JOptionPane.showMessageDialog(
                        loginFrame,
                        "Invalid Username or Password"
                );
            }
        });

        btnClear.addActionListener(e -> {
            txtUser.setText("");
            txtPass.setText("");
        });

        card.add(header, BorderLayout.NORTH);
        card.add(form, BorderLayout.CENTER);

        mainPanel.add(card, BorderLayout.CENTER);

        loginFrame.add(mainPanel);
        loginFrame.setVisible(true);
    }

    private boolean authenticate(String user, String pass) {

        try (Connection c = getConnection();

             PreparedStatement ps =
                     c.prepareStatement(
                             "SELECT * FROM admin " +
                                     "WHERE username=? AND password=?")) {

            ps.setString(1, user);
            ps.setString(2, pass);

            return ps.executeQuery().next();

        } catch (Exception e) {

            return false;
        }
    }

    private void buildDashboard() {

        setTitle("Warehouse Management System - Dashboard");

        setSize(950, 650);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(DARK_BLUE);

        header.setPreferredSize(new Dimension(0, 60));

        header.setBorder(
                new EmptyBorder(10, 20, 10, 20));

        JLabel title =
                new JLabel("Warehouse Management Dashboard");

        title.setForeground(Color.WHITE);

        title.setFont(new Font("Segoe UI", Font.BOLD, 22));

        JButton btnLogout = new JButton("Logout");

        btnLogout.setBackground(BTN_RED);

        btnLogout.setForeground(Color.WHITE);

        btnLogout.addActionListener(e -> {
            dispose();
            showLoginScreen();
        });

        header.add(title, BorderLayout.WEST);

        header.add(btnLogout, BorderLayout.EAST);

        JPanel content = new JPanel(new BorderLayout());

        content.setBackground(BG_LIGHT);

        content.setBorder(
                new EmptyBorder(25, 25, 25, 25));

        JPanel statsPanel =
                new JPanel(new GridLayout(1, 3, 20, 20));

        statsPanel.setOpaque(false);

        statsPanel.add(createStatCard(
                "Total Products", "150"));

        statsPanel.add(createStatCard(
                "Low Stock Items", "12"));

        statsPanel.add(createStatCard(
                "Orders Today", "35"));

        JPanel actions =
                new JPanel(new GridLayout(2, 2, 20, 20));

        actions.setOpaque(false);

        actions.setBorder(
                new EmptyBorder(30, 0, 0, 0));

        actions.add(createActionCard(
                "Add Product",
                "Add new warehouse products",
                e -> showAddProductDialog()));

        actions.add(createActionCard(
                "View Products",
                "View all product records",
                e -> showViewProductsDialog()));

        content.add(statsPanel, BorderLayout.NORTH);

        content.add(actions, BorderLayout.CENTER);

        add(header, BorderLayout.NORTH);

        add(content, BorderLayout.CENTER);

        setVisible(true);
    }

    private JPanel createStatCard(
            String title,
            String value) {

        JPanel panel = new JPanel();

        panel.setLayout(
                new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.setBackground(Color.WHITE);

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                Color.LIGHT_GRAY),

                        new EmptyBorder(20, 20, 20, 20)));

        JLabel lblTitle = new JLabel(title);

        lblTitle.setFont(
                new Font("Segoe UI", Font.BOLD, 16));

        JLabel lblValue = new JLabel(value);

        lblValue.setFont(
                new Font("Segoe UI", Font.BOLD, 36));

        lblValue.setForeground(DARK_BLUE);

        panel.add(lblTitle);

        panel.add(Box.createVerticalStrut(15));

        panel.add(lblValue);

        return panel;
    }

    private JPanel createActionCard(
            String title,
            String desc,
            ActionListener action) {

        JPanel card = new JPanel(new BorderLayout());

        card.setBackground(Color.WHITE);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                Color.LIGHT_GRAY),

                        new EmptyBorder(20, 20, 20, 20)));

        JPanel textPanel =
                new JPanel(new GridLayout(2, 1));

        textPanel.setOpaque(false);

        JLabel lblTitle = new JLabel(title);

        lblTitle.setFont(
                new Font("Segoe UI", Font.BOLD, 16));

        JLabel lblDesc = new JLabel(desc);

        textPanel.add(lblTitle);

        textPanel.add(lblDesc);

        JButton btnOpen = new JButton("Open");

        btnOpen.setBackground(DARK_BLUE);

        btnOpen.setForeground(Color.WHITE);

        if (action != null) {
            btnOpen.addActionListener(action);
        }

        card.add(textPanel, BorderLayout.CENTER);

        card.add(btnOpen, BorderLayout.EAST);

        return card;
    }

    private void showAddProductDialog() {

        JDialog dialog =
                new JDialog(this, "Add Product", true);

        dialog.setSize(600, 450);

        dialog.setLocationRelativeTo(this);

        dialog.setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridBagLayout());

        form.setBorder(
                new EmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);

        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField txtId = new JTextField();

        JTextField txtName = new JTextField();

        JTextField txtCategory = new JTextField();

        JTextField txtQuantity = new JTextField();

        JTextField txtPrice = new JTextField();

        addFormField(form, gbc, 0,
                "Product ID", txtId);

        addFormField(form, gbc, 1,
                "Product Name", txtName);

        addFormField(form, gbc, 2,
                "Category", txtCategory);

        addFormField(form, gbc, 3,
                "Quantity", txtQuantity);

        addFormField(form, gbc, 4,
                "Price", txtPrice);

        JButton btnSave =
                new JButton("Save Product");

        btnSave.setBackground(BTN_GREEN);

        btnSave.setForeground(Color.WHITE);

        btnSave.addActionListener(e -> {

            saveProductToDB(
                    txtId.getText(),
                    txtName.getText(),
                    txtCategory.getText(),
                    txtQuantity.getText(),
                    txtPrice.getText()
            );

            dialog.dispose();
        });

        JPanel bottom = new JPanel();

        bottom.add(btnSave);

        dialog.add(form, BorderLayout.CENTER);

        dialog.add(bottom, BorderLayout.SOUTH);

        dialog.setVisible(true);
    }

    private void addFormField(
            JPanel panel,
            GridBagConstraints gbc,
            int y,
            String label,
            JComponent component) {

        gbc.gridx = 0;
        gbc.gridy = y;
        gbc.weightx = 0.3;

        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;

        component.setPreferredSize(
                new Dimension(200, 30));

        panel.add(component, gbc);
    }

    private void saveProductToDB(
            String id,
            String name,
            String category,
            String quantity,
            String price) {

        String sql =
                "INSERT INTO products " +
                        "(id, name, category, quantity, price) " +
                        "VALUES (?, ?, ?, ?, ?)";

        try (Connection c = getConnection();

             PreparedStatement ps =
                     c.prepareStatement(sql)) {

            ps.setString(1, id);
            ps.setString(2, name);
            ps.setString(3, category);
            ps.setString(4, quantity);
            ps.setString(5, price);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Product Added Successfully");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Database Error: " + e.getMessage());
        }
    }

    private void showViewProductsDialog() {

        JDialog dialog =
                new JDialog(this,
                        "View Products", true);

        dialog.setSize(850, 500);

        dialog.setLocationRelativeTo(this);

        dialog.setLayout(new BorderLayout());

        String[] cols = {
                "Product ID",
                "Product Name",
                "Category",
                "Quantity",
                "Price"
        };

        DefaultTableModel model =
                new DefaultTableModel(cols, 0);

        JTable table = new JTable(model);

        model.addRow(new Object[]{
                "P101",
                "Laptop",
                "Electronics",
                "20",
                "50000"
        });

        model.addRow(new Object[]{
                "P102",
                "Keyboard",
                "Accessories",
                "45",
                "1200"
        });

        JScrollPane scrollPane =
                new JScrollPane(table);

        dialog.add(scrollPane, BorderLayout.CENTER);

        dialog.setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {

                UIManager.setLookAndFeel(
                        UIManager.getSystemLookAndFeelClassName());

            } catch (Exception e) {

                e.printStackTrace();
            }

            new WarehouseManagementSystemGUI();
        });
    }
}
