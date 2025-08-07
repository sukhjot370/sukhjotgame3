// MatchmakingService.java
import java.util.LinkedList;
import java.util.Queue;

public class MatchmakingService {
    private Queue<String> waitingPlayers = new LinkedList<>();

    public String findMatch(String playerId) {
        if (!waitingPlayers.isEmpty()) {
            String opponent = waitingPlayers.poll();
            return opponent;
        } else {
            waitingPlayers.add(playerId);
            return null;
        }
    }
}