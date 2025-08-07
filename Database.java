// Database.java (simulated in-memory DB)

import java.util.HashMap;

public class Database {
    public static HashMap<String, Integer> wallet = new HashMap<>();
    public static HashMap<String, String> friends = new HashMap<>();

    public static void updateBalance(String user, int amount) {
        wallet.put(user, wallet.getOrDefault(user, 0) + amount);
    }

    public static int getBalance(String user) {
        return wallet.getOrDefault(user, 0);
    }

    public static void addFriend(String user, String friend) {
        friends.put(friend, user);
    }
}