import java.util.*;\n\n/**\n * Approach: Uses binary search to find the first bad version in O(log n) time.\n * Time Complexity: O(log n) where n is the number of versions.\n * Space Complexity: O(1) as only constant extra space is used.\n */\n/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int st=0;
        int ed=n;

        while(st<=ed){
            int mid=st+((ed-st)/2);
            if(isBadVersion(mid)==true){
                ed=mid-1;
            }
            else 
                st=mid+1;
        }
        return st;
    }
}\n\npublic class Driver {\n    public static void main(String[] args) {\n        // Test case 1: first bad version is 4 out of 5\n        TestSolution sol1 = new TestSolution(4);\n        System.out.println(sol1.firstBadVersion(5)); // expected 4\n        // Test case 2: first bad version is 1 out of 1\n        TestSolution sol2 = new TestSolution(1);\n        System.out.println(sol2.firstBadVersion(1)); // expected 1\n        // Test case 3: first bad version is 7 out of 10\n        TestSolution sol3 = new TestSolution(7);\n        System.out.println(sol3.firstBadVersion(10)); // expected 7\n    }\n}\n\n// Helper class to mock VersionControl behavior for testing\nclass TestSolution extends Solution {\n    private final int firstBad;\n    public TestSolution(int firstBad) {\n        this.firstBad = firstBad;\n    }\n    @Override\n    public boolean isBadVersion(int version) {\n        return version >= firstBad;\n    }\n}