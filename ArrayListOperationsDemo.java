import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class ArrayListOperationsDemo {

    public static void main(String[] args) {
        System.out.println("=== Task 3.1: ArrayList Operations Demo ===\n");

        demoArrayToArrayList();
        demoArrayListToArray();
        demoSubListOperations();
        demoSorting();
        demoSearching();
    }

    // Demonstrates how an array of objects can be converted to ArrayList.
    // Arrays.asList() creates a fixed-size list, so I create a new ArrayList
    // from it to allow modifications like add/remove.

    private static void demoArrayToArrayList() {
        System.out.println("---- Array -> ArrayList ----");

        Student[] studentArray = new Student[] {
                new Student("S001", "John", "Smith", "john@school.edu", 3.2, "Computer Science", 2),
                new Student("S002", "Alice", "Brown", "alice@school.edu", 3.9, "Mathematics", 3),
                new Student("S003", "Bob", "Davis", "bob@school.edu", 2.7, "Computer Science", 1)
        };

        System.out.println("Using Arrays.asList(): (fixed size)");
        var fixedSizeList = Arrays.asList(studentArray);
        System.out.println("List: " + fixedSizeList);

        ArrayList<Student> editableList = new ArrayList<>(fixedSizeList);
        editableList.add(new Student("S004", "Kate", "Wilson", "kate@school.edu", 3.5, "Physics", 4));
        editableList.remove(0);

        System.out.println("\nEditable ArrayList after add/remove:");
        for (Student s : editableList){
            System.out.println("  " + s);
        }

        System.out.println();
    }

    private static void demoArrayListToArray() {
        System.out.println("---- ArrayList -> Array ----");

        ArrayList<Student> list = new ArrayList<>();
        list.add(new Student("S010", "Mike", "Adams", "mike@school.edu", 2.9, "Math", 2));
        list.add(new Student("S011", "Nina", "Clark", "nina@school.edu", 3.7, "CS", 3));
        list.add(new Student("S012", "Oleg", "Ivanov", "oleg@school.edu", 3.1, "CS", 1));

        Student[] arr = list.toArray(new Student[0]);

        System.out.println("ArrayList:");
        for (Student s : list) {
            System.out.println("  " + s);
        }

        System.out.println("\nArray:");
        for (Student s : arr) {
            System.out.println("  " + s);
        }

        System.out.println();
    }

    private static void demoSubListOperations() {
        System.out.println("---- subList() (view) ----");

        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student("S100", "A", "Alpha", "a@x.com", 3.0, "CS", 1));
        students.add(new Student("S101", "B", "Beta", "b@x.com", 3.1, "CS", 1));
        students.add(new Student("S102", "C", "Gamma", "c@x.com", 3.2, "CS", 1));
        students.add(new Student("S103", "D", "Delta", "d@x.com", 3.3, "CS", 1));
        students.add(new Student("S104", "E", "Epsilon", "e@x.com", 3.4, "CS", 1));

        System.out.println("Original IDs:");
        printIds(students);

        var sub = students.subList(1, 4);
        System.out.println("Sublist IDs (1..4):");
        printIds(sub);

        sub.set(0, new Student("S999", "X", "Changed", "x@x.com", 4.0, "CS", 4));
        sub.remove(1);

        System.out.println("After modifying sublist:");
        System.out.println("Sublist IDs:");
        printIds(sub);
        System.out.println("Original IDs (changed too):");
        printIds(students);

        System.out.println();
    }

    private static void demoSorting() {
        System.out.println("---- Sorting ----");

        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student("S201", "John", "Smith", "john@x.com", 3.2, "CS", 2));
        students.add(new Student("S202", "Alice", "Brown", "alice@x.com", 3.9, "Math", 3));
        students.add(new Student("S203", "Bob", "Davis", "bob@x.com", 2.7, "CS", 1));
        students.add(new Student("S204", "Kate", "Anderson", "kate@x.com", 3.9, "CS", 4));

        System.out.println("Original:");
        printNamesAndGpa(students);

        Collections.sort(students, Comparator.comparingDouble(Student::getGpa).reversed()
                .thenComparing(Student::getLastName));

        System.out.println("\nSorted by GPA desc:");
        printNamesAndGpa(students);

        Collections.sort(students, Comparator.comparing(Student::getLastName).thenComparing(Student::getFirstName));
        System.out.println("\nSorted by last name:");
        printNamesAndGpa(students);

        System.out.println();
    }

    private static void demoSearching() {
        System.out.println("---- Searching ----");

        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student("S301", "A", "One", "a@x.com", 3.0, "CS", 1));
        students.add(new Student("S302", "B", "Two", "b@x.com", 3.1, "CS", 1));
        students.add(new Student("S303", "C", "Three", "c@x.com", 3.2, "CS", 1));

        Student key = new Student("S302", "X", "Y", "z@x.com", 0.0, "X", 1);

        System.out.println("indexOf(S302) = " + students.indexOf(key));
        System.out.println("contains(S302) = " + students.contains(key));

        Comparator<Student> byId = Comparator.comparing(Student::getStudentId);
        Collections.sort(students, byId);
        int idx = Collections.binarySearch(students, key, byId);
        System.out.println("binarySearch(S302) = " + idx);
        if (idx >= 0) {
            System.out.println("Found: " + students.get(idx));
        }

        System.out.println();
    }

    private static void printIds(java.util.List<Student> list) {
        for (Student s : list) {
            System.out.print(s.getStudentId() + " ");
        }
        System.out.println();
    }

    private static void printNamesAndGpa(java.util.List<Student> list) {
        for (Student s : list) {
            System.out.println("  " + s.getStudentId() + " | " + s.getFullName() + " | GPA=" + s.getGpa());
        }
    }
}