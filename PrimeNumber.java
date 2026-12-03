
import java.util.*;

public class PrimeNumber {

    public static int[] closestPrimes(int left, int right) {

        boolean[] isPrime = new boolean[right + 1];
        Arrays.fill(isPrime, true);

        isPrime[0] = false;
        isPrime[1] = false;

        // Find all prime numbers
        for (int i = 2; i * i <= right; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= right; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        int first = -1;
        int second = -1;
        int previous = -1;
        int minDifference = Integer.MAX_VALUE;

        // Find the closest prime pair
        for (int i = left; i <= right; i++) {

            if (isPrime[i]) {

                if (previous != -1) {
                    int difference = i - previous;

                    if (difference < minDifference) {
                        minDifference = difference;
                        first = previous;
                        second = i;
                    }

                    if (minDifference == 2) {
                        break;
                    }
                }

                previous = i;
            }
        }

        return new int[]{first, second};
    }

    public static void main(String[] args) {

        int left = 10;
        int right = 19;

        System.out.println(Arrays.toString(
            closestPrimes(left, right)
        ));
    }
}
