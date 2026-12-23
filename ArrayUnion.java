
import java.util.*;

public class ArrayUnion {
    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        int[] b = {2, 3, 4};

        int i = 0, j = 0;

        while (i < a.length || j < b.length) {
            int value;

            if (j == b.length || (i < a.length && a[i] < b[j])) {
                value = a[i++];
            } else if (i == a.length || b[j] < a[i]) {
                value = b[j++];
            } else {
                value = a[i];
                i++;
                j++;
            }

            System.out.print(value + " ");
        }
    }
}
