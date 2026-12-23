
public class PairWithDifference {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7};
        int target = 2;

        int left = 0, right = 1;

        while (right < arr.length) {
            int diff = arr[right] - arr[left];

            if (left != right && diff == target) {
                System.out.println(arr[left] + " " + arr[right]);
                return;
            } else if (diff < target) {
                right++;
            } else {
                left++;
            }

            if (left == right) {
                right++;
            }
        }

        System.out.println("Pair not found");
    }
}
