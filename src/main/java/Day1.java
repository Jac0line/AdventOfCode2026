import java.io.IOException;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;

void main() throws IOException {
    Map<BigInteger, Long> counts = Files.readAllLines(Path.of("input.txt")).stream()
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

    topThree.forEach(entry -> System.out.println(entry.getKey() + " occurs " + entry.getValue() + " times"));

    bottomThree.forEach(entry -> System.out.println(entry.getKey() + " occurs " + entry.getValue() + " times"));

    BigInteger product = topThree.stream()
            .map(Map.Entry::getKey)
            .reduce(BigInteger.ONE, BigInteger::multiply);
    System.out.println("Product: " + product);

    BigInteger productBottom = bottomThree.stream()
            .map(Map.Entry::getKey)
            .reduce(BigInteger.ONE, BigInteger::multiply);
    System.out.println("productBottom: " + productBottom);
}
