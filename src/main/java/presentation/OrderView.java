package presentation;

import businessLayer.ClientBLL;
import businessLayer.OrdersBLL;
import businessLayer.ProductBLL;
import model.Bill;
import model.Client;
import model.Orders;
import model.Product;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class OrderView extends JFrame {
    private final ClientBLL clientBLL = new ClientBLL();
    private final ProductBLL productBLL = new ProductBLL();
    private final OrdersBLL orderBLL = new OrdersBLL();

    public OrderView() {
        super("Order Creation");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.DARK_GRAY);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Create Order", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 15, 15));
        formPanel.setBackground(Color.GRAY);
        formPanel.setBorder(BorderFactory.createEmptyBorder(50, 100, 50, 100));

        JComboBox<Client> clientBox = new JComboBox<>();
        JComboBox<Product> productBox = new JComboBox<>();
        JTextField quantityField = new JTextField();
        JButton orderBtn = createStyledButton("Place Order");

        for (Client c : clientBLL.getAllClients()) clientBox.addItem(c);
        for (Product p : productBLL.getAllProducts()) productBox.addItem(p);

        formPanel.add(new JLabel("Select Client:"));
        formPanel.add(clientBox);
        formPanel.add(new JLabel("Select Product:"));
        formPanel.add(productBox);
        formPanel.add(new JLabel("Quantity:"));
        formPanel.add(quantityField);
        formPanel.add(new JLabel(""));
        formPanel.add(orderBtn);

        add(formPanel, BorderLayout.CENTER);

        orderBtn.addActionListener(e -> {
            Client client = (Client) clientBox.getSelectedItem();
            Product product = (Product) productBox.getSelectedItem();
            int qty;

            try {
                qty = Integer.parseInt(quantityField.getText());
                if (qty <= 0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid quantity", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Orders order = new Orders(0, client.getId(), product.getId(), qty);
            if (orderBLL.createOrder(order)) {
                double total = qty * product.getPrice();
                Bill bill = new Bill(client.getName(), product.getName(), qty, total);
                JOptionPane.showMessageDialog(this,
                        "Order placed!\n\nClient: " + bill.clientName() +
                                "\nProduct: " + bill.productName() +
                                "\nQuantity: " + bill.quantity() +
                                "\nTotal: " + bill.totalPrice() + " RON");
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Insufficient stock!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        setVisible(true);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(Color.LIGHT_GRAY);
        button.setForeground(Color.BLACK);
        button.setFont(new Font("Arial", Font.BOLD, 18));
        button.setFocusPainted(false);
        return button;
    }
}
