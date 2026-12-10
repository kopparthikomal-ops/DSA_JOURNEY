class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n= nums.length;
        int ans[] = new int[n-k+1];
        if(k==1 || n==1){return nums;}
        ArrayDeque <Integer> Q = new ArrayDeque<>();
        Q.offerFirst(0);
        for(int i=1;i<n;i++){
            if(Q.peekFirst()<i-k+1){
                Q.pollFirst();
            }
            while(!Q.isEmpty() &&nums[Q.peekLast()]<nums[i]){
                Q.pollLast();
            }
            Q.offerLast(i);
            if(i>=k-1){
                ans[i-k+1] = nums[Q.peekFirst()];
            }
        }
        return ans;
    }
}