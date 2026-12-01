
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.Collections;

public class WordAnalyzer {

    public static void main(String[] args) {

        int totalWords = 0;
        int totalSentences = 0;

        HashMap<String, Integer> wordCount = new HashMap<>();

        try {
            BufferedReader reader = new BufferedReader(
                new FileReader("sample_article.txt")
            );

            String line;

            while ((line = reader.readLine()) != null) {

                String[] words = line.toLowerCase().split("\\W+");
                String[] sentences = line.split("[.!?]+");

for (String sentence : sentences) {

    if (!sentence.trim().isEmpty()) {
        totalSentences++;
    }
}

                for (String word : words) {

                    if (!word.isEmpty()) {

                        totalWords++;

                        wordCount.put(
                            word,
                            wordCount.getOrDefault(word, 0) + 1
                        );
                    }
                }
            }

            reader.close();

            System.out.println("===== WORD ANALYSIS =====");

            System.out.println("Total Words: " + totalWords);

            System.out.println("Unique Words: " + wordCount.size());
            double averageLength = (double) totalWords / totalSentences;

System.out.println("Total Sentences: " + totalSentences);

System.out.printf("Average Sentence Length: %.2f%n", averageLength);

            System.out.println("\n===== WORD FREQUENCY =====");
            for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {

    System.out.println(
        entry.getKey() + " : " + entry.getValue()
    );
}

            ArrayList<Map.Entry<String, Integer>> sortedWords =
    new ArrayList<>(wordCount.entrySet());

Collections.sort(sortedWords, (a, b) ->
    b.getValue().compareTo(a.getValue())
);

System.out.println("\n===== TOP 10 MOST FREQUENT WORDS =====");

int count = 0;

for (Map.Entry<String, Integer> entry : sortedWords) {

    if (count == 10) {
        break;
    }

    System.out.println(
        entry.getKey() + " : " + entry.getValue()
    );

    count++;
}

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
