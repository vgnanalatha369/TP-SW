
public class PermutationString {
    public static void main(String[] args) {
        String s1 = "ab";
        String s2 = "eidbaooo";

        int[] count = new int[26];

        for (char ch : s1.toCharArray()) {
            count[ch - 'a']++;
        }

        int left = 0;
        int k = s1.length();

        boolean found = false;

        for (int right = 0; right < s2.length(); right++) {
            count[s2.charAt(right) - 'a']--;

            if (right - left + 1 > k) {
                count[s2.charAt(left) - 'a']++;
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
                    found = true;
                    break;
                }
            }
        }

        System.out.println(found);
    }
}
