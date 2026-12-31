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
        PriorityQueue<Map.Entry<Integer, Integer>> pq = 
            new PriorityQueue<>(Map.Entry.comparingByValue(Comparator.reverseOrder()));

        // Insert all HashMap elements
        pq.addAll(f.entrySet());
        int[] ans = new int[k];
        while(k > 0){
            Map.Entry<Integer, Integer> entry = pq.poll();
            int key = entry.getKey();
            ans[k-1] = key;
            k--;
        }
        return ans;
    }
}