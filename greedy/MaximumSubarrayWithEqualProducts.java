/*
    You are given an array of positive integers nums.
    An array arr is called product equivalent if prod(arr) == lcm(arr) * gcd(arr), where:
    prod(arr) is the product of all elements of arr.
    gcd(arr) is the GCD of all elements of arr.
    lcm(arr) is the LCM of all elements of arr.
    Return the length of the longest product equivalent subarray of nums.

    Example 1:
    Input: nums = [1,2,1,2,1,1,1]
    Output: 5
    Explanation: 
    The longest product equivalent subarray is [1, 2, 1, 1, 1], where prod([1, 2, 1, 1, 1]) = 2, gcd([1, 2, 1, 1, 1]) = 1, and lcm([1, 2, 1, 1, 1]) = 2.

    Example 2:
    Input: nums = [2,3,4,5,6]
    Output: 3
    Explanation: 
    The longest product equivalent subarray is [3, 4, 5].

    Example 3:
    Input: nums = [1,2,3,1,4,5,1]
    Output: 5

    Constraints:
    2 <= nums.length <= 100
    1 <= nums[i] <= 10
*/

public class MaximumSubarrayWithEqualProducts {

    // Brute Force aproach, checking every possible subarray and checking if the
    // product of the subarray is equal to the product of the maximum element in
    // that subarray.
    class Solution {
        private int GCDoFTwoNums(int a, int b) {
            return b == 0 ? a : GCDoFTwoNums(b, a % b);
        }

        public int LCMoFTwoNums(int a, int b) {
            return (a / GCDoFTwoNums(a, b)) * b;
        }

        public int maxLength(int[] nums) {
            int n = nums.length;
            int maxLen = 0;

            for (int i = 0; i < n - 1; i++) {
                int currLCM = nums[i];
                int currGCD = nums[i];
                int prod = nums[i];
                for (int j = i + 1; j < n; j++) {
                    currGCD = GCDoFTwoNums(currGCD, nums[j]);

                    currLCM = LCMoFTwoNums(currLCM, nums[j]);

                    prod *= nums[j];

                    if (prod == currLCM * currGCD) {
                        maxLen = Math.max(maxLen, j - i + 1);
                    }
                }
            }

            return maxLen;
        }
    }

    // Slightly optimal approach, using the fact that the product of the subarray is
    // equal to the product of the maximum element in that subarray if and only if
    // the subarray contains at most one prime factor. So we can use a sliding
    // window approach to find the maximum length of such subarrays
    public int maxLength(int[] nums) {
        int[] primes = { 2, 3, 5, 7 };

        int[] last = { -1, -1, -1, -1 };

        int best = 2;
        int left = 0;

        for (int right = 0; right < nums.length; right++) {
            for (int k = 0; k < 4; k++) {
                if (nums[right] % primes[k] == 0) {
                    left = Math.max(left, last[k] + 1);
                    last[k] = right;
                }
            }

            best = Math.max(best, right - left + 1);
        }

        return best;
    }
}
