package y2026.day2;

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

    private static int distance(int currentlyAt, int instruction) {
        int whereWeAt = PATTERN.indexOf(currentlyAt);
        int whereWeWant = PATTERN.indexOf(instruction);
        int diff = whereWeWant - whereWeAt;
        return diff > 0 ? diff : whereWeWant + PATTERN.length() - whereWeAt;
    }

}
