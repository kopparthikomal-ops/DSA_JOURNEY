class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap <Integer,Integer> map = new HashMap<>();
        int count = 0;
        int prefix = 0;
        // map.put(0, 1);
        for(int i=0; i<nums.length;i++){
            prefix += nums[i];
            if(prefix == k){
                count++;
            }
                int key = prefix - k;
                if(map.containsKey(key)){
                    count += map.get(key);
                }
                map.put(prefix, map.getOrDefault(prefix,0)+1);    
            }
        return count;
    }
}
