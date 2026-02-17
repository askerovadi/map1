import java.util.*;

public class mappractice2 {
    public static void main(String[] args) {

        // 12
        System.out.println("Word Frequency Counter");
        String text = "Java is fun and Java is powerful and fun";
        String[] words = text.toLowerCase().split(" ");

        HashMap<String, Integer> wordFreq = new HashMap<>();
        for (String w : words) {
            wordFreq.put(w, wordFreq.getOrDefault(w, 0) + 1);
        }
        System.out.println(wordFreq);
        System.out.println();

        // 13
        System.out.println("Character Frequency");
        String s = "Mississippi";
        HashMap<Character, Integer> charFreq = new HashMap<>();

        for (char c : s.toCharArray()) {
            charFreq.put(c, charFreq.getOrDefault(c, 0) + 1);
        }
        System.out.println(charFreq);

        char maxChar = 0;
        int maxCount = 0;
        for (Map.Entry<Character, Integer> e : charFreq.entrySet()) {
            if (e.getValue() > maxCount) {
                maxCount = e.getValue();
                maxChar = e.getKey();
            }
        }
        System.out.println("Most frequent char: " + maxChar);
        System.out.println();

        // 14
        System.out.println("Group Words by Length");
        String[] arr = {"hi", "book", "java", "sun", "loop", "map"};
        HashMap<Integer, ArrayList<String>> byLength = new HashMap<>();

        for (String w : arr) {
            byLength.computeIfAbsent(w.length(), k -> new ArrayList<>()).add(w);
        }
        System.out.println(byLength);
        System.out.println();

        // 15
        System.out.println("First Non-Repeating Character");
        String str = "swiss";
        HashMap<Character, Integer> freq = new HashMap<>();

        for (char c : str.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        Character firstUnique = null;
        for (char c : str.toCharArray()) {
            if (freq.get(c) == 1) {
                firstUnique = c;
                break;
            }
        }
        System.out.println(firstUnique != null ? firstUnique : "None");
        System.out.println();

        // 16
        System.out.println("Two Sum");
        int[] nums = {2, 7, 11, 15};
        int target = 9;

        HashMap<Integer, Integer> indexMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (indexMap.containsKey(need)) {
                System.out.println("Indices: " + indexMap.get(need) + ", " + i);
                break;
            }
            indexMap.put(nums[i], i);
        }
        System.out.println();

        // 17. Detect Duplicates with Map
        System.out.println("17. Detect Duplicates");
        String[] fruits = {"apple", "banana", "apple", "orange", "banana", "kiwi"};
        HashMap<String, Integer> fruitFreq = new HashMap<>();

        for (String f : fruits) {
            fruitFreq.put(f, fruitFreq.getOrDefault(f, 0) + 1);
        }

        System.out.println("Unique:");
        for (Map.Entry<String, Integer> e : fruitFreq.entrySet()) {
            if (e.getValue() == 1) {
                System.out.println(e.getKey());
            }
        }

        System.out.println("Duplicates:");
        for (Map.Entry<String, Integer> e : fruitFreq.entrySet()) {
            if (e.getValue() > 1) {
                System.out.println(e.getKey() + " = " + e.getValue());
            }
        }
        System.out.println();

        // 18
        System.out.println("Equals & Order");
        HashMap<String, Integer> m1 = new HashMap<>();
        HashMap<String, Integer> m2 = new HashMap<>();

        m1.put("A", 1);
        m1.put("B", 2);

        m2.put("B", 2);
        m2.put("A", 1);

        System.out.println("Equals: " + m1.equals(m2));
        System.out.println("hashCode m1: " + m1.hashCode());
        System.out.println("hashCode m2: " + m2.hashCode());
        System.out.println();

        // 19
        System.out.println("Remove score < 60");
        HashMap<String, Integer> students = new HashMap<>();
        students.put("Aida", 85);
        students.put("Azat", 55);
        students.put("Dana", 40);
        students.put("Mira", 90);

        Iterator<Map.Entry<String, Integer>> it = students.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue() < 60) {
                it.remove();
            }
        }
        System.out.println(students);
        System.out.println();

        // 20
        System.out.println("Merge scores");
        HashMap<String, Integer> scores1 = new HashMap<>();
        scores1.put("Aida", 40);
        scores1.put("Azat", 35);
        scores1.put("Dana", 50);

        HashMap<String, Integer> scores2 = new HashMap<>();
        scores2.put("Azat", 10);
        scores2.put("Dana", 5);
        scores2.put("Mira", 45);

        for (Map.Entry<String, Integer> e : scores2.entrySet()) {
            scores1.merge(e.getKey(), e.getValue(), Integer::sum);
        }
        System.out.println(scores1);
        System.out.println();

        // 21
        System.out.println(" Invert Map");
        HashMap<String, Integer> scoreMap = new HashMap<>();
        scoreMap.put("Aida", 90);
        scoreMap.put("Azat", 85);
        scoreMap.put("Dana", 90);

        HashMap<Integer, List<String>> inverted = new HashMap<>();
        for (Map.Entry<String, Integer> e : scoreMap.entrySet()) {
            inverted
                    .computeIfAbsent(e.getValue(), k -> new ArrayList<>())
                    .add(e.getKey());
        }
        System.out.println(inverted);
        System.out.println();

        // 22
        System.out.println("Top-2 Frequent Words");
        List<Map.Entry<String, Integer>> list =
                new ArrayList<>(wordFreq.entrySet());

        list.sort((a, b) -> b.getValue() - a.getValue());

        for (int i = 0; i < Math.min(2, list.size()); i++) {
            System.out.println(list.get(i).getKey() + " = " + list.get(i).getValue());
        }
    }
}