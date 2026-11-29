package ProductInventoryManagement;



public class Main {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        Product p1 = new Product(
            101, "Laptop", "Electronics", 50000, 10
        );

        Product p2 = new Product(
            102, "Mouse", "Accessories", 500, 3
        );

        Product p3 = new Product(
            103, "Keyboard", "Accessories", 1000, 8
        );

        System.out.println("\n--- Add Products ---");

        dao.addProduct(p1);
        dao.addProduct(p2);
        dao.addProduct(p3);

       
        System.out.println("\n--- View Products ---");

        dao.viewProducts();

      
        System.out.println("\n--- Search Product ---");

        dao.searchProduct(101);

        System.out.println("\n--- Update Product ---");

        Product update = new Product(
            101, "Laptop", "Electronics", 55000, 12
        );

        dao.updateProduct(update);

        System.out.println("\n--- Low Stock Products ---");

        dao.displayLowStock();

     
        System.out.println("\n--- Delete Product ---");

        dao.deleteProduct(103);

     
        System.out.println("\n--- Final Product Details ---");

        dao.viewProducts();
    }
}
