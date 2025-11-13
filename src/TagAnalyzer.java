import java.io.*;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.regex.*;

public class TagAnalyzer {

    public static Map<String, Integer> countTags(URL url) throws IOException {
        Map<String, Integer> map = new HashMap<>();
        Pattern tagPattern = Pattern.compile("<\\s*([a-zA-Z][a-zA-Z0-9]*)\\b");

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(url.openStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                Matcher m = tagPattern.matcher(line);
                while (m.find()) {
                    String tag = m.group(1).toLowerCase();
                    map.put(tag, map.getOrDefault(tag, 0) + 1);
                }
            }
        }
        return map;
    }

    public static void printAlphabetical(Map<String, Integer> tags) {
        System.out.println("\nTags (A→Z):");
        tags.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(e -> System.out.printf("%-12s : %d%n", e.getKey(), e.getValue()));
    }

    public static void printByFrequency(Map<String, Integer> tags) {
        System.out.println("\nTags by frequency:");
        tags.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue()
                        .thenComparing(Map.Entry::getKey))
                .forEach(e -> System.out.printf("%-12s : %d%n", e.getKey(), e.getValue()));
    }
}
