// UPIManager.java (simulated UPI transactions)

public class UPIManager {
    public static void sendToUser(String upiId, int amount) {
        System.out.println("₹" + amount + " sent to " + upiId + " via UPI.");
    }

    public static void receiveFromUser(String upiId, int amount) {
        System.out.println("₹" + amount + " received from " + upiId + " via UPI.");
    }
}