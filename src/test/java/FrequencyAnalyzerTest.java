import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FrequencyAnalyzerTest {
    @Test
    void calculatesProductsForSampleInput() throws IOException {
        List<String> lines;
        try (var input = Objects.requireNonNull(getClass().getResourceAsStream("/sample_input.txt"))) {
            lines = new String(input.readAllBytes(), StandardCharsets.UTF_8).lines().toList();
        }

        var result = FrequencyAnalyzer.analyze(lines);

        assertEquals(List.of(57, 43, 76), result.topThree().stream()
                .map(entry -> entry.getKey().intValueExact())
                .toList());
        assertEquals(List.of(55, 45, 78), result.bottomThree().stream()
                .map(entry -> entry.getKey().intValueExact())
                .toList());
        assertEquals(new BigInteger("186276"), result.topProduct());
        assertEquals(new BigInteger("193050"), result.bottomProduct());
    }
}