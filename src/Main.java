import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        InventoryManagementSystem ims =
                new InventoryManagementSystem();

        while(true) {

            System.out.println(
                    "\n===== INVENTORY MANAGEMENT SYSTEM =====");

            System.out.println(
                    "1. Add Product");

            System.out.println(
                    "2. View Products");

            System.out.println(
                    "3. Search Product");

            System.out.println(
                    "4. Update Quantity");

            System.out.println(
                    "5. Low Stock Alerts");

            System.out.println(
                    "6. Transaction History");

            System.out.println(
                    "7. Inventory Statistics");

            System.out.println(
                    "8. Undo Last Update");

            System.out.println(
                    "9. Exit");

            System.out.print(
                    "Enter Choice : ");

            int choice =
                    sc.nextInt();

            switch(choice) {

                case 1:

                    sc.nextLine();

                    System.out.print(
                            "Enter SKU : ");
                    String sku =
                            sc.nextLine();

                    System.out.print(
                            "Enter Name : ");
                    String name =
                            sc.nextLine();

                    System.out.print(
                            "Enter Category : ");
                    String category =
                            sc.nextLine();

                    System.out.print(
                            "Enter Price : ");
                    double price =
                            sc.nextDouble();

                    System.out.print(
                            "Enter Quantity : ");
                    int quantity =
                            sc.nextInt();

                    Product p =
                            new Product(
                                    sku,
                                    name,
                                    category,
                                    price,
                                    quantity);

                    ims.addProduct(p);

                    break;

                case 2:

                    ims.displayProducts();

                    break;

                case 3:

                    sc.nextLine();

                    System.out.print(
                            "Enter SKU : ");

                    String searchSku =
                            sc.nextLine();

                    ims.searchProduct(
                            searchSku);

                    break;

                case 4:

                    sc.nextLine();

                    System.out.print(
                            "Enter SKU : ");

                    String updateSku =
                            sc.nextLine();

                    System.out.print(
                            "Enter New Quantity : ");

                    int newQty =
                            sc.nextInt();

                    ims.updateQuantity(
                            updateSku,
                            newQty);

                    break;

                case 5:

                    ims.displayLowStockAlerts();

                    break;

                case 6:

                    ims.displayTransactions();

                    break;

                case 7:

                    ims.inventoryStatistics();

                    break;

                case 8:

                    ims.undoLastUpdate();

                    break;

                case 9:

                    System.out.println(
                            "Thank You");

                    System.exit(0);

                default:

                    System.out.println(
                            "Invalid Choice");
            }
        }
    }
}