import java.util.ArrayList;
import java.util.Random;

public class ArrayListVsArrayDemo {

    public static void main(String[] args) {
        System.out.println("=== Task 3.2: ArrayList vs Array Demo ===\n");

        demoBasicOperations();
        demoPerformance();
        printSummary();
    }

    private static void demoBasicOperations() {
        System.out.println("---- Basic operations ----");

        Student[] arr = new Student[3];
        arr[0] = makeStudent("S001");
        arr[1] = makeStudent("S002");
        arr[2] = makeStudent("S003");

        System.out.println("Array length = " + arr.length);
        System.out.println("To add/remove you must create a new array and copy.");

        arr = addToArray(arr, makeStudent("S004"));
        System.out.println("After addToArray, new length = " + arr.length);

        arr = removeFromArrayByIndex(arr, 1);
        System.out.println("After remove index 1, new length = " + arr.length);

        ArrayList<Student> list = new ArrayList<>();
        list.add(makeStudent("L001"));
        list.add(makeStudent("L002"));
        list.add(makeStudent("L003"));

        System.out.println("\nArrayList size = " + list.size());
        list.add(makeStudent("L004"));
        System.out.println("After add, size = " + list.size());

        list.remove(1);
        System.out.println("After remove, size = " + list.size());

        System.out.println();
    }

    private static void demoPerformance() {
        System.out.println("---- Performance ----");

        int N_ADD = 10_000;
        int N_ACCESS = 1_000;

        long start, end;

        Student[] arr = new Student[0];
        start = System.nanoTime();
        for (int i = 0; i < N_ADD; i++) {
            arr = addToArray(arr, makeStudent("A" + i));
        }

        end = System.nanoTime();
        double arrayAddMs = (end - start) / 1_000_000.0;

        ArrayList<Student> list = new ArrayList<>();
        start = System.nanoTime();
        for (int i = 0; i < N_ADD; i++) {
            list.add(makeStudent("L" + i));
        }

        end = System.nanoTime();
        double listAddMs = (end - start) / 1_000_000.0;

        Random rnd = new Random(42);

        start = System.nanoTime();
        for (int i = 0; i < N_ACCESS; i++) {
            int idx = rnd.nextInt(arr.length);
            Student s = arr[idx];
            if (s == null) {
                System.out.print("");
            }
        }
        end = System.nanoTime();
        double arrayAccessMs = (end - start) / 1_000_000.0;

        rnd = new Random(42);
        start = System.nanoTime();
        for (int i = 0; i < N_ACCESS; i++) {
            int idx = rnd.nextInt(list.size());
            Student s = list.get(idx);
            if (s == null) System.out.print("");
        }
        
        end = System.nanoTime();
        double listAccessMs = (end - start) / 1_000_000.0;

        System.out.println("Results (ms):");
        System.out.printf("Add %,d students:%n", N_ADD);
        System.out.printf("  Array (resize each add): %.3f ms%n", arrayAddMs);
        System.out.printf("  ArrayList.add():         %.3f ms%n", listAddMs);

        System.out.printf("%nAccess %,d random students:%n", N_ACCESS);
        System.out.printf("  Array access:    %.3f ms%n", arrayAccessMs);
        System.out.printf("  ArrayList.get(): %.3f ms%n", listAccessMs);

        System.out.println();
    }

    private static void printSummary() {
        System.out.println("---- Summary ----");
        System.out.println("Use Array when size is fixed and known.");
        System.out.println("Use ArrayList when you need easy add/remove/resize and built-in methods.");
        System.out.println();
    }

    private static Student makeStudent(String id) {
        return new Student(id, "First" + id, "Last" + id, id.toLowerCase() + "@demo.com", 3.0, "CS", 2);
    }

    private static Student[] addToArray(Student[] arr, Student newStudent) {
        Student[] bigger = new Student[arr.length + 1];
        for (int i = 0; i < arr.length; i++) bigger[i] = arr[i];
        bigger[arr.length] = newStudent;
        return bigger;
    }

    private static Student[] removeFromArrayByIndex(Student[] arr, int removeIndex) {
        if (removeIndex < 0 || removeIndex >= arr.length) return arr;

        Student[] smaller = new Student[arr.length - 1];
        int j = 0;
        for (int i = 0; i < arr.length; i++) {
            if (i == removeIndex) continue;
            smaller[j] = arr[i];
            j++;
        }
        return smaller;
    }
}