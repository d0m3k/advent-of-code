package y2026.day2;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class RobotsPath {
    private static final String PATTERN = "roygbv";

    public static int travelDistance(String input) {
        int result = 0;
        int currentlyAt = 'r';
        for (int i = 0; i < input.length(); i++) {
            int instruction = input.charAt(i);
            int move = distance(currentlyAt, instruction);
            result += move;
            currentlyAt = instruction;
        }
        return result;
    }

    public static int travelMaximise(String input) {
        int result = 0;
        int currentlyAt = 'r';
        Map<Character, Integer> availableMoves = new HashMap<>();
        for (int i = 0; i < input.length(); i++) {
            availableMoves.put(input.charAt(i), availableMoves.getOrDefault(input.charAt(i), 0) + 1);
        }
        for (int i = 0; i < input.length(); i++) {
            Move bestMove = bestMove(availableMoves, currentlyAt);
            result += bestMove.distance;
            currentlyAt = bestMove.finishAt;
        }
        return result;
    }

    private static Move bestMove(Map<Character, Integer> availableMoves, int currentlyAt) {
        Optional<Move> bestMove = availableMoves
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() > 0)
                .map(e -> new Move(e.getKey(), distance(currentlyAt, e.getKey())))
                .max(Comparator.comparing(move -> move.distance));
        bestMove.ifPresent(move -> {
            availableMoves.put(move.finishAt,  availableMoves.get(move.finishAt) - 1);
        });
        return bestMove.orElseThrow();
    }

    private record Move(char finishAt, int distance) {}

    private static int distance(int currentlyAt, int instruction) {
        int whereWeAt = PATTERN.indexOf(currentlyAt);
        int whereWeWant = PATTERN.indexOf(instruction);
        int diff = whereWeWant - whereWeAt;
        return diff > 0 ? diff : whereWeWant + PATTERN.length() - whereWeAt;
    }

}
