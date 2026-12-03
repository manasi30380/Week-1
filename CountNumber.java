
import java.util.*;

public class CountNumber {

    public static long countBadPairs(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();

        long goodPairs = 0;
        long n = nums.length;

        for (int i = 0; i < nums.length; i++) {
            int key = nums[i] - i;

            // Count previous indices with the same key
            goodPairs += map.getOrDefault(key, 0);

            // Update frequency
            map.put(key, map.getOrDefault(key, 0) + 1);
        }

        long totalPairs = n * (n - 1) / 2;

        return totalPairs - goodPairs;
    }

    public static void main(String[] args) {
        int[] nums = {4, 1, 3, 3};

        System.out.println(countBadPairs(nums));
    }
}
