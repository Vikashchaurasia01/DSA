/*
    An ugly number is a positive integer that is divisible by a, b, or c.
    Given four integers n, a, b, and c, return the nth ugly number.
    
    Example 1:
    Input: n = 3, a = 2, b = 3, c = 5
    Output: 4
    Explanation: The ugly numbers are 2, 3, 4, 5, 6, 8, 9, 10... The 3rd is 4.

    Example 2:
    Input: n = 4, a = 2, b = 3, c = 4
    Output: 6
    Explanation: The ugly numbers are 2, 3, 4, 6, 8, 9, 10, 12... The 4th is 6.

    Example 3:
    Input: n = 5, a = 2, b = 11, c = 13
    Output: 10
    Explanation: The ugly numbers are 2, 4, 6, 8, 10, 11, 12, 13... The 5th is 10.

    Constraints:
    1 <= n, a, b, c <= 10^9
    1 <= a * b * c <= 10^18
    It is guaranteed that the result will be in range [1, 2 * 10^9].
*/

public class UglyNumberIII {
    class Solution {
        private long ab, bc, ac, abc;

        private long findGcd(long a, long b) {
            if (b == 0)
                return a;

            return findGcd(b, a % b);
        }

        private long findLcm(long a, long b) {
            long gcd = findGcd(a, b);

            return (a / gcd) * b;
        }

        private long countUglyNumbers(long mid, int a, int b, int c) {
            long count = mid / a + mid / b + mid / c;

            count -= mid / ab;
            count -= mid / ac;
            count -= mid / bc;

            count += mid / abc;

            return count;
        }

        public int nthUglyNumber(int n, int a, int b, int c) {
            ab = findLcm(1L * a, 1L * b);
            bc = findLcm(1L * b, 1L * c);
            ac = findLcm(1L * a, 1L * c);
            abc = findLcm(ab, 1L * c);
            long res = 2 * 1_000_000_000;

            long l = 1;
            long r = res;

            while (l <= r) {
                long mid = l + (r - l) / 2;

                if (countUglyNumbers(mid, a, b, c) >= (1L * n)) {
                    res = mid;
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            }

            return (int) res;
        }
    }
}
