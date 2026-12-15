
import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class WordAnalyzer {

    public static void main(String[] args) {

        String fileName = "sample_article.txt";
        StringBuilder content = new StringBuilder();

        try {
            Scanner scanner = new Scanner(new File(fileName));

            while (scanner.hasNextLine()) {
                content.append(scanner.nextLine()).append(" ");
            }

            scanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
            return;
        }

        String text = content.toString();

        String[] words = text.toLowerCase()
                .replaceAll("[^a-zA-Z0-9\\s]", "")
                .trim()
                .split("\\s+");

        int totalWords = text.trim().isEmpty() ? 0 : words.length;

        Set<String> uniqueWords = new HashSet<>(
                Arrays.asList(words)
        );

        Map<String, Integer> frequency = new HashMap<>();

        for (String word : words) {
            if (!word.isEmpty()) {
                frequency.put(word,
                        frequency.getOrDefault(word, 0) + 1);
            }
        }

        int sentenceCount = text.split("[.!?]+").length;

        double averageSentenceLength =
                sentenceCount == 0 ? 0 :
                (double) totalWords / sentenceCount;

        List<Map.Entry<String, Integer>> sortedWords =
                new ArrayList<>(frequency.entrySet());

        sortedWords.sort((a, b) ->
                b.getValue().compareTo(a.getValue()));

        System.out.println("\n===== WORD ANALYSIS REPORT =====");

        System.out.println("Total Words: " + totalWords);
        System.out.println("Unique Words: " + uniqueWords.size());

        System.out.printf(
                "Average Sentence Length: %.2f words%n",
                averageSentenceLength
        );

        System.out.println("\n===== TOP 10 FREQUENT WORDS =====");
        System.out.printf("%-20s %s%n", "Word", "Frequency");

        for (int i = 0; i < Math.min(10, sortedWords.size()); i++) {
            Map.Entry<String, Integer> entry = sortedWords.get(i);

            System.out.printf("%-20s %d%n",
                    entry.getKey(), entry.getValue());
        }
    }
}
