
public class LongestSubarraySum {
    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 1, 1};
        int k = 3;

        int left = 0;
        int sum = 0;
        int max = 0;

        for (int right = 0; right < arr.length; right++) {
            sum += arr[right];

            while (sum > k) {
                sum -= arr[left];
                left++;
            }

            max = Math.max(max, right - left + 1);
        }

        System.out.println(max);
    }
}
