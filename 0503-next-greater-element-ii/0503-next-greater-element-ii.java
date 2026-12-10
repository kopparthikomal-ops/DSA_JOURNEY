class Solution {
    public int[] nextGreaterElements(int[] nums) {
    int n = nums.length;
    Stack <Integer> st = new Stack<>();
    int b [] = new int[n];
    Arrays.fill(b,-1);
    for(int i=0;i<n;i++){
        st.push(i);
    } 
    for(int i=0;i<n;i++){
        while(!st.isEmpty() && nums[i] > nums[st.peek()]){
            b[st.pop()] = nums[i];
            // st.pop();
        }
        st.push(i);
    }
     return b;
    }
}