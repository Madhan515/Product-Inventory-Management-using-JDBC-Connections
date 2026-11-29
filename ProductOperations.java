package ProductInventoryManagement;

public interface ProductOperations {

    void addProduct(Product p);

    void viewProducts();

    void searchProduct(int product_id);

    void updateProduct(Product p);

    void deleteProduct(int product_id);

    void displayLowStock();
}
