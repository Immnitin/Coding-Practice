import java.util.*;\n\n/**\n * Solution for counting substrings containing at least one 'a', 'b', and 'c'.\n *\n * Approach:\n * Uses a sliding window (two pointers) to maintain a window that\n * contains at least one of each character. For each right pointer\n * expansion, when the window satisfies the condition, all substrings\n * starting at the current left pointer up to the end of the string are\n * valid, so we add (n - rt) to the count and then shrink from the left.\n *\n * Time Complexity: O(n), where n is the length of the input string.\n *\n * Space Complexity: O(1) – only a fixed-size frequency array is used.\n */\nclass Solution {
    public int numberOfSubstrings(String s) {
        int[] freq=new int[3];
        int n=s.length();
        int lt=0;
        int rt=0;
        int count=0;

        while(rt<n){
            freq[s.charAt(rt)-'a']++;
            while(freq[0]!=0 && freq[1]!=0 && freq[2]!=0){
                count+=n-rt;
                freq[s.charAt(lt)-'a']--;
                lt++;
            }
            rt++;
        }
        return count;
    }
}\n\npublic class Driver {\n    public static void main(String[] args) {\n        Solution sol = new Solution();\n        String[] tests = {\"abcabc\", \"aaabbbccc\", \"abac\"};\n        for (String s : tests) {\n            int result = sol.numberOfSubstrings(s);\n            System.out.println(\"Input: \" + s + \" => \" + result);\n        }\n    }\n}\n