import java.util.*;

public class InventoryManagementSystem {

    private HashSet<Product> products;

    public InventoryManagementSystem() {
        products = new HashSet<>();
    }

    public void addProduct(Product product) {

        if(products.add(product)) {
            System.out.println("Product Added");
        }
        else {
            System.out.println("SKU Already Exists");
        }
    }

    public void displayProducts() {

        if(products.isEmpty()) {
            System.out.println("No Products Found");
            return;
        }

        for(Product p : products) {
            System.out.println(p);
        }
    }

    public void searchProduct(String sku) {

        for(Product p : products) {

            if(p.getSku().equalsIgnoreCase(sku)) {

                System.out.println(p);
                return;
            }
        }

        System.out.println("Product Not Found");
    }
}