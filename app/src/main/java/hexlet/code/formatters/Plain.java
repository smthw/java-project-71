package hexlet.code.formatters;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Plain {

    public static String format(List<Map<String, Object>> diff) {
        List<String> lines = new ArrayList<>();

        for (Map<String, Object> entry : diff) {
            String key = (String) entry.get("key");
            String type = (String) entry.get("type");

            Object oldValue = entry.get("oldValue");
            Object newValue = entry.get("newValue");

            String property = "Property '" + key + "'";

            switch (type) {
                case "added" ->
                        lines.add(property + " was added with value: " + formatValue(newValue));

                case "removed" -> lines.add(property + " was removed");

                case "changed" ->
                        lines.add(
                                property
                                        + " was updated. From "
                                        + formatValue(oldValue)
                                        + " to "
                                        + formatValue(newValue));

                case "unchanged" -> {}

                default -> throw new IllegalArgumentException("Unknown diff type: " + type);
            }
        }

        return String.join("\n", lines);
    }

    private static String formatValue(Object value) {
        if (value instanceof Map<?, ?> || value instanceof List<?>) {
            return "[complex value]";
        }

        if (value instanceof String) {
            return "'" + value + "'";
        }

        return String.valueOf(value);
    }
}
