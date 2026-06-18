import java.util.*;

public class InventoryManagementSystem {

    private HashSet<Product> products;

    private LinkedList<String> transactionHistory;

    private Stack<Product> undoStack;

    private Queue<Product> lowStockQueue;

    public InventoryManagementSystem() {

        products = new HashSet<>();

        transactionHistory = new LinkedList<>();

        undoStack = new Stack<>();

        lowStockQueue = new LinkedList<>();
    }

    public void addProduct(Product product) {

        if(products.add(product)) {

            transactionHistory.addFirst(
                    "Added Product : "
                    + product.getSku());

            if(product.getQuantity() < 10) {
                lowStockQueue.offer(product);
            }

            System.out.println(
                    "Product Added Successfully");
        }
        else {
            System.out.println(
                    "SKU Already Exists");
        }
    }

    public void displayProducts() {

        if(products.isEmpty()) {

            System.out.println(
                    "No Products Found");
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

        System.out.println(
                "Product Not Found");
    }

    public void updateQuantity(
            String sku,
            int newQuantity) {

        for(Product p : products) {

            if(p.getSku().equalsIgnoreCase(sku)) {

                Product backup =
                        new Product(
                                p.getSku(),
                                p.getName(),
                                p.getCategory(),
                                p.getPrice(),
                                p.getQuantity()
                        );

                undoStack.push(backup);

                p.setQuantity(newQuantity);

                transactionHistory.addFirst(
                        "Updated Quantity : "
                        + sku);

                System.out.println(
                        "Quantity Updated Successfully");

                return;
            }
        }

        System.out.println(
                "Product Not Found");
    }

    public void undoLastUpdate() {

        if(undoStack.isEmpty()) {

            System.out.println(
                    "No Updates To Undo");

            return;
        }

        Product previous =
                undoStack.pop();

        for(Product p : products) {

            if(p.getSku().equals(
                    previous.getSku())) {

                p.setQuantity(
                        previous.getQuantity());

                transactionHistory.addFirst(
                        "Undo Operation : "
                        + previous.getSku());

                System.out.println(
                        "Undo Successful");

                return;
            }
        }
    }

    public void displayLowStockAlerts() {

        System.out.println(
                "\n===== LOW STOCK ALERTS =====");

        if(lowStockQueue.isEmpty()) {

            System.out.println(
                    "No Low Stock Products");

            return;
        }

        for(Product p : lowStockQueue) {

            System.out.println(
                    p.getSku()
                            + " | "
                            + p.getName()
                            + " | Qty : "
                            + p.getQuantity());
        }
    }

    public void displayTransactions() {

        System.out.println(
                "\n===== TRANSACTION HISTORY =====");

        if(transactionHistory.isEmpty()) {

            System.out.println(
                    "No Transactions Found");

            return;
        }

        for(String transaction :
                transactionHistory) {

            System.out.println(transaction);
        }
    }

    public void inventoryStatistics() {

        int totalProducts =
                products.size();

        double totalValue = 0;

        for(Product p : products) {

            totalValue +=
                    p.getPrice()
                            * p.getQuantity();
        }

        System.out.println(
                "\n===== INVENTORY STATISTICS =====");

        System.out.println(
                "Total Products : "
                        + totalProducts);

        System.out.println(
                "Total Inventory Value : ₹"
                        + totalValue);
    }
}