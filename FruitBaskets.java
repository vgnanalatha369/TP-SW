
import java.util.*;

public class FruitBaskets {
    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 2, 3};

        Map<Integer, Integer> map = new HashMap<>();

        int left = 0;
        int max = 0;

        for (int right = 0; right < arr.length; right++) {
            map.put(arr[right],
                    map.getOrDefault(arr[right], 0) + 1);

            while (map.size() > 2) {
                int old = arr[left];

                map.put(old, map.get(old) - 1);

                if (map.get(old) == 0) {
                    map.remove(old);
                }

                left++;
            }

            max = Math.max(max, right - left + 1);
        }

        System.out.println(max);
    }
}
