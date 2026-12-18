package dec10;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

// Custom Exceptions
class ProductNotFoundException extends Exception {
    public ProductNotFoundException(String message) {
        super(message);
    }
}

class DuplicateProductException extends Exception {
    public DuplicateProductException(String message) {
        super(message);
    }
}

class InvalidPriceException extends Exception {
    public InvalidPriceException(String message) {
        super(message);
    }
}

// Beauty Product Class
class BeautyProduct {
    int productId;
    String productName;
    String brand;
    String category;
    double price;
 
    BeautyProduct(int productId, String productName,
                  String brand, String category,
                  double price) {

        this.productId = productId;
        this.productName = productName;
        this.brand = brand;
        this.category = category;
        this.price = price;
    }

    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Brand: " + brand);
        System.out.println("Category: " + category);
        System.out.println("Price: Rs." + price);
        System.out.println("--------------------------");
    }
}

public class BeautyProductManagementSystem {

    static HashMap<Integer, BeautyProduct> products =
            new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    // Add Product
    static void addProduct() throws DuplicateProductException,
            InvalidPriceException {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (products.containsKey(id)) {
            throw new DuplicateProductException(
                    "Product ID already exists!");
        }

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Brand Name: ");
        String brand = sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        System.out.print("Enter Product Price: ");
        double price = sc.nextDouble();

        if (price <= 0) {
            throw new InvalidPriceException(
                    "Price must be greater than zero!");
        }

        BeautyProduct p = new BeautyProduct(
                id, name, brand, category, price);

        products.put(id, p);

        System.out.println("Product added successfully!");
    }

    // Display All Products
    static void displayProducts() {

        if (products.isEmpty()) {
            System.out.println("No products available!");
            return;
        }

        for (Map.Entry<Integer, BeautyProduct> entry :
                products.entrySet()) {

            entry.getValue().display();
        }
    }

    // Search Product
    static void searchProduct() throws ProductNotFoundException {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (!products.containsKey(id)) {
            throw new ProductNotFoundException(
                    "Product not found!");
        }

        products.get(id).display();
    }

    // Update Product
    static void updateProduct() throws ProductNotFoundException,
            InvalidPriceException {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!products.containsKey(id)) {
            throw new ProductNotFoundException(
                    "Product not found!");
        }

        BeautyProduct p = products.get(id);

        System.out.print("Enter New Product Name: ");
        p.productName = sc.nextLine();

        System.out.print("Enter New Brand Name: ");
        p.brand = sc.nextLine();

        System.out.print("Enter New Category: ");
        p.category = sc.nextLine();

        System.out.print("Enter New Product Price: ");
        double price = sc.nextDouble();

        if (price <= 0) {
            throw new InvalidPriceException(
                    "Invalid product price!");
        }

        p.price = price;

        System.out.println("Product updated successfully!");
    }

    // Delete Product
    static void deleteProduct() throws ProductNotFoundException {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (!products.containsKey(id)) {
            throw new ProductNotFoundException(
                    "Product not found!");
        }

        products.remove(id);

        System.out.println("Product deleted successfully!");
    }

    // Search Product By Category
    static void searchByCategory() {

        sc.nextLine();

        System.out.print("Enter Product Category: ");
        String category = sc.nextLine();

        boolean found = false;

        for (BeautyProduct p : products.values()) {

            if (p.category.equalsIgnoreCase(category)) {
                p.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No products found in this category!");
        }
    }

    // Main Method
    public static void main(String[] args) {

        int choice = 0;

        do {
            try {

                System.out.println("\n===== BEAUTY PRODUCTS MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Product");
                System.out.println("2. Display All Products");
                System.out.println("3. Search Product");
                System.out.println("4. Update Product");
                System.out.println("5. Delete Product");
                System.out.println("6. Search By Category");
                System.out.println("7. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        addProduct();
                        break;

                    case 2:
                        displayProducts();
                        break;

                    case 3:
                        searchProduct();
                        break;

                    case 4:
                        updateProduct();
                        break;

                    case 5:
                        deleteProduct();
                        break;

                    case 6:
                        searchByCategory();
                        break;

                    case 7:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (ProductNotFoundException |
                     DuplicateProductException |
                     InvalidPriceException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (InputMismatchException e) {

                System.out.println("Please enter valid input!");
                sc.nextLine();

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }

        } while (choice != 7);

        sc.close();
    }
}
