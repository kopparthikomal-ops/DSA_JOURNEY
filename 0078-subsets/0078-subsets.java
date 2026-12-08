class Solution {
    int getKb(int n, int k){
        return ((n>>k)&1);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        for(int i=0;i<(1<<n);i++){
            List <Integer> l = new ArrayList<>();
            for(int j=0;j<n;j++){
                if(getKb(i,j) == 1){
                    l.add(nums[j]);
                }
            }
            ans.add(l);
        }
        return ans;
    }
}