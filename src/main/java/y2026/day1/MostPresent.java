package y2026.day1;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;

public class MostPresent {
    public static int findMostPresent(String input) {
        Map<Integer, Integer> oftennessMap = Arrays.stream(input.split("\\n"))
                .map(Integer::parseInt)
                .collect(Collectors.toMap(key -> key, value -> 1, Integer::sum));
        System.out.println(oftennessMap);
        return oftennessMap.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(
                        Comparator.reverseOrder() // secret of top/bottom!
                                )
                )
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce(1, (a,b) -> a*b);
    }
}
