import java.util.*;\n\n/**\n * Minimum Window Substring\n *\n * Approach:\n * Uses a sliding window with two pointers (left and right) and a hashmap to\n * keep track of required character frequencies. The window expands by moving\n * the right pointer and contracts by moving the left pointer while all required\n * characters are satisfied. The smallest window that satisfies the condition\n * is recorded.\n *\n * Time Complexity: O(|S| + |T|) where |S| is the length of the source string\n * and |T| is the length of the target string.\n *\n * Space Complexity: O(|T|) for the hashmap storing character counts.\n */\nclass Solution {
    public String minWindow(String s, String t) {
        HashMap<Character,Integer> reqmap=new HashMap<>();
        for(char ch: t.toCharArray()){
            reqmap.put(ch, reqmap.getOrDefault(ch,0)+1);
        }

        int lt=0;
        int rt=0;
        HashMap<Character,Integer> map=new HashMap<>();
        int formed=0;
        int min=Integer.MAX_VALUE;
        String res="";

        while(rt<s.length()){
            map.put(s.charAt(rt),map.getOrDefault(s.charAt(rt),0)+1);
            /* 
            count formed only when == because, 
                if you count formed if character presents only , then suppose that the 
                current map contains more number of 'a' than in reqmap and you keep on 
                incrementing formed, 
                and then with what will you equate or check, 
                because, you are counting formed for every character present in s irrespective of the frequency of characters in t, you cant equate it with 
                t.length()
            */
            if(reqmap.containsKey(s.charAt(rt)) && map.get(s.charAt(rt)).equals(reqmap.get(s.charAt(rt)))){
                formed++;
            }

            while(formed==reqmap.size()){
                  if(min> rt-lt+1){
                    min=rt-lt+1;
                    res=s.substring(lt,rt+1);
                }
                if(reqmap.containsKey(s.charAt(lt)) && map.get(s.charAt(lt)).equals(reqmap.get(s.charAt(lt)))){
                /**
                if you have come inside loop means , the character at lt , is present in 
                map and reqmap, and decrementing the count of this character will 
                fail a character's condition so decrement formed.
                 */
                formed--;
                }
                map.put(s.charAt(lt),map.getOrDefault(s.charAt(lt),0)-1);
                lt++;  
            }
            rt++;
        }
        return res;

    }
}\n\npublic class Driver {\n    public static void main(String[] args) {\n        Solution sol = new Solution();\n        String s1 = \"ADOBECODEBANC\";\n        String t1 = \"ABC\";\n        System.out.println(\"Result 1: \" + sol.minWindow(s1, t1)); // Expected: \"BANC\"\n\n        String s2 = \"a\";\n        String t2 = \"a\";\n        System.out.println(\"Result 2: \" + sol.minWindow(s2, t2)); // Expected: \"a\"\n\n        String s3 = \"a\";\n        String t3 = \"aa\";\n        System.out.println(\"Result 3: \" + sol.minWindow(s3, t3)); // Expected: \"\"\n    }\n}\n