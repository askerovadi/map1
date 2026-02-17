import java.util.HashMap;
import java.util.Map;

public class mappractice {
    public static void main(String[] args) {

        //1
        System.out.println("CreatePut");
        HashMap<String, Integer> students = new HashMap<>();

        students.put("Aida", 85);
        students.put("Azat", 92);
        students.put("Dana", 77);

        System.out.println("Initial map: " + students);
        System.out.println("Map size: " + students.size());
        System.out.println();

        //2
         System.out.println("GetContainsKey");
        System.out.println("Checking Aida:");
        if (students.containsKey("Aida")) {
            System.out.println("Aida found, score = " + students.get("Aida"));
        } else {
            System.out.println("Sorry, Aida not found");
        }

        System.out.println("Checking Mira:");
        if (students.containsKey("Mira")) {
            System.out.println("Mira found, score = " + students.get("Mira"));
        } else {
            System.out.println("Sorry, Mira not found");
        }
        System.out.println();

        //3
        System.out.println("Update Existing Value");

        Integer oldValue = students.put("Dana", 80);
        System.out.println("Old score for Dana: " + oldValue);
        System.out.println("Updated map: " + students);
        System.out.println();

        //4.Remove by Key
        Integer removedAzat = students.remove("Azat");
        System.out.println("Removing Azat: " +
                (removedAzat != null ? "Success" : "Failed"));

        Integer removedNonExisting = students.remove("NonExisting");
        System.out.println("Removing NonExisting: " +
                (removedNonExisting != null ? "Success" : "Failed"));
        System.out.println("Map after removals: " + students);
        System.out.println();

        //5
        System.out.println("isEmpty clear");
        System.out.println("Is map empty? " + students.isEmpty());
        students.clear();
        System.out.println("Map cleared.");
        System.out.println("Is map empty now? " + students.isEmpty());
        System.out.println();

        students.put("Aida", 85);
        students.put("Dana", 80);
        students.put("Mira", 90);

        //6
        System.out.println("getOrDefault");
        checkStudent(students, "Mira");
        checkStudent(students, "Azat");
        checkStudent(students, "Aida");
        System.out.println();

        //7
        System.out.println("putIfAbsent");
        students.putIfAbsent("Aida", 90); // не заменит
        students.putIfAbsent("Mira", 88); // не заменит
        students.putIfAbsent("Azat", 88); // добавит

        System.out.println("After putIfAbsent:");
        System.out.println(students);
        System.out.println();

        //8
        System.out.println("replace (conditional)");
        boolean replaced = students.replace("Aida", 85, 86);
        System.out.println("Replace Aida 85 -> 86: " + replaced);
        System.out.println("Map now: " + students);

        boolean failedReplace = students.replace("Aida", 85, 90);
        System.out.println("Replace with wrong old value: " + failedReplace);
        System.out.println("Map after failed replace: " + students);
        System.out.println();

        //9
        System.out.println("Iterate over keys, values, entries");
        System.out.println("Keys:");
        for (String key : students.keySet()) {
            System.out.println(key);
        }

        System.out.println("Values:");
        for (int value : students.values()) {
            System.out.println(value);
        }

        System.out.println("Entries (key = value):");
        for (Map.Entry<String, Integer> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
        System.out.println();

        //10
        System.out.println("Count score  80");
        int count = 0;
        for (int score : students.values()) {
            if (score >= 80) {
                count++;
            }
        }
        System.out.println("Students with score >= 80: " + count);
        System.out.println();

        // 11
        // System.out.println("Find max score and who has it");
        int maxScore = Integer.MIN_VALUE;
        String topStudent = "";

        for (Map.Entry<String, Integer> entry : students.entrySet()) {
            if (entry.getValue() > maxScore) {
                maxScore = entry.getValue();
                topStudent = entry.getKey();
            }
        }

        System.out.println("Max score: " + maxScore);
        System.out.println("Top student: " + topStudent);
    }

    private static void checkStudent(HashMap<String, Integer> map, String name) {
        int score = map.getOrDefault(name, -1);
        if (score == -1) {
            System.out.println(name + " not found");
        } else {
            System.out.println(name + " score = " + score);
        }
    }
}