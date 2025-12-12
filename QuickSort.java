package finalSrc;
public class QuickSort {
    private static Measurement measurement = new Measurement();
    private static long comparisons;

    public static <T extends Comparable<T>> void sort(T[] data) {
        sort(data, 0, data.length - 1);
	}

    private static <T extends Comparable<T>> void sort(T[] data, int min, int max) {
        if (min < max) {
            int indexofpartition = partition(data, min, max);
            sort(data, min, indexofpartition - 1);
            sort(data, indexofpartition + 1, max);
        }
	}

    private static <T extends Comparable<T>> int partition(T[] data, int min, int max) {
        int middle = (min + max) / 2;

        T partitionelement = data[middle];
        swap(data, middle, min);

        int left = min;
        int right = max;
        while (left < right) {
            while (left < right && data[left].compareTo(partitionelement) <= 0)
                left++;

            while (data[right].compareTo(partitionelement) > 0)
                right--;

            if (left < right)
                swap(data, left, right);
        }

        swap(data, min, right);

        return right;
	}

    private static <T extends Comparable<T>> void swap(T[] data, int index1, int index2) {
        T temp = data[index1];
        data[index1] = data[index2];
        data[index2] = temp;
	}

    public static void sort(int[] data) {
        long startTime = System.nanoTime();
        comparisons = 0;

        sortInt(data, 0, data.length - 1);

        long endTime = System.nanoTime();
        measurement.setTimeTaken((endTime - startTime) / 1000000);
        measurement.setNumComparisons(comparisons);
    }

    private static void sortInt(int[] data, int min, int max) {
        if (min < max) {
            int indexofpartition = partitionInt(data, min, max);
            sortInt(data, min, indexofpartition - 1);
            sortInt(data, indexofpartition + 1, max);
        }
	}

    private static int partitionInt(int[] data, int min, int max) {
        int middle = (min + max) / 2;

        int partitionelement = data[middle];
        swapInt(data, middle, min);

        int left = min;
        int right = max;
        while (left < right) {
            while (left < right && data[left] <= partitionelement) {
                comparisons++;
                left++;
            }
            if (left < right) comparisons++;

            while (data[right] > partitionelement) {
                comparisons++;
                right--;
            }
            comparisons++;

            if (left < right)
                swapInt(data, left, right);
        }

        swapInt(data, min, right);

        return right;
	}

    private static void swapInt(int[] data, int index1, int index2) {
        int temp = data[index1];
        data[index1] = data[index2];
        data[index2] = temp;
	}

    public static Measurement getMeasurement() {
        return measurement;
    }
}
