package presentation;

import businessLayer.ProductBLL;
import model.Product;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProductView extends JFrame {
    private final ProductBLL productBLL = new ProductBLL();
    private final DefaultTableModel model = new DefaultTableModel();
    private final JTable table = new JTable(model);

    public ProductView() {
        super("Product Management");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.DARK_GRAY);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Product Management", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        add(title, BorderLayout.NORTH);

        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Stock");
        model.addColumn("Price");

        table.setFillsViewportHeight(true);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
        refreshTable();

        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.setBackground(Color.GRAY);

        JTextField nameField = new JTextField(10);
        JTextField stockField = new JTextField(5);
        JTextField priceField = new JTextField(5);
        JButton addBtn = createStyledButton("Add");
        JButton deleteBtn = createStyledButton("Delete");

        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Stock:"));
        inputPanel.add(stockField);
        inputPanel.add(new JLabel("Price:"));
        inputPanel.add(priceField);
        inputPanel.add(addBtn);
        inputPanel.add(deleteBtn);

        add(inputPanel, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> {
            try {
                String name = nameField.getText();
                int stock = Integer.parseInt(stockField.getText());
                double price = Double.parseDouble(priceField.getText());
                productBLL.addProduct(new Product(0, name, stock, price));
                refreshTable();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid input!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        deleteBtn.addActionListener(e -> {
            int selected = table.getSelectedRow();
            if (selected != -1) {
                int id = (int) model.getValueAt(selected, 0);
                productBLL.deleteProduct(id);
                refreshTable();
            }
        });

        setVisible(true);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(Color.LIGHT_GRAY);
        button.setForeground(Color.BLACK);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setFocusPainted(false);
        return button;
    }

    private void refreshTable() {
        model.setRowCount(0);
        List<Product> products = productBLL.getAllProducts();
        for (Product p : products) {
            model.addRow(new Object[]{p.getId(), p.getName(), p.getStock(), p.getPrice()});
        }
    }
}
