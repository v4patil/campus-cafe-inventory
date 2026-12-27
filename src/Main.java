import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Product[] products = new Product[10];

        int choice = 0;
        int count = 0;

        do {
            System.out.println("\n--- Campus Cafe Inventory ---");
            System.out.println("1. Add product");
            System.out.println("2. Display all products");
            System.out.println("3. Total stock value");
            System.out.println("4. Average price");
            System.out.println("5. Restock a product");
            System.out.println("6. Duplicate a product");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            choice = sc.nextInt();
            sc.nextLine();

            if (choice < 0 || choice > 6) {
                System.out.println("Invalid choice. try again...");
            }

            switch (choice) {
                case 1:
                    System.out.println("Enter the product name: ");
                    String productName = sc.nextLine();

                    System.out.println("Enter the product price: ");
                    double productPrice = sc.nextDouble();

                    System.out.println("Enter the product quantity: ");
                    int productQuantity = sc.nextInt();
                    sc.nextLine();

                    if (count == products.length) {
                        System.out.println("Inventory is full.");
                    } else if (productQuantity < 0 || productPrice <= 0) {
                        System.out.println("Error: Price must be positive and " + "quantity cannot be negative.");
                    } else {
                        products[count] = new Product(productName, productPrice, productQuantity);
                        count++;
                        System.out.println("Product added successfully.");
                    }
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No Products in Inventory.");
                    } else {
                        for (int i = 0; i < count; i++) {
                            System.out.print((i + 1) + ". ");
                            products[i].display();
                        }
                    }
                    break;

                case 3:
                    if (count == 0) {
                        System.out.println("No products available.");
                    } else {
                        double total = 0;
                        for (int i = 0; i < count; i++) {
                            total += products[i].stockValue();
                        }
                        System.out.println("Total stock value: " + total);
                    }
                    break;

                case 4:
                    if (count == 0) {
                        System.out.println("No products available.");
                    } else {
                        double totalPrice = 0;

                        for (int i = 0; i < count; i++) {
                            totalPrice += products[i].price;
                        }

                        double average = totalPrice / count;

                        System.out.println("Average price: " + average);
                        System.out.println("Rounded down: " + (int) average);
                    }
                    break;
                case 5:
                    System.out.print("Product number: ");
                    int num = sc.nextInt();

                    System.out.print("Quantity to add: ");
                    int extra = sc.nextInt();
                    sc.nextLine();

                    if (num < 1 || num > count || extra <= 0) {
                        System.out.println("Error: Invalid product number or quantity.");
                    } else {
                        products[num - 1].quantity += extra;
                        System.out.println("Product restocked successfully.");
                    }

                    break;
                case 6:
                    System.out.print("Product number: ");
                    int n = sc.nextInt();
                    sc.nextLine();

                    if (n < 1 || n > count) {
                        System.out.println("Error: Invalid product number.");
                    } else if (count == products.length) {
                        System.out.println("Inventory is full.");
                    } else {
                        Product copy = new Product(products[n - 1]);

                        copy.name = copy.name + " (copy)";

                        products[count] = copy;
                        count++;

                        System.out.println("Product duplicated successfully.");
                    }
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;
            }
        } while (choice != 0);

        System.out.println("Products created in total: " + Product.totalProducts);

        sc.close();
    }
}