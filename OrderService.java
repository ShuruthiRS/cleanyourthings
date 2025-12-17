import com.mongodb.client.*;
import org.bson.Document;
import java.util.List;
import java.util.Scanner;
import static com.mongodb.client.model.Sorts.descending;

public class OrderService {
    private final MongoCollection<Document> collection;
    private final Scanner sc;

    public OrderService(MongoCollection<Document> collection, Scanner sc) {
        this.collection = collection;
        this.sc = sc;
    }

    public void showPriceList() {
        System.out.println("\n===== PRICE LIST =====");
        System.out.println("Shirt Wash & Fold: Rs.30");
        System.out.println("Shirt Wash & Iron: Rs.40");
        System.out.println("Shirt Dry Clean: Rs.60");
        System.out.println("Jeans Wash & Fold: Rs.40");
        System.out.println("Jeans Wash & Iron: Rs.50");
        System.out.println("Jeans Dry Clean: Rs.70");
        System.out.println("Dress Wash & Fold: Rs.50");
        System.out.println("Dress Wash & Iron: Rs.60");
        System.out.println("Dress Dry Clean: Rs.90");
        System.out.println("Bedsheet Wash & Fold: Rs.80");
        System.out.println("Bedsheet Iron Only: Rs.50");
        System.out.println("Jacket Dry Clean: Rs.120");
        System.out.println("Socks Wash & Fold: Rs.10");
        System.out.println("Curtains Wash & Fold: Rs.100");
        System.out.println("Uniform Wash & Iron: Rs.45");
    }

    public void placeNewOrder() {
        int customer_id = 101;
        Document lastDoc = collection.find().sort(descending("order_id")).first();
        if (lastDoc != null && lastDoc.containsKey("order_id")) {
            Object idObj = lastDoc.get("order_id");
            if (idObj instanceof Integer) {
                customer_id = (Integer) idObj + 1;
            } else if (idObj instanceof String) {
                customer_id = Integer.parseInt((String) idObj) + 1;
            }
        }

        System.out.print("\nEnter customer name: ");
        String name = sc.nextLine();

        System.out.print("Enter customer phone: ");
        long phone = sc.nextLong();
        sc.nextLine();

        System.out.print("Enter address: ");
        String address = sc.nextLine();

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        System.out.println("\nEnter quantities for each item:");
        int swf = ask("Shirt Wash & Fold", 30);
        int swi = ask("Shirt Wash & Iron", 40);
        int sdc = ask("Shirt Dry Clean", 60);
        int jwf = ask("Jeans Wash & Fold", 40);
        int jwi = ask("Jeans Wash & Iron", 50);
        int jdc = ask("Jeans Dry Clean", 70);
        int dwf = ask("Dress Wash & Fold", 50);
        int dwi = ask("Dress Wash & Iron", 60);
        int ddc = ask("Dress Dry Clean", 90);
        int bwf = ask("Bedsheet Wash & Fold", 80);
        int bio = ask("Bedsheet Iron Only", 50);
        int jck = ask("Jacket Dry Clean", 120);
        int sw = ask("Socks Wash & Fold", 10);
        int cw = ask("Curtains Wash & Fold", 100);
        int uw = ask("Uniform Wash & Iron", 45);

        int total = swf * 30 + swi * 40 + sdc * 60 + jwf * 40 + jwi * 50 + jdc * 70 +
                dwf * 50 + dwi * 60 + ddc * 90 + bwf * 80 + bio * 50 +
                jck * 120 + sw * 10 + cw * 100 + uw * 45;

        Document order = new Document("order_id", customer_id)
                .append("customer_name", name)
                .append("customer_phone", phone)
                .append("address", address)
                .append("customer_email", email)
                .append("total_price", total)
                .append("status", "Pending");

        collection.insertOne(order);

        System.out.println("\n✅ Order placed successfully!");
        System.out.println("Order ID: " + customer_id);
        System.out.println("Total Amount: Rs." + total);
        System.out.println("Order Status: Pending");
    }

    private int ask(String item, int price) {
        System.out.print(item + ": ");
        return sc.nextInt();
    }

    public void viewOrderHistory() {
        System.out.print("\nEnter your phone number: ");
        long ph = sc.nextLong();
        sc.nextLine();

        FindIterable<Document> results = collection.find(new Document("customer_phone", ph));
        boolean found = false;

        for (Document doc : results) {
            found = true;
            System.out.println("\n===== ORDER SUMMARY =====");
            System.out.println("Order ID: " + doc.get("order_id"));
            System.out.println("Customer Name: " + doc.getString("customer_name"));
            System.out.println("Email: " + doc.getString("customer_email"));
            System.out.println("Phone: " + doc.getLong("customer_phone"));
            System.out.println("Address: " + doc.getString("address"));
            System.out.println("Total Amount: Rs-" + doc.getInteger("total_price"));
            System.out.println("Status: " + doc.getString("status"));

            List<String> comments = doc.getList("comments", String.class);
            if (comments != null && !comments.isEmpty()) {
                System.out.println("\nComments:");
                for (int i = 0; i < comments.size(); i++) {
                    System.out.println((i + 1) + ". " + comments.get(i));
                }
            } else {
                System.out.println("\nNo comments available.");
            }
            System.out.println("==========================");
        }

        if (!found) {
            System.out.println("No orders found for the given phone number.");
        }
    }
}
