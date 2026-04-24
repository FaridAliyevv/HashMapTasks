import java.util.HashMap;

public class Task3 {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 2, 1};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {
            if (map.containsKey(num)) {
                map.put(num, map.get(num) + 1);
            } else {
                map.put(num, 1);
            }
        }

        int maxCount = 0;
        int result = 0;

        for (int key : map.keySet()) {
            if (map.get(key) > maxCount) {
                maxCount = map.get(key);
                result = key;
            }
        }

        System.out.println(result);
    }
}
