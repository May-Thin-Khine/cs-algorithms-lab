package finalSrc;
public class InsertionSort {
    private static Measurement measurement = new Measurement();

    public static <T extends Comparable<T>> void insertAndShift(T[] data) {
        for (int index = 1; index < data.length; index++) {
            T key = data[index];
            int position = index;

            while (position > 0 && data[position-1].compareTo(key) > 0) {
                data[position] = data[position-1];
                position--;
            }

            data[position] = key;
        }
    }

    public static void sort(int[] data) {
        long startTime = System.nanoTime();
        long comparisons = 0;

        for (int index = 1; index < data.length; index++) {
            int key = data[index];
            int position = index;

            while (position > 0 && data[position-1] > key) {
                comparisons++;
                data[position] = data[position-1];
                position--;
            }
            if (position > 0) comparisons++;

            data[position] = key;
        }

        long endTime = System.nanoTime();
        measurement.setTimeTaken((endTime - startTime) / 1000000);
        measurement.setNumComparisons(comparisons);
    }

    public static void sort(Integer[] data) {
        long startTime = System.nanoTime();
        long comparisons = 0;

        for (int index = 1; index < data.length; index++) {
            int key = data[index];
            int position = index;

            while (position > 0 && data[position-1] > key) {
                comparisons++;
                data[position] = data[position-1];
                position--;
            }
            if (position > 0) comparisons++;

            data[position] = key;
        }

        long endTime = System.nanoTime();
        measurement.setTimeTaken((endTime - startTime) / 1000000);
        measurement.setNumComparisons(comparisons);
    }

    public static Measurement getMeasurement() {
        return measurement;
    }
}
