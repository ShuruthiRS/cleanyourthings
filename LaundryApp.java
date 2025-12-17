import com.mongodb.MongoClientSettings;
import com.mongodb.ServerApi;
import com.mongodb.ServerApiVersion;
import com.mongodb.client.*;
import org.bson.Document;
import java.util.Scanner;

public class LaundryApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String uri = "mongodb+srv://harishv2021ai:DK12xpguurVBUKUE@database.lnoatsu.mongodb.net/";
        MongoClientSettings settings = MongoClientSettings.builder()
                .applyConnectionString(new com.mongodb.ConnectionString(uri))
                .serverApi(ServerApi.builder().version(ServerApiVersion.V1).build())
                .build();

        try (MongoClient mongoClient = MongoClients.create(settings)) {
            MongoDatabase db = mongoClient.getDatabase("laundary");
            MongoCollection<Document> collection = db.getCollection("laundaryorder");

            OrderService orderService = new OrderService(collection, sc);
            ApprovalService approvalService = new ApprovalService(collection, sc);

            boolean running = true;

            while (running) {
                System.out.println("\n==============================");
                System.out.println("       LAUNDRY SERVICE MENU");
                System.out.println("==============================");
                System.out.println("1. Show Price List");
                System.out.println("2. Place New Order");
                System.out.println("3. View Order History");
                System.out.println("4. Customer Approve & Comment");
                System.out.println("5. Worker Approve for Delivery");
                System.out.println("6. Exit");
                System.out.print("\nEnter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1 -> orderService.showPriceList();
                    case 2 -> orderService.placeNewOrder();
                    case 3 -> orderService.viewOrderHistory();
                    case 4 -> approvalService.customerApprove();
                    case 5 -> approvalService.workerApprove();
                    case 6 -> {
                        running = false;
                        System.out.println("\nThank you for using our Laundry Service!");
                        System.out.println("Have a fresh and wonderful day!");
                    }
                    default -> System.out.println("Invalid choice. Please try again!");
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}

class ApprovalService {
    private final MongoCollection<Document> collection;
    private final Scanner sc;

    public ApprovalService(MongoCollection<Document> collection, Scanner sc) {
        this.collection = collection;
        this.sc = sc;
    }

    public void customerApprove() {
        System.out.print("\nEnter Order ID to add comment and approve: ");
        int orderId = sc.nextInt();
        sc.nextLine();

        Document query = new Document("order_id", orderId);
        Document order = collection.find(query).first();

        if (order != null) {
            System.out.println("Order found for Customer: " + order.getString("customer_name"));
            String currentStatus = order.getString("status");

            System.out.print("Enter your comment: ");
            String comment = sc.nextLine();

            collection.updateOne(query, new Document("$push", new Document("comments", comment)));

            if (currentStatus.equalsIgnoreCase("Ready for Delivery")) {
                collection.updateOne(query, new Document("$set", new Document("status", "Delivered")));
                System.out.println("Order marked as Delivered.");
            } else if (currentStatus.equalsIgnoreCase("Delivered")) {
                System.out.println("This order is already delivered. Comment added successfully.");
            } else {
                System.out.println("Comment added successfully (Current status: " + currentStatus + ")");
            }
        } else {
            System.out.println("No order found with ID: " + orderId);
        }
    }

    public void workerApprove() {
        System.out.print("\nEnter Worker Password: ");
        String password = sc.nextLine();
        String correctPassword = "l@123";

        if (!password.equals(correctPassword)) {
            System.out.println("Incorrect password! Access denied.");
            return;
        }

        System.out.print("\nEnter Order ID to mark as Ready for Delivery: ");
        int updateId = sc.nextInt();
        sc.nextLine();

        Document query = new Document("order_id", updateId);
        Document order = collection.find(query).first();

        if (order != null) {
            String currentStatus = order.getString("status");

            if (currentStatus.equalsIgnoreCase("Ready for Delivery")) {
                System.out.println("This order is already marked as Ready for Delivery.");
            } else {
                collection.updateOne(query, new Document("$set", new Document("status", "Ready for Delivery")));
                System.out.println("Order ID " + updateId + " is now Ready for Delivery.");
            }
        } else {
            System.out.println("No order found with ID: " + updateId);
        }
    }
}
