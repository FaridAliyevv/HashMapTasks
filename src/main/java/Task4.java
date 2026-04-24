import java.util.Arrays;
import java.util.HashMap;

public class Task4 {

    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15, 3};
        int target = 9;

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            int diff = target - arr[i];

            if (map.containsKey(diff)) {
                int[] result = {map.get(diff), i};
                System.out.println(Arrays.toString(result));
                return;
            }

            map.put(arr[i], i);
        }
    }
}
