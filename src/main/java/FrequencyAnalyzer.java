import java.math.BigInteger;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

final class FrequencyAnalyzer {
    static Result analyze(List<String> lines) {
        Map<BigInteger, Long> counts = lines.stream()
                .map(String::trim)
                .filter(line -> !line.isEmpty())
                .map(BigInteger::new)
                .collect(Collectors.groupingBy(number -> number, Collectors.counting()));

        var topThree = counts.entrySet().stream()
                .sorted(Map.Entry.<BigInteger, Long>comparingByValue(Comparator.reverseOrder())
                        .thenComparing(Map.Entry.comparingByKey()))
                .limit(3)
                .toList();

        var bottomThree = counts.entrySet().stream()
                .sorted(Map.Entry.<BigInteger, Long>comparingByValue()
                        .thenComparing(Map.Entry.comparingByKey()))
                .limit(3)
                .toList();

        if (topThree.size() < 3) {
            throw new IllegalArgumentException("The input must contain at least three distinct numbers.");
        }

        if (bottomThree.size() < 3) {
            throw new IllegalArgumentException("The input must contain at least three distinct numbers.");
        }

        BigInteger topProduct = topThree.stream()
                .map(Map.Entry::getKey)
                .reduce(BigInteger.ONE, BigInteger::multiply);
        BigInteger bottomProduct = bottomThree.stream()
                .map(Map.Entry::getKey)
                .reduce(BigInteger.ONE, BigInteger::multiply);

        return new Result(topThree, bottomThree, topProduct, bottomProduct);
    }

    record Result(List<Map.Entry<BigInteger, Long>> topThree,
                  List<Map.Entry<BigInteger, Long>> bottomThree,
                  BigInteger topProduct,
                  BigInteger bottomProduct) {
    }
}