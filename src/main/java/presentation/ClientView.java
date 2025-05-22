
package presentation;

import businessLayer.ClientBLL;
import model.Client;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ClientView extends JFrame {
    private final ClientBLL clientBLL = new ClientBLL();
    private final JTable table;
    private final AbstractClass<Client> tableGenerator = new AbstractClass<>();

    public ClientView() {
        setTitle("Client Management");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.DARK_GRAY);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Client Management", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        add(title, BorderLayout.NORTH);

        DefaultTableModel model = tableGenerator.generateTable(clientBLL.getAllClients());
        table = new JTable(model);
        table.setFillsViewportHeight(true);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.setBackground(Color.GRAY);
        JTextField nameField = new JTextField(10);
        JTextField emailField = new JTextField(10);
        JButton addBtn = createStyledButton("Add");
        JButton deleteBtn = createStyledButton("Delete");

        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Email:"));
        inputPanel.add(emailField);
        inputPanel.add(addBtn);
        inputPanel.add(deleteBtn);

        add(inputPanel, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> {
            clientBLL.addClient(new Client(0, nameField.getText(), emailField.getText()));
            refreshTable();
        });

        deleteBtn.addActionListener(e -> {
            int selected = table.getSelectedRow();
            if (selected != -1) {
                int id = (int) table.getValueAt(selected, 0);
                clientBLL.deleteClient(id);
                refreshTable();
            }
        });

        setVisible(true);
    }

    private void refreshTable() {
        DefaultTableModel model = tableGenerator.generateTable(clientBLL.getAllClients());
        table.setModel(model);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(Color.LIGHT_GRAY);
        button.setForeground(Color.BLACK);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setFocusPainted(false);
        return button;
    }
}
