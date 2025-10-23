import java.util.Iterator;
import java.util.NoSuchElementException;

public class GenericSortedList<E extends Comparable<E>> implements Iterable<E>, Cloneable {
    private E[] list;
    private int size;

    // Invariant: list[0..size-1] is sorted ascending, contains no nulls.
    @SuppressWarnings("unchecked")
    public GenericSortedList() {
        list = (E[]) new Comparable[10];
        size = 0;
    }

    // Returns true if list is empty
    public boolean empty() {
        return size == 0;
    }

    // Returns number of elements
    public int length() {
        return size;
    }

    // Inserts an element keeping list sorted
    @SuppressWarnings("unchecked")
    public void insert(E x) {
        if (size == list.length) {
            E[] bigger = (E[]) new Comparable[list.length * 2];
            System.arraycopy(list, 0, bigger, 0, size);
            list = bigger;
        }
        int i = size - 1;
        while (i >= 0 && list[i].compareTo(x) > 0) {
            list[i + 1] = list[i];
            i--;
        }
        list[i + 1] = x;
        size++;
    }

    // Deletes one occurrence of x, returns true if found
    public boolean delete(E x) {
        int pos = -1;
        for (int i = 0; i < size; i++) {
            if (list[i].equals(x)) {
                pos = i;
                break;
            }
        }
        if (pos == -1) return false;
        for (int i = pos; i < size - 1; i++)
            list[i] = list[i + 1];
        list[size - 1] = null;
        size--;
        return true;
    }

    // Returns a clone with the same data
    @SuppressWarnings("unchecked")
    public GenericSortedList<E> clone() {
        try {
            GenericSortedList<E> copy = (GenericSortedList<E>) super.clone();
            copy.list = (E[]) new Comparable[list.length];
            System.arraycopy(list, 0, copy.list, 0, size);
            return copy;
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }

    // Iterator to go through list
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            private int index = 0;
            public boolean hasNext() { return index < size; }
            public E next() {
                if (!hasNext()) throw new NoSuchElementException();
                return list[index++];
            }
        };
    }

    // Prints all elements
    public void show() {
        for (int i = 0; i < size; i++)
            System.out.print(list[i] + " ");
        System.out.println();
    }

    // Test program
    public static void main(String[] args) {
        GenericSortedList<Integer> nums = new GenericSortedList<>();
        nums.insert(10);
        nums.insert(3);
        nums.insert(7);
        nums.insert(1);
        nums.insert(3);

        System.out.println("After inserts:");
        nums.show();

        System.out.println("Empty? " + nums.empty());
        System.out.println("Length: " + nums.length());

        System.out.println("Delete 3: " + nums.delete(3));
        System.out.println("After delete:");
        nums.show();

        GenericSortedList<Integer> copy = nums.clone();
        System.out.println("Cloned list:");
        copy.show();

        System.out.println("Using iterator:");
        for (int n : nums)
            System.out.print(n + " ");
        System.out.println();

        GenericSortedList<String> words = new GenericSortedList<>();
        words.insert("pear");
        words.insert("apple");
        words.insert("grape");
        System.out.println("String list:");
        words.show();
    }
}
