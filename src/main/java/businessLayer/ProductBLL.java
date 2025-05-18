package businessLayer;

import dataAcessLayer.ProductDAO;
import model.Product;

import java.util.List;

public class ProductBLL {
    private final ProductDAO productDAO = new ProductDAO();

    public List<Product> getAllProducts() {
        return productDAO.findAll();
    }

    public void addProduct(Product product) {
        productDAO.insert(product);
    }

    public void deleteProduct(int id) {
        productDAO.delete(id);
    }
}
