class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] ans = new int[2];
        Map<Integer, Integer> vals = new HashMap<>();
        int required;
        for(int i = 0; i < nums.length; i++){
             required = target - nums[i]; 
            if(vals.keySet().contains(nums[i])){
                ans[0] = vals.get(nums[i]);
                ans[1] = i;
                return ans;
            }else{
                vals.put(required, i);
            }
        }
        return ans;
    }
}
