
public class MinimumWindowSubstring {
    public static void main(String[] args) {
        String s = "ADOBECODEBANC";
        String t = "ABC";

        int[] count = new int[128];

        for (char ch : t.toCharArray()) {
            count[ch]++;
        }

        int left = 0;
        int required = t.length();

        int min = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {
            if (count[s.charAt(right)] > 0) {
                required--;
            }

            count[s.charAt(right)]--;

            while (required == 0) {
                if (right - left + 1 < min) {
                    min = right - left + 1;
                    start = left;
                }

                count[s.charAt(left)]++;

                if (count[s.charAt(left)] > 0) {
                    required++;
                }

                left++;
            }
        }

        if (min == Integer.MAX_VALUE) {
            System.out.println("");
        } else {
            System.out.println(s.substring(start, start + min));
        }
    }
}
