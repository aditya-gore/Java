/**
 * Exercise 01 Solution: Word frequency using a Map.
 */
import java.util.*;

public class Exercise01Solution {

    public static void main(String[] args) {
        System.out.println("=== Word Frequency ===\n");

        List<String> words = Arrays.asList("apple", "banana", "apple", "cherry", "banana", "apple");
        Map<String, Integer> freq = countWords(words);
        System.out.println(freq);
    }

    public static Map<String, Integer> countWords(List<String> words) {
        Map<String, Integer> map = new HashMap<>();
        for (String word : words) {
            map.merge(word, 1, Integer::sum);
        }
        return map;
    }
}
