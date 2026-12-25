
import java.util.*;

public class CollectionsDemo {

    // Custom Exception
    static class StudentNotFoundException extends Exception {
        public StudentNotFoundException(String message) {
            super(message);
        }
    }

    public static void main(String[] args) {

        // ArrayList
        ArrayList<String> students = new ArrayList<>();
        students.add("Rahul");
        students.add("Priya");
        students.add("Ayesha");

        System.out.println("1. ArrayList:");
        System.out.println(students);

        // HashMap
        HashMap<Integer, String> studentMap = new HashMap<>();
        studentMap.put(101, "Rahul");
        studentMap.put(102, "Priya");
        studentMap.put(103, "Ayesha");

        System.out.println("\n2. HashMap:");
        System.out.println(studentMap);

        // HashSet
        HashSet<String> subjects = new HashSet<>();
        subjects.add("Java");
        subjects.add("Python");
        subjects.add("Java");

        System.out.println("\n3. HashSet:");
        System.out.println(subjects);

        // Try-Catch
        System.out.println("\n4. Exception Handling:");

        try {
            int number = 10 / 0;
            System.out.println(number);
        } catch (ArithmeticException e) {
            System.out.println("Error handled: Cannot divide by zero");
        }

        // Custom Exception
        System.out.println("\n5. Custom Exception:");

        try {
            int rollNumber = 105;

            if (!studentMap.containsKey(rollNumber)) {
                throw new StudentNotFoundException("Student not found!");
            }

            System.out.println(studentMap.get(rollNumber));

        } catch (StudentNotFoundException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nProgram completed successfully!");
    }
}
