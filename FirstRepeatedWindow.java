
import java.util.*;

public class FirstRepeatedWindow {
    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 3, 2, 4};
        int k = 3;

        for (int i = 0; i <= arr.length - k; i++) {
            Map<Integer, Integer> map = new LinkedHashMap<>();

            for (int j = i; j < i + k; j++) {
                map.put(arr[j], map.getOrDefault(arr[j], 0) + 1);
            }

            int result = -1;

            for (int j = i; j < i + k; j++) {
                if (map.get(arr[j]) > 1) {
                    result = arr[j];
                    break;
                }
            }

            System.out.print(result + " ");
        }
    }
}
