import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Store store = new Store();

    public static void main(String[] args) {
        int choice = -1;

        while (choice != 0) {
            printMenu();
            System.out.print("Choose an option: ");
            if (!sc.hasNextLine()) {
                break;
            }
            String input = sc.nextLine().trim();

            try {
                choice = toInt(input);
                switch (choice) {
                    case 1:
                        viewProducts();
                        break;
                    case 2:
                        createOrder();
                        break;
                    case 3:
                        addProduct();
                        break;
                    case 4:
                        removeProduct();
                        break;
                    case 5:
                        viewOrder();
                        break;
                    case 6:
                        payForOrder();
                        break;
                    case 7:
                        shipOrder();
                        break;
                    case 8:
                        deliverOrder();
                        break;
                    case 9:
                        cancelOrder();
                        break;
                    case 10:
                        viewAllOrders();
                        break;
                    case 0:
                        System.out.println("Goodbye!");
                        break;
                    default:
                        System.out.println("Error: Invalid option. Please choose a number from the menu.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                choice = -1;
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    static void printMenu() {
        System.out.println();
        System.out.println("===== ShopEase Order Manager =====");
        System.out.println("1. View products");
        System.out.println("2. Create new order");
        System.out.println("3. Add product to order");
        System.out.println("4. Remove product from order");
        System.out.println("5. View order details");
        System.out.println("6. Pay for order");
        System.out.println("7. Ship order");
        System.out.println("8. Mark order as delivered");
        System.out.println("9. Cancel order");
        System.out.println("10. View all orders");
        System.out.println("0. Exit");
    }

    static String ask(String text) {
        System.out.print(text);
        return sc.nextLine().trim();
    }

    static int toInt(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please enter a valid number.");
        }
    }

    static double toDouble(String text) {
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please enter a valid number.");
        }
    }

    static String money(double amount) {
        return String.format("%.2f", amount);
    }

    static void viewProducts() {
        System.out.println("--- Product Catalog ---");
        System.out.printf("%-4s %-18s %8s  %s%n", "ID", "Name", "Price", "Pricing");
        for (Product p : store.getCatalog()) {
            System.out.printf("%-4s %-18s %8s  %s%n", p.getId(), p.getName(), money(p.getBasePrice()), p.getPricingNote());
        }
    }

    static void createOrder() {
        String name = ask("Customer name: ");
        Order order = store.createOrder(name);
        System.out.println("Order " + order.getOrderId() + " created for " + order.getCustomerName() + ". Status: " + order.getStatus());
    }

    static void addProduct() {
        Order order = store.findOrder(ask("Order ID: "));
        Product product = store.findProduct(ask("Product ID: "));
        int quantity = toInt(ask("Quantity: "));

        OrderItem item = order.addItem(product, quantity);
        System.out.println("Added " + quantity + " x " + product.getName() + " to " + order.getOrderId()
                + ". Now: quantity " + item.getQuantity() + ", line total " + money(item.getTotal()));
    }

    static void removeProduct() {
        Order order = store.findOrder(ask("Order ID: "));
        String productId = ask("Product ID: ");

        order.removeItem(productId);
        System.out.println("Removed " + productId.toUpperCase() + " from " + order.getOrderId()
                + ". New total: " + money(order.calculateTotal()));
    }

    static void viewOrder() {
        Order order = store.findOrder(ask("Order ID: "));
        String line = "----------------------------------------------";

        System.out.println(line);
        System.out.println("Order: " + order.getOrderId() + "   Customer: " + order.getCustomerName());
        System.out.println("Status: " + order.getStatus() + " (" + order.getStatus().getLabel() + ")");
        System.out.println(line);

        List<OrderItem> items = order.getItems();
        if (items.isEmpty()) {
            System.out.println("(no items yet)");
        } else {
            System.out.printf("%-3s %-18s %4s %12s%n", "#", "Product", "Qty", "Line Total");
            for (int i = 0; i < items.size(); i++) {
                OrderItem item = items.get(i);
                System.out.printf("%-3d %-18s %4d %12s%n", i + 1, item.getProduct().getName(), item.getQuantity(), money(item.getTotal()));
            }
        }
        System.out.println(line);
        System.out.println("Order Total: " + money(order.calculateTotal()));

        if (!order.getPaymentMethodName().isEmpty()) {
            System.out.println("Paid with: " + order.getPaymentMethodName());
            System.out.println("Fee: " + money(order.getPaymentFee()) + " | Amount charged: " + money(order.getAmountPaid()));
        }
    }

    static void payForOrder() {
        Order order = store.findOrder(ask("Order ID: "));
        System.out.println("Order total: " + money(order.calculateTotal()));
        System.out.println("Payment method: 1. Cash on Delivery 2. Card 3. Wallet");
        int choice = toInt(ask("Choose method: "));

        PaymentMethod method;
        if (choice == 1) {
            method = new CashOnDelivery();
        } else if (choice == 2) {
            String holder = ask("Card holder name: ");
            String number = ask("Card number: ");
            double limit = toDouble(ask("Available limit: "));
            method = new CardPayment(holder, number, limit);
        } else if (choice == 3) {
            String phone = ask("Phone number: ");
            double balance = toDouble(ask("Balance: "));
            method = new WalletPayment(phone, balance);
        } else {
            throw new IllegalArgumentException("Invalid payment method. Choose 1, 2 or 3.");
        }

        if (order.pay(method)) {
            System.out.println("Payment successful with " + method.getName() + ".");
            System.out.println("Order total: " + money(order.calculateTotal()) + " | Fee: " + money(order.getPaymentFee())
                    + " | Amount charged: " + money(order.getAmountPaid()));
            System.out.println("Order " + order.getOrderId() + " is now " + order.getStatus() + ".");
        } else {
            System.out.println("Payment declined by " + method.getName() + ". Order " + order.getOrderId() + " is still PENDING.");
        }
    }

    static void shipOrder() {
        Order order = store.findOrder(ask("Order ID: "));
        order.ship();
        System.out.println("Order " + order.getOrderId() + " is now " + order.getStatus() + ".");
    }

    static void deliverOrder() {
        Order order = store.findOrder(ask("Order ID: "));
        order.deliver();
        System.out.println("Order " + order.getOrderId() + " is now " + order.getStatus() + ".");
    }

    static void cancelOrder() {
        Order order = store.findOrder(ask("Order ID: "));
        double refund = order.cancel();
        System.out.println("Order " + order.getOrderId() + " is now " + order.getStatus() + ".");
        if (refund > 0) {
            System.out.println("Refund: " + money(refund) + " (the payment fee of " + money(order.getPaymentFee()) + " is not refunded)");
        } else {
            System.out.println("No refund needed.");
        }
    }

    static void viewAllOrders() {
        List<Order> orders = store.getAllOrders();
        if (orders.isEmpty()) {
            System.out.println("No orders yet.");
            return;
        }
        System.out.println("--- All Orders ---");
        System.out.printf("%-10s %-15s %5s %10s  %s%n", "Order ID", "Customer", "Lines", "Total", "Status");
        for (Order o : orders) {
            System.out.printf("%-10s %-15s %5d %10s  %s%n", o.getOrderId(), o.getCustomerName(), o.getItems().size(),
                    money(o.calculateTotal()), o.getStatus());
        }
    }
}
