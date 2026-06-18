import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        InventoryManagementSystem ims =
                new InventoryManagementSystem();

        while(true) {

            System.out.println("\n===== INVENTORY =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search Product");
            System.out.println("4. Exit");

            System.out.print("Enter Choice : ");
            int choice = sc.nextInt();

            switch(choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("SKU : ");
                    String sku = sc.nextLine();

                    System.out.print("Name : ");
                    String name = sc.nextLine();

                    System.out.print("Category : ");
                    String category = sc.nextLine();

                    System.out.print("Price : ");
                    double price = sc.nextDouble();

                    System.out.print("Quantity : ");
                    int quantity = sc.nextInt();

                    Product p = new Product(
                            sku,
                            name,
                            category,
                            price,
                            quantity
                    );

                    ims.addProduct(p);

                    break;

                case 2:
                    ims.displayProducts();
                    break;

                case 3:

                    sc.nextLine();

                    System.out.print("Enter SKU : ");
                    String searchSku =
                            sc.nextLine();

                    ims.searchProduct(searchSku);

                    break;

                case 4:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}