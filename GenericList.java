import java.util.ArrayList;
import java.util.Collections;

public class GenericList<T> {
    private ArrayList<T> items;

    public GenericList() {
        this.items = new ArrayList<>();
    }

    public GenericList(ArrayList<T> initial) {
        this.items = (initial == null) ? new ArrayList<>() : new ArrayList<>(initial);
    }

    public void add(T item) { 
        items.add(item); 
    }
    public T get(int index) { 
        return items.get(index); 
    }
    public boolean remove(T item) { 
        return items.remove(item); 
    }
    public int size() { 
        return items.size(); 
    }
    public boolean isEmpty() { 
        return items.isEmpty(); 
    }
    public void clear() { 
        items.clear(); 
    }
    public boolean contains(T item) { 
        return items.contains(item); 
    }

    public ArrayList<T> getAll() { 
        return new ArrayList<>(items); 
    }

    public void addAll(ArrayList<T> other) {
        if (other == null) {
            return;
        }
        items.addAll(other);
    }

    public <U extends T> void addAllFrom(GenericList<U> other) {
        if (other == null) {
            return;
        }
        items.addAll(other.getAll());
    }

    // Bonus: sort if T is Comparable
    @SuppressWarnings({"unchecked", "rawtypes"})
    public void sort() {
        if (items.size() < 2) return;

        for (T item : items) {
            if (item != null && !(item instanceof Comparable)) {
                throw new IllegalStateException("Cannot sort: T does not implement Comparable.");
            }
        }

        Collections.sort((ArrayList) items, (a, b) -> {
            if (a == b) return 0;
            if (a == null) return 1;
            if (b == null) return -1;
            return ((Comparable) a).compareTo(b);
        });
    }

    // Bonus: findMax if T is Comparable
    @SuppressWarnings({"unchecked", "rawtypes"})
    public T findMax() {
        if (items.isEmpty()) return null;

        T max = null;
        for (T item : items) {
            if (item == null) continue;
            if (!(item instanceof Comparable)) {
                throw new IllegalStateException("Cannot findMax: T does not implement Comparable.");
            }
            if (max == null) {
                max = item;
            } else {
                if (((Comparable) item).compareTo(max) > 0) {
                    max = item;
                }
            }
        }
        return max;
    }

    @Override
    public String toString() { return items.toString(); }
}