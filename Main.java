import java.util.*;

public class Main {

    static List<Product> products = new ArrayList<>();
    static Cart cart = new Cart();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Products
        products.add(new Product(1, "Laptop", 50000));
        products.add(new Product(2, "Phone", 20000));
        products.add(new Product(3, "Headphones", 2000));
        products.add(new Product(4, "Keyboard", 1500));
        products.add(new Product(5, "Mouse", 800));

        System.out.println("=================================");
        System.out.println("     🛒 ADVANCED STORE SYSTEM     ");
        System.out.println("=================================");

        // Login
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        User user = User.login(username);

        while (true) {
            System.out.println("\n=================================");
            System.out.println(" User: " + user.name);
            System.out.println(" Items in Cart: " + cart.getItemCount());
            System.out.println("=================================");

            System.out.println("1.  View Products");
            System.out.println("2.  Search Product");
            System.out.println("3.  Add to Cart");
            System.out.println("4.  Remove from Cart");
            System.out.println("5.  View Cart");
            System.out.println("6.  Checkout");
            System.out.println("7.  Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    showProducts();
                    break;

                case 2:
                    searchProduct(sc);
                    break;

                case 3:
                    showProducts();
                    System.out.print("Enter product ID: ");
                    int addId = sc.nextInt();
                    cart.addToCart(findProduct(addId));
                    break;

                case 4:
                    cart.showCart();
                    System.out.print("Enter product ID to remove: ");
                    int removeId = sc.nextInt();
                    cart.removeFromCart(removeId);
                    break;

                case 5:
                    cart.showCart();
                    break;

                case 6:
                    cart.checkout(user.name);
                    break;

                case 7:
                    System.out.println("🙏 Thank you for visiting!");
                    System.exit(0);

                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }

    static void showProducts() {
        System.out.println("\n========= PRODUCTS =========");
        for (Product p : products) {
            System.out.println(p);
        }
    }

    static Product findProduct(int id) {
        for (Product p : products) {
            if (p.id == id) return p;
        }
        System.out.println("❌ Product not found!");
        return null;
    }

    static void searchProduct(Scanner sc) {
        sc.nextLine(); // clear buffer
        System.out.print("Enter product name: ");
        String keyword = sc.nextLine().toLowerCase();

        boolean found = false;
        for (Product p : products) {
            if (p.name.toLowerCase().contains(keyword)) {
                System.out.println(p);
                found = true;
            }
        }

        if (!found) {
            System.out.println("❌ No product found!");
        }
    }
}