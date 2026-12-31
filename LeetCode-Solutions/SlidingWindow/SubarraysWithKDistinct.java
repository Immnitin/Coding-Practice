import java.util.*;

/**
 * Solution for counting subarrays with exactly K distinct integers.
 *
 * Approach:
 * The problem is solved using the sliding window (two‑pointer) technique.
 * The number of subarrays with exactly K distinct numbers equals the number
 * of subarrays with at most K distinct numbers minus the number of subarrays
 * with at most (K‑1) distinct numbers. The helper method {@code atmostk}
 * maintains a window [lt, rt] and a frequency map. When the window contains
 * more than K distinct values, the left pointer is moved forward while
 * updating the map. For each position of {@code rt}, the count of valid
 * subarrays ending at {@code rt} is {@code rt - lt + 1}.
 *
 * Time Complexity: O(N) where N is the length of the input array, because
 * each element is visited at most twice (once by the right pointer and once
 * by the left pointer).
 *
 * Space Complexity: O(K) for the hash map that stores frequencies of at most
 * K distinct numbers.
 */
class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return atmostk(nums, k) - atmostk(nums, k - 1);
    }

    public int atmostk(int[] nums, int k) {
        int lt = 0;
        int rt = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        int count = 0;
        while (rt < nums.length) {
            map.put(nums[rt], map.getOrDefault(nums[rt], 0) + 1);
            while (map.size() > k) {
                map.put(nums[lt], map.getOrDefault(nums[lt], 0) - 1);
                if (map.get(nums[lt]) == 0) {
                    map.remove(nums[lt]);
                }
                lt++;
            }
            if (map.size() <= k) {
                count += rt - lt + 1;
            }
            rt++;
        }
        return count;
    }
}

public class Driver {
    public static void main(String[] args) {
        Solution sol = new Solution();

        int[] nums1 = {1,2,1,2,3};
        int k1 = 2;
        System.out.println(sol.subarraysWithKDistinct(nums1, k1)); // Expected: 7

        int[] nums2 = {1,2,1,3,4};
        int k2 = 3;
        System.out.println(sol.subarraysWithKDistinct(nums2, k2)); // Expected: 3

        int[] nums3 = {1,1,1,1,1};
        int k3 = 1;
        System.out.println(sol.subarraysWithKDistinct(nums3, k3)); // Expected: 15
    }
}
