import java.util.*;\n\n/**\n * Approach: Iterate over all possible subarrays of the input list. For each starting index i, a new HashSet is created to keep track of distinct elements seen so far as the end index j expands. After adding the element at j, the size of the set (the number of distinct values in the current subarray) is squared and added to the running total.\n *\n * Time Complexity: O(n^2) – there are O(n^2) subarrays and each insertion into the HashSet is O(1) on average.\n * Space Complexity: O(n) – the HashSet can contain at most n distinct elements for a given start index.\n */\nclass Solution {
    public int sumCounts(List<Integer> nums) {
        int sum = 0;
        int n = nums.size();

        for (int i = 0; i < n; i++) {
            HashSet<Integer> set = new HashSet<>();

            for (int j = i; j < n; j++) {
                set.add(nums.get(j));

                sum += set.size() * set.size();
            }
        }

        return sum;
    }
}
\n\npublic class Driver {\n    public static void main(String[] args) {\n        Solution sol = new Solution();\n        List<Integer> test1 = Arrays.asList(1, 2, 1);\n        System.out.println("Result for [1,2,1]: " + sol.sumCounts(test1));\n        List<Integer> test2 = Arrays.asList(1, 1, 1, 1);\n        System.out.println("Result for [1,1,1,1]: " + sol.sumCounts(test2));\n        List<Integer> test3 = Arrays.asList(1, 2, 3, 4);\n        System.out.println("Result for [1,2,3,4]: " + sol.sumCounts(test3));\n    }\n}\n