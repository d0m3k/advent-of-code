package y2026.day3;

import java.util.List;

public class SquaresInTheForest {

    private static final char TREE = '#';

    // suboptimal but will work: for each field you start in, try to draw square up to (border) by checking four corners
    // and ++ if present
    public static int countSquares(String forestInput) {
        int result = 0;
        List<String> forestRows = forestInput.lines()
                .map(String::trim)
                .toList();
        for (int i = 0; i < forestRows.size(); i++) {
            for (int j = 0; j < forestRows.getFirst().length(); j++) {
                result += findMyTrees(i, j, forestRows);
            }
        }
        return result;
    }

    private static int findMyTrees(int i, int j, List<String> forestRows) {
        char current = forestRows.get(i).charAt(j);
        if (current != TREE) {
            return 0;
        }
        int result = 0;
        for (int k = 1; k < forestRows.size() - i && k < forestRows.size() - j; k++) {
            if (tryTree(i, j, forestRows, k)) {
                result++;
            }
        }
        return result;
    }

    private static boolean tryTree(int i, int j, List<String> forestRows, int k) {
        char left = forestRows.get(i).charAt(j);
        char right = forestRows.get(i).charAt(j+k);
        char bottomLeft = forestRows.get(i+k).charAt(j);
        char bottomRight = forestRows.get(i+k).charAt(j+k);


        return left == TREE && right == TREE && bottomRight == TREE && bottomLeft == TREE;
    }


}
