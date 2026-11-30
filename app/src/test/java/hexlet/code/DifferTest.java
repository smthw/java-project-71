package hexlet.code;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;

class DifferTest {

    @Test
    void testGenerate() throws Exception {
        String expected =
                """
                {
                  - follow: false
                    host: hexlet.io
                  - proxy: 123.234.53.22
                  - timeout: 50
                  + timeout: 20
                  + verbose: true
                }""";

        String actual = Differ.generate("src/test/resources/f1.json", "src/test/resources/f2.json");

        assertEquals(expected, actual);
    }

    @Test
    void testFirstFileNotFound() {
        assertThrows(
                Exception.class,
                () ->
                        Differ.generate(
                                "src/test/resources/nonexistent.json",
                                "src/test/resources/f2.json"));
    }

    @Test
    void testSecondFileNotFound() {
        assertThrows(
                Exception.class,
                () ->
                        Differ.generate(
                                "src/test/resources/f1.json",
                                "src/test/resources/nonexistent.json"));
    }

    @Test
    void testGenerateYaml() throws Exception {
        String expected =
                """
                {
                  - follow: false
                    host: hexlet.io
                  - proxy: 123.234.53.22
                  - timeout: 50
                  + timeout: 20
                  + verbose: true
                }""";

        String actual = Differ.generate("src/test/resources/f1.yml", "src/test/resources/f2.yml");

        assertEquals(expected, actual);
    }

    @Test
    void testGenerateIdenticalFiles() throws Exception {
        String expected =
                """
            {
                follow: false
                host: hexlet.io
                proxy: 123.234.53.22
                timeout: 50
            }""";

        String actual = Differ.generate("src/test/resources/f1.json", "src/test/resources/f1.json");

        assertEquals(expected, actual);
    }

    @Test
    void testGenerateNested() throws Exception {
        String expected =
                Files.readString(Path.of("src/test/resources/expected-stylish.txt"))
                        .stripTrailing();

        String actual = Differ.generate("src/test/resources/f3.json", "src/test/resources/f4.json");

        assertEquals(expected, actual);
    }

    @Test
    void testGeneratePlainJson() throws Exception {
        String expected =
                Files.readString(Path.of("src/test/resources/expected-plain.txt")).stripTrailing();

        String actual =
                Differ.generate(
                        "src/test/resources/f3.json", "src/test/resources/f4.json", "plain");

        assertEquals(expected, actual);
    }

    @Test
    void testGeneratePlainYaml() throws Exception {
        String expected =
                """
                Property 'follow' was removed
                Property 'proxy' was removed
                Property 'timeout' was updated. From 50 to 20
                Property 'verbose' was added with value: true""";

        String actual =
                Differ.generate("src/test/resources/f1.yml", "src/test/resources/f2.yml", "plain");

        assertEquals(expected, actual);
    }

    @Test
    void testGeneratePlainIdenticalFiles() throws Exception {
        String actual =
                Differ.generate(
                        "src/test/resources/f1.json", "src/test/resources/f1.json", "plain");

        assertEquals("", actual);
    }

    @Test
    void testGenerateExplicitStylish() throws Exception {
        String expected =
                Files.readString(Path.of("src/test/resources/expected-stylish.txt"))
                        .stripTrailing();

        String actual =
                Differ.generate(
                        "src/test/resources/f3.json", "src/test/resources/f4.json", "stylish");

        assertEquals(expected, actual);
    }

    @Test
    void testUnknownFormat() {
        var exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () ->
                                Differ.generate(
                                        "src/test/resources/f1.json",
                                        "src/test/resources/f2.json",
                                        "unknown"));

        assertEquals("Unknown format: unknown", exception.getMessage());
    }

    @Test
    void testGenerateJsonFormatFromJson() throws Exception {
        String expected = Files.readString(Path.of("src/test/resources/expected-json.json"));

        String actual =
                Differ.generate("src/test/resources/f1.json", "src/test/resources/f2.json", "json");

        ObjectMapper mapper = new ObjectMapper();

        assertEquals(mapper.readTree(expected), mapper.readTree(actual));
    }

    @Test
    void testGenerateJsonFormatFromYaml() throws Exception {
        String expected = Files.readString(Path.of("src/test/resources/expected-json.json"));

        String actual =
                Differ.generate("src/test/resources/f1.yml", "src/test/resources/f2.yml", "json");

        ObjectMapper mapper = new ObjectMapper();

        assertEquals(mapper.readTree(expected), mapper.readTree(actual));
    }
}
