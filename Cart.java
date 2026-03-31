import java.util.*;
import java.io.*;

public class Cart {

    List<Product> cartItems = new ArrayList<>();

    // ➕ Add to cart
    public void addToCart(Product p) {
        if (p == null) return;
        cartItems.add(p);
        System.out.println("✅ Product added to cart!");
    }

    // ❌ Remove from cart
    public void removeFromCart(int id) {
        for (int i = 0; i < cartItems.size(); i++) {
            if (cartItems.get(i).id == id) {
                cartItems.remove(i);
                System.out.println("🗑️ Item removed from cart!");
                return;
            }
        }
        System.out.println("❌ Item not found in cart!");
    }

    // 🧺 Show cart
    public void showCart() {
        if (cartItems.isEmpty()) {
            System.out.println("🛒 Cart is empty!");
            return;
        }

        double total = 0;
        System.out.println("\n========= YOUR CART =========");

        for (Product p : cartItems) {
            System.out.println(p);
            total += p.price;
        }

        System.out.println("-----------------------------");
        System.out.println("Total Items: " + cartItems.size());
        System.out.println("Total Price: ₹" + total);
        System.out.println("=============================");
    }

    // 📊 Get item count
    public int getItemCount() {
        return cartItems.size();
    }

    // 💳 Checkout with bill + file save
    public void checkout(String username) {
        if (cartItems.isEmpty()) {
            System.out.println("🛒 Cart is empty!");
            return;
        }

        double total = 0;

        System.out.println("\n=========== BILL RECEIPT ===========");
        System.out.println("User: " + username);
        System.out.println("------------------------------------");

        for (Product p : cartItems) {
            System.out.println(p);
            total += p.price;
        }

        System.out.println("------------------------------------");
        System.out.println("Total Paid: ₹" + total);
        System.out.println("====================================");

        // 💾 Save order to file
        try (FileWriter fw = new FileWriter("orders.txt", true)) {
            fw.write("User: " + username + "\n");

            for (Product p : cartItems) {
                fw.write(p.toString() + "\n");
            }

            fw.write("Total: ₹" + total + "\n");
            fw.write("====================================\n");

        } catch (IOException e) {
            System.out.println("❌ Error saving order!");
        }

        cartItems.clear();
        System.out.println("✅ Order placed & saved successfully!");
    }
}