
public class NumberPair {

    public static int numIdenticalPairs(int[] nums) {
        int[] frequency = new int[101];
        int count = 0;

        for (int num : nums) {
            // Every previous occurrence forms a good pair
            count += frequency[num];

            // Increase the frequency
            frequency[num]++;
        }

        return count;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 1, 1, 3};

        System.out.println(numIdenticalPairs(nums));
    }
}
