import java.util.ArrayList;
import java.util.Scanner;

class Product {
    private final int id;
    private String name;
    private int quantity;
    private double price;
    private String supplier;

    public Product(int id, String name, int quantity, double price, String supplier) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
        this.supplier = supplier;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
    public String getSupplier() { return supplier; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setPrice(double price) { this.price = price; }
    public void setSupplier(String supplier) { this.supplier = supplier; }

    @Override
    public String toString() {
        String stockStatus = quantity < 5 ? " [LOW STOCK!]" : "";
        return String.format("ID: %d | %-15s | Qty: %3d | Price: $%7.2f | Supplier: %-15s%s",
                id, name, quantity, price, supplier, stockStatus);
    }
}

public class InventoryManagementSystem {
    private static final ArrayList<Product> inventory = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);
    private static int nextId = 1;

    public static void main(String[] args) {
        System.out.println("=====================================");
        System.out.println("   INVENTORY MANAGEMENT SYSTEM");
        System.out.println("=====================================");

        int choice;
        do {
            displayMenu();
            choice = getIntInput("Enter your choice (1-7): ");

            switch (choice) {
                case 1 -> addProduct();
                case 2 -> viewAllProducts();
                case 3 -> updateProduct();
                case 4 -> deleteProduct();
                case 5 -> showLowStockAlert();
                case 6 -> searchProduct();
                case 7 -> System.out.println("\nThank you for using the system. Goodbye!\n");
                default -> System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 7);

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Add Product");
        System.out.println("2. View All Products");
        System.out.println("3. Update Product");
        System.out.println("4. Delete Product");
        System.out.println("5. Low Stock Alert");
        System.out.println("6. Search Product by ID");
        System.out.println("7. Exit");
    }

    private static void addProduct() {
        System.out.println("\n--- Add New Product ---");
        String name = getStringInput("Enter product name: ");
        int quantity = getIntInput("Enter quantity in stock: ");
        double price = getDoubleInput("Enter price per unit: ");
        String supplier = getStringInput("Enter supplier name: ");

        Product product = new Product(nextId++, name, quantity, price, supplier);
        inventory.add(product);
        System.out.println("Product added successfully! ID: " + (nextId - 1));
    }

    private static void viewAllProducts() {
        if (inventory.isEmpty()) {
            System.out.println("\nNo products in inventory.");
            return;
        }
        System.out.println("\n--- ALL PRODUCTS ---");
        System.out.println("ID  | Product Name     | Qty | Price    | Supplier");
        System.out.println("---------------------------------------------------------------");
        for (Product p : inventory) {
            System.out.println(p);
        }
    }

    private static void updateProduct() {
        if (inventory.isEmpty()) {
            System.out.println("\nInventory is empty.");
            return;
        }
        int id = getIntInput("Enter Product ID to update: ");
        Product product = findProductById(id);
        if (product == null) {
            System.out.println("Product not found!");
            return;
        }

        System.out.println("\nCurrent Details:");
        System.out.println(product);
        System.out.println("Leave blank to keep current value.\n");

        String input;

        input = getStringInput("New name: ");
        if (!input.isEmpty()) product.setName(input);

        input = getStringInput("New quantity: ");
        if (!input.isEmpty()) {
            try {
                product.setQuantity(Integer.parseInt(input));
            } catch (NumberFormatException e) {
                System.out.println("Invalid quantity. Keeping old value.");
            }
        }

        input = getStringInput("New price: ");
        if (!input.isEmpty()) {
            try {
                product.setPrice(Double.parseDouble(input));
            } catch (NumberFormatException e) {
                System.out.println("Invalid price. Keeping old value.");
            }
        }

        input = getStringInput("New supplier: ");
        if (!input.isEmpty()) product.setSupplier(input);

        System.out.println("Product updated successfully!");
    }

    private static void deleteProduct() {
        if (inventory.isEmpty()) {
            System.out.println("\nNo products to delete.");
            return;
        }
        int id = getIntInput("Enter Product ID to delete: ");
        Product product = findProductById(id);
        if (product == null) {
            System.out.println("Product not found!");
            return;
        }
        inventory.remove(product);
        System.out.println("Product deleted successfully!");
    }

    private static void showLowStockAlert() {
        System.out.println("\n--- LOW STOCK ALERT (Quantity < 5) ---");
        boolean found = false;
        for (Product p : inventory) {
            if (p.getQuantity() < 5) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("All products are well-stocked!");
        }
    }

    private static void searchProduct() {
        if (inventory.isEmpty()) {
            System.out.println("\nInventory is empty.");
            return;
        }
        int id = getIntInput("Enter Product ID to search: ");
        Product product = findProductById(id);
        if (product == null) {
            System.out.println("Product not found!");
        } else {
            System.out.println("\nProduct Found:");
            System.out.println(product);
        }
    }

    private static Product findProductById(int id) {
        return inventory.stream()
                        .filter(p -> p.getId() == id)
                        .findFirst()
                        .orElse(null);
    }

    // Input Helper Methods
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid price!");
            }
        }
    }
}