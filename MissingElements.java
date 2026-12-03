
public class MissingElements {

    public static int missingNumber(int[] nums) {

        int n = nums.length;

        // Calculate expected sum
        int expectedSum = n * (n + 1) / 2;

        // Calculate actual sum
        int actualSum = 0;

        for (int num : nums) {
            actualSum += num;
        }

        // Find missing number
        return expectedSum - actualSum;
    }

    public static void main(String[] args) {

        int[] nums = {3, 0, 1};

        System.out.println(missingNumber(nums));
    }
}
