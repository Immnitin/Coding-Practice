import java.util.*;\n\n/**\n * Solution for finding the length of the longest nice subarray.\n * <p>\n * Approach:\n * Uses a sliding window (two pointers) with a bitmask to keep track of which bits are\n * present in the current window. When adding a new element would cause a bit conflict\n * (i.e., the element shares a set bit with any element already in the window), the\n * left side of the window is moved forward, removing elements from the mask until the\n * conflict disappears. The window size is updated to track the maximum length.\n * </p>\n *\n * Time Complexity: O(n), where n is the length of the input array.\n * Space Complexity: O(1), only a few integer variables are used.\n */\nclass Solution {
    public int longestNiceSubarray(int[] nums) {
        int mask=0;
        int rt=0;
        int lt=0;
        int max=0;
        while(rt<nums.length){
            if((mask & nums[rt])==0){
                mask|=nums[rt];
                max=Math.max(max,rt-lt+1);
            }
            else {
                while((mask & nums[rt])!=0 && lt<=rt){
                    mask ^=nums[lt];
                    lt++;
                }
                mask|=nums[rt];
            }
            rt++;
        }
        return max;
    }
}\n\npublic class Driver {\n    public static void main(String[] args) {\n        Solution sol = new Solution();\n        int[] test1 = {1, 3, 8, 48, 10};\n        int[] test2 = {5, 1, 2, 3, 4};\n        int[] test3 = {0, 0, 0};\n        System.out.println(sol.longestNiceSubarray(test1));\n        System.out.println(sol.longestNiceSubarray(test2));\n        System.out.println(sol.longestNiceSubarray(test3));\n    }\n}