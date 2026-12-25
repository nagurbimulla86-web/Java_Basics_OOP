
import java.util.*;

// Custom Exception
class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String message) {
        super(message);
    }
}

public class CollectionsDemo {

    public static void main(String[] args) {

        // 1. ArrayList
        ArrayList<String> students = new ArrayList<>();

        students.add("Rahul");
        students.add("Priya");
        students.add("Ayesha");

        System.out.println("----- ArrayList -----");
        for (String name : students) {
            System.out.println(name);
        }

        // 2. HashMap
        HashMap<Integer, String> studentMap = new HashMap<>();

        studentMap.put(101, "Rahul");
        studentMap.put(102, "Priya");
        studentMap.put(103, "Ayesha");

        System.out.println("\n----- HashMap -----");
        System.out.println(studentMap);

        // 3. HashSet
        HashSet<String> subjects = new HashSet<>();

        subjects.add("Java");
        subjects.add("Python");
        subjects.add("Java");

        System.out.println("\n----- HashSet -----");
        System.out.println(subjects);

        // 4. Try-Catch Exception Handling
        System.out.println("\n----- Try-Catch -----");

        try {
            System.out.println(students.get(10));
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: Invalid student index!");
        }

        // 5. Custom Exception Handling
        System.out.println("\n----- Custom Exception -----");

        try {
            int rollNumber = 105;

            if (!studentMap.containsKey(rollNumber)) {
                throw new StudentNotFoundException(
                    "Student not found!"
                );
            }

            System.out.println(studentMap.get(rollNumber));

        } catch (StudentNotFoundException e) {
            System.out.println("Custom Error: " + e.getMessage());
        }

        System.out.println("\nProgram completed successfully!");
    }
}
