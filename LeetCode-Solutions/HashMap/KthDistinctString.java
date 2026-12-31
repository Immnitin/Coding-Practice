import java.util.*;\n\n/**\n * Finds the k-th distinct string in the given array.\n *\n * Approach:\n * - Use a LinkedHashMap to preserve insertion order while counting occurrences.\n * - First pass: populate map with counts.\n * - Second pass: iterate over entries in insertion order, count strings with count == 1.\n * - Return the string when the distinct count reaches k; otherwise return empty string.\n *\n * Time Complexity: O(n), where n is the length of the array.\n * Space Complexity: O(n) for the map storing up to n entries.\n */\nclass Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String,Integer> map=new LinkedHashMap<>();
        for(int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        // System.out.println(map);
        int count=0;
        for(Map.Entry<String,Integer> entry:map.entrySet()){
            if(entry.getValue()==1){
                count++;
                // System.out.println(count+" "+entry.getKey());
                if(count==k){
                    return entry.getKey();
                }
            }
        }
        return "";
    }
}\n\npublic class Main {\n    public static void main(String[] args) {\n        Solution sol = new Solution();\n        String[] arr1 = {\"d\",\"b\",\"c\",\"b\",\"c\",\"a\"};\n        System.out.println(sol.kthDistinct(arr1, 1)); // d\n        String[] arr2 = {\"aaa\",\"aa\",\"a\"};\n        System.out.println(sol.kthDistinct(arr2, 2)); // (empty)\n        String[] arr3 = {\"apple\",\"banana\",\"apple\",\"orange\",\"banana\",\"grape\"};\n        System.out.println(sol.kthDistinct(arr3, 2)); // grape\n    }\n}\n