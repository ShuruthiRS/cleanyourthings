import com.mongodb.MongoClientSettings;
import com.mongodb.ServerApi;
import com.mongodb.ServerApiVersion;
import com.mongodb.client.*;
import org.bson.Document;
import java.util.List;
import java.util.Scanner;
import static com.mongodb.client.model.Sorts.descending;
public class LaundryOrder {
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
            boolean running = true;
            while (running) {
                System.out.println("\n==============================");
                System.out.println("       LAUNDRY SERVICE MENU");
                System.out.println("==============================");
                System.out.println("1. Show Price List");
                System.out.println("2. Place New Order");
                System.out.println("3. View Order History");
                System.out.println("4. Customer approve the order and comments");
                System.out.println("5. Worker approve the order for delivery");
                System.out.println("6. Exit");
                System.out.print("\nEnter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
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
                        break;
                    case 2:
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
                        String customer_name = sc.nextLine();
                        System.out.print("Enter customer phone: ");
                        long customer_phone = sc.nextLong();
                        sc.nextLine();
                        System.out.print("Enter address: ");
                        String address = sc.nextLine();
                        System.out.print("Enter email: ");
                        String email = sc.nextLine();
                        System.out.println("\nEnter quantities for each item:");
                        System.out.print("Shirt Wash & Fold: ");
                        int swf = sc.nextInt();
                        System.out.print("Shirt Wash & Iron: ");
                        int swi = sc.nextInt();
                        System.out.print("Shirt Dry Clean: ");
                        int sdc = sc.nextInt();
                        System.out.print("Jeans Wash & Fold: ");
                        int jwf = sc.nextInt();
                        System.out.print("Jeans Wash & Iron: ");
                        int jwi = sc.nextInt();
                        System.out.print("Jeans Dry Clean: ");
                        int jdc = sc.nextInt();
                        System.out.print("Dress Wash & Fold: ");
                        int dwf = sc.nextInt();
                        System.out.print("Dress Wash & Iron: ");
                        int dwi = sc.nextInt();
                        System.out.print("Dress Dry Clean: ");
                        int ddc = sc.nextInt();
                        System.out.print("Bedsheet Wash & Fold: ");
                        int bwf = sc.nextInt();
                        System.out.print("Bedsheet Iron Only: ");
                        int bio = sc.nextInt();
                        System.out.print("Jacket Dry Clean: ");
                        int jck = sc.nextInt();
                        System.out.print("Socks Wash & Fold: ");
                        int sw = sc.nextInt();
                        System.out.print("Curtains Wash & Fold: ");
                        int cw = sc.nextInt();
                        System.out.print("Uniform Wash & Iron: ");
                        int uw = sc.nextInt();
                        int total = swf * 30 + swi * 40 + sdc * 60 + jwf * 40 + jwi * 50 + jdc * 70 +
                                dwf * 50 + dwi * 60 + ddc * 90 + bwf * 80 + bio * 50 +
                                jck * 120 + sw * 10 + cw * 100 + uw * 45;
                        Document order = new Document("order_id", customer_id)
                                .append("customer_name", customer_name)
                                .append("customer_phone", customer_phone)
                                .append("address", address)
                                .append("customer_email", email)
                                .append("shirt_wash_fold", swf)
                                .append("shirt_wash_iron", swi)
                                .append("shirt_dry_clean", sdc)
                                .append("jeans_wash_fold", jwf)
                                .append("jeans_wash_iron", jwi)
                                .append("jeans_dry_clean", jdc)
                                .append("dress_wash_fold", dwf)
                                .append("dress_wash_iron", dwi)
                                .append("dress_dry_clean", ddc)
                                .append("bedsheet_wash_fold", bwf)
                                .append("bedsheet_iron_only", bio)
                                .append("jacket_dry_clean", jck)
                                .append("socks_wash_fold", sw)
                                .append("curtains_wash_fold", cw)
                                .append("uniform_wash_iron", uw)
                                .append("total_price", total)
                                .append("status", "Pending");
                        collection.insertOne(order);
                        System.out.println("\nOrder placed successfully!");
                        System.out.println("Order ID: " + customer_id);
                        System.out.println("Total Amount: Rs." + total);
                        System.out.println("Order Status: Pending");
                        break;
                    case 3:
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
                        break;
                    case 4:
                        System.out.print("\nEnter Order ID to add a comment and approve the order: ");
                        int orderIdForComment = sc.nextInt();
                        sc.nextLine();
                        Document queryComment = new Document("order_id", orderIdForComment);
                        Document orderComment = collection.find(queryComment).first();
                        if (orderComment != null) {
                            System.out.println("Order found for Customer: " + orderComment.getString("customer_name"));
                            String currentStatus = orderComment.getString("status");
                            System.out.print("Enter your comment: ");
                            String comment = sc.nextLine();
                            collection.updateOne(queryComment, new Document("$push", new Document("comments", comment)));
                            if (currentStatus.equalsIgnoreCase("Ready for Delivery")) {
                                collection.updateOne(queryComment, new Document("$set", new Document("status", "Delivered")));
                                System.out.println("Comment added and order marked as Delivered for Order ID: " + orderIdForComment);
                            } else if (currentStatus.equalsIgnoreCase("Delivered")) {
                                System.out.println("This order is already marked as Delivered. Comment added successfully.");
                            } else {
                                System.out.println("Comment added successfully. (Current status: " + currentStatus + ")");
                            }
                        } else {
                            System.out.println("No order found with ID: " + orderIdForComment);
                        }
                        break;
                    case 5:
                        System.out.print("\nEnter Worker Password to Continue: ");
                        String password = sc.nextLine();
                        String correctPassword = "l@123";
                        if (!password.equals(correctPassword)) {
                            System.out.println("Incorrect password! Access denied.");
                            break;
                        }
                        System.out.print("\nEnter Order ID to mark as Ready for Delivery: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();
                        Document query = new Document("order_id", updateId);
                        Document orderToUpdate = collection.find(query).first();
                        if (orderToUpdate != null) {
                            String currentStatus = orderToUpdate.getString("status");

                            if (currentStatus.equalsIgnoreCase("Ready for Delivery")) {
                                System.out.println("This order is already marked as Ready for Delivery.");
                            } else {
                                collection.updateOne(query, new Document("$set", new Document("status", "Ready for Delivery")));
                                System.out.println("Order ID " + updateId + " is now marked as Ready for Delivery.");
                            }
                        } else {
                            System.out.println("No order found with ID: " + updateId);
                        }
                        break;
                    case 6:
                        running = false;
                        System.out.println("\nThank you for using our Laundry Service!");
                        System.out.println("Have a fresh and wonderful day!");
                        break;

                    default:
                        System.out.println("Invalid choice. Please try again!");
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}