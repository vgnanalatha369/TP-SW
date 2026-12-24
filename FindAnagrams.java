
import java.util.*;

public class FindAnagrams {
    public static void main(String[] args) {
        String s = "cbaebabacd";
        String p = "abc";

        int[] count = new int[26];

        for (char ch : p.toCharArray()) {
            count[ch - 'a']++;
        }

        int left = 0;
        int k = p.length();

        for (int right = 0; right < s.length(); right++) {
            count[s.charAt(right) - 'a']--;

            if (right - left + 1 > k) {
                count[s.charAt(left) - 'a']++;
                left++;
            }

            if (right - left + 1 == k) {
                boolean valid = true;

                for (int x : count) {
                    if (x != 0) {
                        valid = false;
                        break;
                    }
                }

                if (valid) {
                    System.out.print(left + " ");
                }
            }
        }
    }
}
