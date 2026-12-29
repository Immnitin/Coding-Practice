import java.util.Arrays;

/**
 * Approach: Uses top‑down recursion with memoization (DFS) to compute the length of the longest common subsequence.
 * The function count(i,j) returns the LCS length for prefixes ending at i in text1 and j in text2.
 * Results are stored in a 2‑D dp array initialized to -1 to avoid recomputation.
 *
 * Time Complexity: O(m*n) where m and n are the lengths of the two strings, because each state (i,j) is computed once.
 * Space Complexity: O(m*n) for the memoization table plus O(m+n) recursion stack in the worst case.
 */

class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int[][] dp=new int[text1.length()][text2.length()];
        for(int[] ar:dp){
            Arrays.fill(ar,-1);
        }
        count(text1,text2,dp,text1.length()-1, text2.length()-1);

        return dp[text1.length()-1][text2.length()-1];
    }
    public int count(String s1, String s2,int[][] dp, int i1, int i2){
        if(i1<0 || i2<0){
            return 0;
        }
        if(dp[i1][i2]!=-1){
            return dp[i1][i2];
        }
        int nm=0;
        int m=0;
        if(s1.charAt(i1)==s2.charAt(i2)){
            m=1+count(s1,s2,dp,i1-1,i2-1);
        }
        else
            nm=Math.max(count(s1,s2,dp,i1-1,i2),count(s1,s2,dp,i1,i2-1));

        return dp[i1][i2]=Math.max(m,nm);
    }
}

public class Driver {
    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.longestCommonSubsequence("abcde", "ace"));
        System.out.println(sol.longestCommonSubsequence("abc", "abc"));
        System.out.println(sol.longestCommonSubsequence("abc", "def"));
    }
}
