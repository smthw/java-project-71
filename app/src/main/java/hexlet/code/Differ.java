package hexlet.code;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;

public class Differ {
    public static String generate(String filePath1, String filePath2, String formatName)
            throws Exception {
        Path path1 = Paths.get(filePath1).toAbsolutePath().normalize();
        Path path2 = Paths.get(filePath2).toAbsolutePath().normalize();

        if (!Files.exists(path1)) {
            throw new Exception("File '" + path1 + "' does not exist");
        }

        if (!Files.exists(path2)) {
            throw new Exception("File '" + path2 + "' does not exist");
        }

        Map<String, Object> content1 = Parser.parse(Files.readString(path1), getFormat(path1));
        Map<String, Object> content2 = Parser.parse(Files.readString(path2), getFormat(path2));

        var diff = DiffBuilder.build(content1, content2);

        return Formatter.format(diff, formatName);
    }

    public static String generate(String filePath1, String filePath2) throws Exception {
        return generate(filePath1, filePath2, "stylish");
    }

    private static String getFormat(Path path) {
        String fileName = path.getFileName().toString();
        int lastDot = fileName.lastIndexOf('.');

        if (lastDot == -1) {
            throw new IllegalArgumentException("Cannot determine file format: " + fileName);
        }

        return fileName.substring(lastDot + 1);
    }
}
