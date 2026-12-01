import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

void main() throws IOException {
    var result = FrequencyAnalyzer.analyze(Files.readAllLines(Path.of("src/main/resources/input.txt")));

    result.topThree().forEach(entry -> System.out.println(entry.getKey() + " occurs " + entry.getValue() + " times"));
    result.bottomThree().forEach(entry -> System.out.println(entry.getKey() + " occurs " + entry.getValue() + " times"));
    System.out.println("Product: " + result.topProduct());
    System.out.println("productBottom: " + result.bottomProduct());
}
