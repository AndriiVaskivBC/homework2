import java.util.ArrayList;

public class GenericArrayListUtils {

    // reverse in-place
    public static <T> void reverse(ArrayList<T> list) {
        if (list == null) {
            return;
        }
        int i = 0, j = list.size() - 1;
        while (i < j) {
            T tmp = list.get(i);
            list.set(i, list.get(j));
            list.set(j, tmp);
            i++; 
            j--;
        }
    }

    // merge into new list
    public static <T> ArrayList<T> merge(ArrayList<T> list1, ArrayList<T> list2) {
        ArrayList<T> result = new ArrayList<>();
        if (list1 != null) {
            result.addAll(list1);
        }
        if (list2 != null) {
            result.addAll(list2);
        }
        return result;
    }

    // ===== Task 4.3 bounded generics =====
    public static <T extends Number> double sum(ArrayList<T> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (T n : numbers) {
            if (n != null) {
                total += n.doubleValue();
            }
        }
        return total;
    }

    public static <T extends Number> double average(ArrayList<T> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        int count = 0;
        for (T n : numbers) {
            if (n != null) {
                total += n.doubleValue();
                count++;
            }
        }
        return count == 0 ? 0.0 : total / count;
    }

    public static <T extends Number & Comparable<T>> ArrayList<T> filterAbove(ArrayList<T> numbers, T threshold) {
        ArrayList<T> result = new ArrayList<>();
        if (numbers == null || threshold == null) {
            return result;
        }

        for (T n : numbers) {
            if (n == null) {
                continue;
            }
            if (n.compareTo(threshold) > 0) {
                result.add(n);
            }
        }
        return result;
    }

    // ===== Task 4.4 wildcards =====

    // Upper bounded: read only
    public static double sumNumbers(ArrayList<? extends Number> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Number n : numbers) {
            if (n != null) {
                total += n.doubleValue();
            }
        }
        return total;
    }

    // Lower bounded: can add Integer
    public static void addNumbers(ArrayList<? super Integer> list) {
        if (list == null) {
            return;
        }
        list.add(1);
        list.add(2);
        list.add(3);
    }

    // Unbounded: print any list
    public static void printList(ArrayList<?> list) {
        if (list == null) {
            System.out.println("(null list)");
            return;
        }
        for (Object obj : list) {
            System.out.println(obj);
        }
    }
}