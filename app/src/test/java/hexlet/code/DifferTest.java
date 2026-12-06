package hexlet.code;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class DifferTest {
    private static final String FIXTURES_DIR = "src/test/resources";

    private static String getFixturePath(String fileName) {
        return Path.of(FIXTURES_DIR, fileName).toString();
    }

    private static String readFixture(String fileName) throws Exception {
        return Files.readString(Path.of(getFixturePath(fileName))).stripTrailing();
    }

    @ParameterizedTest
    @CsvSource({
        "json, stylish, expected-flat-stylish.txt",
        "json, plain, expected-flat-plain.txt",
        "json, json, expected-json.json",
        "json, default, expected-flat-stylish.txt",
        "yml, stylish, expected-flat-stylish.txt",
        "yml, plain, expected-flat-plain.txt",
        "yml, json, expected-json.json",
        "yml, default, expected-flat-stylish.txt"
    })
    void testGenerate(String inputFormat, String outputFormat, String expectedFile)
            throws Exception {

        String filePath1 = getFixturePath("f1." + inputFormat);
        String filePath2 = getFixturePath("f2." + inputFormat);

        String expected = readFixture(expectedFile);
        String actual;

        if (outputFormat.equals("default")) {
            actual = Differ.generate(filePath1, filePath2);
        } else {
            actual = Differ.generate(filePath1, filePath2, outputFormat);
        }

        if (outputFormat.equals("json")) {
            ObjectMapper mapper = new ObjectMapper();
            assertEquals(mapper.readTree(expected), mapper.readTree(actual));
        } else {
            assertEquals(expected, actual);
        }
    }

    @Test
    void testFirstFileNotFound() {
        assertThrows(
                Exception.class,
                () ->
                        Differ.generate(
                                getFixturePath("nonexistent.json"), getFixturePath("f2.json")));
    }

    @Test
    void testSecondFileNotFound() {
        assertThrows(
                Exception.class,
                () ->
                        Differ.generate(
                                getFixturePath("f1.json"), getFixturePath("nonexistent.json")));
    }

    @Test
    void testGenerateIdenticalFiles() throws Exception {
        String expected = readFixture("expected-identical.txt");

        String actual = Differ.generate(getFixturePath("f1.json"), getFixturePath("f1.json"));

        assertEquals(expected, actual);
    }

    @Test
    void testGenerateNested() throws Exception {
        String expected = readFixture("expected-stylish.txt");

        String actual = Differ.generate(getFixturePath("f3.json"), getFixturePath("f4.json"));

        assertEquals(expected, actual);
    }

    @Test
    void testGeneratePlainNested() throws Exception {
        String expected = readFixture("expected-plain.txt");

        String actual =
                Differ.generate(getFixturePath("f3.json"), getFixturePath("f4.json"), "plain");

        assertEquals(expected, actual);
    }

    @Test
    void testGenerateExplicitStylish() throws Exception {
        String expected = readFixture("expected-stylish.txt");

        String actual =
                Differ.generate(getFixturePath("f3.json"), getFixturePath("f4.json"), "stylish");

        assertEquals(expected, actual);
    }

    @Test
    void testGeneratePlainIdenticalFiles() throws Exception {
        String actual =
                Differ.generate(getFixturePath("f1.json"), getFixturePath("f1.json"), "plain");

        assertEquals("", actual);
    }

    @Test
    void testUnknownFormat() {
        var exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () ->
                                Differ.generate(
                                        getFixturePath("f1.json"),
                                        getFixturePath("f2.json"),
                                        "unknown"));

        assertEquals("Unknown format: unknown", exception.getMessage());
    }
}
