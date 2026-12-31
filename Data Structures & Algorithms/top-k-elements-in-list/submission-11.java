public class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> f = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            if(f.containsKey(nums[i])){
                int s = f.get(nums[i]) + 1;
                f.put(nums[i] , s);
            }else{
                f.put(nums[i], 1);
            }
        }
        ArrayList<Integer>[] b = new ArrayList[nums.length + 1];
        for(int n : f.keySet()){
            if(b[f.get(n)] == null){
                ArrayList<Integer> ints = new ArrayList<>();
                ints.add(n);
                b[f.get(n)] = ints;
            }else{
                b[f.get(n)].add(n);
            }
        }
        ArrayList<Integer> ints = new ArrayList<>();
        for(int i = b.length - 1; i >=0; i--){
            if(b[i] != null){
                while(b[i] != null && k != 0 && b[i].size() != 0){
                    ints.add(b[i].get(0));
                    b[i].remove(0);
                    k--;
                }
            }
        }


        //int[] ans = new int[k];
int[] ans = ints.stream().mapToInt(Integer::intValue).toArray();
        return ans;
    }
}