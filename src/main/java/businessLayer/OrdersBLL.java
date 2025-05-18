package businessLayer;

import dataAcessLayer.OrdersDAO;
import dataAcessLayer.ProductDAO;
import dataAcessLayer.BillDAO;
import model.Bill;
import model.Orders;
import model.Product;
import model.Client;

import java.util.List;

public class OrdersBLL {
    private final OrdersDAO orderDAO = new OrdersDAO();
    private final ProductDAO productDAO = new ProductDAO();
    private final BillDAO billDAO = new BillDAO();
    private final ClientBLL clientBLL = new ClientBLL();

    public boolean createOrder(Orders order) {
        Product product = productDAO.findAll().stream()
                .filter(p -> p.getId() == order.getProductId())
                .findFirst().orElse(null);

        Client client = clientBLL.getAllClients().stream()
                .filter(c -> c.getId() == order.getClientId())
                .findFirst().orElse(null);

        if (product != null && client != null && product.getStock() >= order.getQuantity()) {

            product.setStock(product.getStock() - order.getQuantity());
            productDAO.update(product, product.getId());

            orderDAO.insert(order);

            Bill bill = new Bill(client.getName(), product.getName(), order.getQuantity(),
                    order.getQuantity() * product.getPrice());
            billDAO.insert(bill);

            return true;
        }
        return false;
    }



}
