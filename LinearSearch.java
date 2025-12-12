package finalSrc;
public class LinearSearch {

    public static boolean search(int[] data, int target) {
        for(int i = 0; i < data.length; i++) {
            if(data[i] == target) {
                return true;
            }
        }
        return false;
    }
}
