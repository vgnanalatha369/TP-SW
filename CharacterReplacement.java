
public class CharacterReplacement {
    public static void main(String[] args) {
        String s = "AABABBA";
        int k = 1;

        int[] count = new int[26];

        int left = 0;
        int maxFreq = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            count[ch - 'A']++;

            maxFreq = Math.max(maxFreq, count[ch - 'A']);

            while ((right - left + 1) - maxFreq > k) {
                count[s.charAt(left) - 'A']--;
                left++;
            }

            maxLength = Math.max(maxLength, right - left + 1);
        }

        System.out.println(maxLength);
    }
}
