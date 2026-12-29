import java.util.*;\n\n/**\n * Solution for Trapping Rain Water problem.\n *\n * Approach:\n * Uses a monotonic decreasing stack to find bounded water between bars.\n * The stack stores indices of bars. When a higher bar is encountered, we pop\n * lower bars and calculate trapped water using the current bar as right boundary\n * and the new stack top as left boundary.\n *\n * Time Complexity: O(n) where n is the length of the height array.\n * Space Complexity: O(n) in the worst case for the stack.\n */\nclass Solution {
    public int trap(int[] height) {
// int[] leftmax=new int[height.length];
// int lm=Integer.MIN_VALUE;
// for (int idx = 0; idx < height.length; idx++) {
//     lm=Math.max(lm,height[idx]);
//     leftmax[idx]=lm;     
// }
// int [] rightmax=new int[height.length];
// int rm=Integer.MIN_VALUE;
// for(int  idx=height.length-1;idx>=0;idx--){
//     rm=Math.max(height[idx],rm);
//     rightmax[idx]=rm;
// }
// //System.out.println(Arrays.toString(leftmax));
// //System.out.println(Arrays.toString(rightmax));
// int wl=0;
// for (int idx = 0; idx < height.length; idx++) {
//     int mw=Math.min(rightmax[idx], leftmax[idx]);
//     wl+=(mw-height[idx])*1;
// }
// return wl;

// int[] lm=new int[height.length];
// Stack<Integer> leftmax=new Stack<>();
// for(int i=0;i<height.length;i++){
// while(!leftmax.isEmpty() && height[leftmax.peek()]<height[i]){
// lm[leftmax.peek()]=height[i];
// }
// leftmax.push(i);
// }
// while(!leftmax.isEmpty()){
// lm[leftmax.pop()]=0;
// }
// int[] rm=new int[height.length];
// Stack<Integer> rightmax=new Stack<>();
// for(int j=height.length-1;j>=0;j--){
// while(!rightmax.isEmpty() && height[rightmax.peek()]<height[j]){
// rm[rightmax.pop()]=height[j];
// }
// rightmax.push(j);
// }
// while(!rightmax.isEmpty()){
// rm[rightmax.pop()]=0;
// }
// System.out.println(Arrays.toString(lm));
// System.out.println(Arrays.toString(rm));
// return 0;


Stack<Integer> stk=new Stack<>();
int wl=0;
int curr=0;
for(int i=0;i<height.length;i++){
    curr=height[i];
    if(!stk.isEmpty() && curr>height[stk.peek()]){
        while(!stk.isEmpty() && curr>height[stk.peek()]){
            int rb=curr;
            int bt=height[stk.pop()];
            if(stk.isEmpty()){
             break;
            }
               int lb=height[stk.peek()];
                int width= i-stk.peek()-1;
            wl+=(Math.min(rb,lb)-bt)*width;
        }
    }
    stk.push(i);
}
// while(!stk.isEmpty()){
//             int rb=curr;
//             int bt=height[stk.pop()];
//             int lb=0;
//             if(!stk.isEmpty()){
//                 lb=height[stk.peek()];
//             }
//             int width= i-stk.peek()-1;
//             wl+=(Math.min(rb,lb)-bt)*width;
//         }
        return wl;
}
}\n\npublic class Driver {\n    public static void main(String[] args) {\n        Solution sol = new Solution();\n        int[] test1 = {0,1,0,2,1,0,1,3,2,1,2,1};\n        int[] test2 = {4,2,0,3,2,5};\n        int[] test3 = {2,0,2};\n        System.out.println("Test1 result: " + sol.trap(test1)); // expected 6\n        System.out.println("Test2 result: " + sol.trap(test2)); // expected 9\n        System.out.println("Test3 result: " + sol.trap(test3)); // expected 2\n    }\n}\n