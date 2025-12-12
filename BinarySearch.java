package finalSrc;
public class BinarySearch {

    public static <T extends Comparable<T>> boolean search(T[] data, int min, int max, T target) {
        int midpoint = (min + max) / 2;

        if (data[midpoint].compareTo(target) == 0)
            return true;

        else if (data[midpoint].compareTo(target) > 0) {
            if (min <= midpoint - 1)
                return search(data, min, midpoint - 1, target);
        }

        else if (midpoint + 1 <= max)
            return search(data, midpoint + 1, max, target);

        return false;
    }
}
