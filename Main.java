import java.time.LocalDate;
import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    static class User {
        String email, password, role;
        double credit;
        int rewardPoints;
        User(String email, String password, String role, double credit) {
            this.email = email;
            this.password = password;
            this.role = role;
            this.credit = credit;
            this.rewardPoints = 0;
        }
    }
    
    static class Product {
        static int idCounter = 1;
        int id, quantity, initialQty;
        String name;
        double price;
        Product(String name, double price, int quantity) {
            this.id = idCounter++;
            this.name = name;
            this.price = price;
            this.quantity = quantity;
            this.initialQty = quantity;
        }
        public String toString() {
            return "ID:" + id + " | " + name + " | ₹" + String.format("%.2f", price) + " | Qty:" + quantity;
        }
    }
    
    static class PurchaseItem {
        int productId, quantity;
        String productName;
        double price, total;
        PurchaseItem(int productId, String productName, int quantity, double price) {
            this.productId = productId;
            this.productName = productName;
            this.quantity = quantity;
            this.price = price;
            this.total = quantity * price;
        }
    }
    
    static class Purchase {
        static int billIdCounter = 1001;
        int billId;
        LocalDate date;
        double total, discount;
        List<PurchaseItem> items;
        String adminEmail;
        Purchase(double total, double discount, List<PurchaseItem> items, String adminEmail) {
            this.billId = billIdCounter++;
            this.date = LocalDate.now();
            this.total = total;
            this.discount = discount;
            this.items = items;
            this.adminEmail = adminEmail;
        }
    }
    
    static List<Product> products = new ArrayList<>();
    static Map<String, User> users = new HashMap<>();
    static Map<String, List<Purchase>> purchases = new HashMap<>();
    static HashMap<Integer, Integer> cart = new HashMap<>();
    static String currentUser = null, currentRole = null;
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    
    public static void main(String[] args) {
        initializeData();
        authenticationLoop();
    }
    
    static String readInput() {
        try {
            return br.readLine().trim();
        } catch (IOException e) {
            return "";
        }
    }
    
    static void initializeData() {
        users.put("admin@test.com", new User("admin@test.com", "admin", "ADMIN", 0));
        users.put("admin2@test.com", new User("admin2@test.com", "admin123", "ADMIN", 0));
        User customer1 = new User("customer1@test.com", "cust123", "CUSTOMER", 1000);
        users.put("customer1@test.com", customer1);
        products.add(new Product("Milk", 60, 50));
        products.add(new Product("Bread", 40, 45));
        products.add(new Product("Eggs (Dozen)", 120, 30));
        products.add(new Product("Rice (1kg)", 80, 35));
        products.add(new Product("Sugar (1kg)", 50, 40));
        purchases.put("customer1@test.com", new ArrayList<>());
    }
    
    static void authenticationLoop() {
        while (true) {
            clearScreen();
            printHeader("SUPERMARKET BILLING SYSTEM - LOGIN");
            System.out.println("\n1. Login\n2. Exit");
            System.out.print("\nEnter choice: ");
            try {
                String choice = readInput();
                if (choice.equals("1")) login();
                else if (choice.equals("2")) {
                    System.out.println("\nThank you! Goodbye!");
                    System.exit(0);
                } else showError("Invalid choice!");
            } catch (Exception e) {
                showError("Error!");
            }
        }
    }
    
    static void login() {
        try {
            System.out.print("\nEnter Email: ");
            String email = readInput();
            System.out.print("Enter Password: ");
            String password = readInput();
            
            User user = users.get(email);
            if (user != null && user.password.equals(password)) {
                currentUser = email;
                currentRole = user.role;
                cart.clear();
                if (currentRole.equals("ADMIN")) adminMenu();
                else customerMenu();
                currentUser = null;
            } else {
                showError("Invalid credentials!");
                Thread.sleep(1000);
            }
        } catch (Exception e) {
            showError("Login error!");
        }
    }
    
    static void adminMenu() {
        while (currentUser != null) {
            clearScreen();
            printHeader("ADMIN MENU - " + currentUser);
            System.out.println("\n1. Add Product\n2. Modify Product\n3. Delete Product\n4. View Products\n5. Search\n6. Add User\n7. Topup Credit\n8. Reports\n0. Logout");
            System.out.print("\nChoice: ");
            try {
                String choice = readInput();
                switch (choice) {
                    case "1": addProduct(); break;
                    case "2": modifyProduct(); break;
                    case "3": deleteProduct(); break;
                    case "4": viewAllProducts(); break;
                    case "5": searchProduct(); break;
                    case "6": addUser(); break;
                    case "7": topupCredit(); break;
                    case "8": viewReports(); break;
                    case "0": currentUser = null; showSuccess("Logged out!"); break;
                    default: showError("Invalid!");
                }
            } catch (Exception e) {
                showError("Error!");
            }
        }
    }
    
    static void addProduct() {
        try {
            clearScreen();
            printHeader("ADD PRODUCT");
            System.out.print("\nName: ");
            String name = readInput();
            System.out.print("Price (₹): ");
            double price = Double.parseDouble(readInput());
            System.out.print("Quantity: ");
            int qty = Integer.parseInt(readInput());
            products.add(new Product(name, price, qty));
            showSuccess("Product added!");
            Thread.sleep(1500);
        } catch (Exception e) {
            showError("Error adding product!");
        }
    }
    
    static void modifyProduct() {
        try {
            viewAllProducts();
            System.out.print("\nProduct ID: ");
            int id = Integer.parseInt(readInput());
            Product p = products.stream().filter(pr -> pr.id == id).findFirst().orElse(null);
            if (p != null) {
                System.out.println("\n1. Name\n2. Price\n3. Qty");
                System.out.print("Choice: ");
                String ch = readInput();
                if (ch.equals("1")) {
                    System.out.print("New name: ");
                    p.name = readInput();
                } else if (ch.equals("2")) {
                    System.out.print("New price: ");
                    p.price = Double.parseDouble(readInput());
                } else if (ch.equals("3")) {
                    System.out.print("New qty: ");
                    p.quantity = Integer.parseInt(readInput());
                }
                showSuccess("Modified!");
                Thread.sleep(1500);
            }
        } catch (Exception e) {
            showError("Error!");
        }
    }
    
    static void deleteProduct() {
        try {
            viewAllProducts();
            System.out.print("\nID to delete: ");
            int id = Integer.parseInt(readInput());
            Product p = products.stream().filter(pr -> pr.id == id).findFirst().orElse(null);
            if (p != null) {
                products.remove(p);
                showSuccess("Deleted!");
                Thread.sleep(1500);
            }
        } catch (Exception e) {
            showError("Error!");
        }
    }
    
    static void viewAllProducts() {
        clearScreen();
        printHeader("ALL PRODUCTS");
        System.out.println();
        for (Product p : products) System.out.println(p);
        System.out.print("\nPress Enter...");
        readInput();
    }
    
    static void searchProduct() {
        try {
            clearScreen();
            System.out.print("Search: ");
            String term = readInput().toLowerCase();
            List<Product> results = products.stream().filter(p -> p.name.toLowerCase().contains(term)).collect(Collectors.toList());
            clearScreen();
            printHeader("SEARCH RESULTS");
            for (Product p : results) System.out.println(p);
            System.out.print("\nPress Enter...");
            readInput();
        } catch (Exception e) {
            showError("Error!");
        }
    }
    
    static void addUser() {
        try {
            clearScreen();
            printHeader("ADD USER");
            System.out.print("\nEmail: ");
            String email = readInput();
            if (users.containsKey(email)) {
                showError("Already exists!");
                return;
            }
            System.out.print("Password: ");
            String pass = readInput();
            System.out.println("\n1. Admin\n2. Customer");
            System.out.print("Role: ");
            String role = readInput().equals("1") ? "ADMIN" : "CUSTOMER";
            double credit = role.equals("ADMIN") ? 0 : 1000;
            users.put(email, new User(email, pass, role, credit));
            purchases.put(email, new ArrayList<>());
            showSuccess("User added!");
            Thread.sleep(1500);
        } catch (Exception e) {
            showError("Error!");
        }
    }
    
    static void topupCredit() {
        try {
            clearScreen();
            printHeader("TOPUP CREDIT");
            System.out.print("\nCustomer email: ");
            String email = readInput();
            User u = users.get(email);
            if (u != null && u.role.equals("CUSTOMER")) {
                System.out.print("Amount: ");
                u.credit += Double.parseDouble(readInput());
                showSuccess("Topup done!");
                Thread.sleep(1500);
            } else showError("Customer not found!");
        } catch (Exception e) {
            showError("Error!");
        }
    }
    
    static void viewReports() {
        clearScreen();
        printHeader("REPORTS");
        System.out.println("\n=== LOW STOCK (<10) ===");
        products.stream().filter(p -> p.quantity < 10).forEach(p -> System.out.println(p));
        System.out.println("\n=== UNSOLD PRODUCTS ===");
        products.stream().filter(p -> p.quantity == p.initialQty).forEach(p -> System.out.println(p));
        System.out.println("\n=== TOP CUSTOMERS ===");
        purchases.entrySet().stream().sorted((a,b) -> Double.compare(b.getValue().stream().mapToDouble(p -> p.total).sum(), a.getValue().stream().mapToDouble(p -> p.total).sum())).limit(3).forEach(e -> System.out.println(e.getKey() + " | ₹" + e.getValue().stream().mapToDouble(p -> p.total).sum()));
        System.out.print("\nPress Enter...");
        readInput();
    }
    
    static void customerMenu() {
        while (currentUser != null) {
            clearScreen();
            printHeader("CUSTOMER MENU - " + currentUser);
            User u = users.get(currentUser);
            System.out.println("Balance: ₹" + String.format("%.2f", u.credit) + " | Points: " + u.rewardPoints);
            System.out.println("\n1. View Products\n2. Add to Cart\n3. View Cart\n4. Edit Cart\n5. Checkout\n6. History\n0. Logout");
            System.out.print("\nChoice: ");
            try {
                String choice = readInput();
                switch (choice) {
                    case "1": viewProductsForCustomer(); break;
                    case "2": addToCart(); break;
                    case "3": viewCart(); break;
                    case "4": editCart(); break;
                    case "5": checkout(); break;
                    case "6": purchaseHistory(); break;
                    case "0": currentUser = null; showSuccess("Logged out!"); break;
                    default: showError("Invalid!");
                }
            } catch (Exception e) {
                showError("Error!");
            }
        }
    }
    
    static void viewProductsForCustomer() {
        clearScreen();
        printHeader("PRODUCTS");
        System.out.println();
        for (Product p : products) System.out.println(p);
        System.out.print("\nPress Enter...");
        readInput();
    }
    
    static void addToCart() {
        try {
            viewProductsForCustomer();
            System.out.print("\nID: ");
            int id = Integer.parseInt(readInput());
            System.out.print("Qty: ");
            int qty = Integer.parseInt(readInput());
            Product p = products.stream().filter(pr -> pr.id == id).findFirst().orElse(null);
            if (p != null && qty <= p.quantity && qty > 0) {
                cart.put(id, cart.getOrDefault(id, 0) + qty);
                showSuccess("Added to cart!");
                Thread.sleep(1000);
            } else showError("Invalid!");
        } catch (Exception e) {
            showError("Error!");
        }
    }
    
    static void viewCart() {
        clearScreen();
        printHeader("CART");
        double total = 0;
        for (Map.Entry<Integer, Integer> e : cart.entrySet()) {
            Product p = products.stream().filter(pr -> pr.id == e.getKey()).findFirst().orElse(null);
            if (p != null) {
                double t = p.price * e.getValue();
                total += t;
                System.out.println(p.name + " x" + e.getValue() + " = ₹" + String.format("%.2f", t));
            }
        }
        System.out.println("\nTotal: ₹" + String.format("%.2f", total));
        System.out.print("\nPress Enter...");
        readInput();
    }
    
    static void editCart() {
        try {
            if (cart.isEmpty()) {
                showError("Cart empty!");
                return;
            }
            clearScreen();
            printHeader("EDIT CART");
            int i = 1;
            List<Integer> ids = new ArrayList<>(cart.keySet());
            for (Integer id : ids) {
                Product p = products.stream().filter(pr -> pr.id == id).findFirst().orElse(null);
                if (p != null) System.out.println(i + ". " + p.name + " x" + cart.get(id));
                i++;
            }
            System.out.print("\nItem#: ");
            int num = Integer.parseInt(readInput());
            if (num > 0 && num <= ids.size()) {
                System.out.print("New qty (0=remove): ");
                int qty = Integer.parseInt(readInput());
                if (qty <= 0) cart.remove(ids.get(num-1));
                else cart.put(ids.get(num-1), qty);
                showSuccess("Updated!");
                Thread.sleep(1000);
            }
        } catch (Exception e) {
            showError("Error!");
        }
    }
    
    static void checkout() {
        try {
            if (cart.isEmpty()) {
                showError("Cart empty!");
                return;
            }
            User customer = users.get(currentUser);
            double subtotal = 0;
            List<PurchaseItem> items = new ArrayList<>();
            
            for (Map.Entry<Integer, Integer> e : cart.entrySet()) {
                Product p = products.stream().filter(pr -> pr.id == e.getKey()).findFirst().orElse(null);
                if (p != null) {
                    double t = p.price * e.getValue();
                    subtotal += t;
                    items.add(new PurchaseItem(p.id, p.name, e.getValue(), p.price));
                }
            }
            
            double discount = 0;
            if (subtotal >= 5000) {
                discount = 100;
                customer.credit += 100;
            }
            
            int pts = (int)(subtotal / 100);
            customer.rewardPoints += pts;
            
            if (customer.rewardPoints >= 50) {
                System.out.println("\n1. Use 50 pts for ₹100 discount\n2. Keep pts");
                System.out.print("Choice: ");
                if (readInput().equals("1")) {
                    customer.rewardPoints -= 50;
                    discount += 100;
                }
            }
            
            double total = subtotal - discount;
            System.out.println("\nBill: ₹" + String.format("%.2f", subtotal) + " - ₹" + String.format("%.2f", discount) + " = ₹" + String.format("%.2f", total));
            
            if (total <= customer.credit) {
                System.out.print("Confirm (y/n): ");
                if (readInput().equals("y")) {
                    for (Map.Entry<Integer, Integer> e : cart.entrySet()) {
                        Product p = products.stream().filter(pr -> pr.id == e.getKey()).findFirst().orElse(null);
                        if (p != null) p.quantity -= e.getValue();
                    }
                    customer.credit -= total;
                    Purchase purchase = new Purchase(total, discount, items, currentUser);
                    purchases.get(currentUser).add(purchase);
                    
                    clearScreen();
                    System.out.println("\n" + "=".repeat(50));
                    System.out.println("BILL #" + purchase.billId);
                    for (PurchaseItem item : items) {
                        System.out.println(item.productName + " ₹" + String.format("%.2f", item.total));
                    }
                    System.out.println("Total: ₹" + String.format("%.2f", purchase.total));
                    System.out.println("=".repeat(50));
                    
                    cart.clear();
                    System.out.print("\nPress Enter...");
                    readInput();
                } else showError("Cancelled!");
            } else showError("Insufficient credit!");
        } catch (Exception e) {
            showError("Checkout error!");
        }
    }
    
    static void purchaseHistory() {
        clearScreen();
        printHeader("HISTORY - " + currentUser);
        List<Purchase> hist = purchases.get(currentUser);
        if (hist != null) {
            for (Purchase p : hist) {
                System.out.println("Bill #" + p.billId + " | " + p.date + " | ₹" + String.format("%.2f", p.total));
            }
        }
        System.out.print("\nPress Enter...");
        readInput();
    }
    
    static void printHeader(String title) {
        System.out.println("\n" + "=".repeat(50));
        String padding = " ".repeat((50 - title.length()) / 2);
        System.out.println(padding + title);
        System.out.println("=".repeat(50));
    }
    
    static void showSuccess(String msg) {
        System.out.println("\n✓ " + msg);
    }
    
    static void showError(String msg) {
        System.out.println("\n✗ " + msg);
    }
    
    static void clearScreen() {
        for (int i = 0; i < 50; i++) System.out.println();
    }
}
