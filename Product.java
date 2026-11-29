package ProductInventoryManagement;



public class Product {

    private int product_id;
    private String product_name;
    private String category;
    private double price;
    private int stock_quantity;

   
    public Product(int product_id, String product_name,
                   String category, double price,
                   int stock_quantity) {

        this.product_id = product_id;
        this.product_name = product_name;
        this.category = category;
        this.price = price;
        this.stock_quantity = stock_quantity;
    }

    

    public int getProductId() {
        return product_id;
    }

    public void setProductId(int product_id) {
        this.product_id = product_id;
    }

    public String getProductName() {
        return product_name;
    }

    public void setProductName(String product_name) {
        this.product_name = product_name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStockQuantity() {
        return stock_quantity;
    }

    public void setStockQuantity(int stock_quantity) {
        this.stock_quantity = stock_quantity;
    }
}
