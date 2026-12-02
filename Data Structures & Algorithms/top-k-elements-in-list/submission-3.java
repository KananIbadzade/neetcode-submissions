class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;

        //hashmap
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // bucket initialize
        List<Integer>[] list = new List[n+1];
        
        // put all keys to the bucket lists
        for (int key : map.keySet()) {
            int freq = map.get(key);
            if (list[freq] == null) {
                list[freq] = new ArrayList<>();
            }
            list[freq].add(key);
        }

        
        // get the top k frequent elements
        List<Integer> res = new ArrayList<>();
        for (int i=list.length-1; i >=0 && res.size() < k; i--) {
            if (list[i] != null) {
                res.addAll(list[i]);
            }
        }
        
        // convert to array so you can return it 
        int[] ans = new int[k];
        for (int i = 0; i < k; i++) {
        ans[i] = res.get(i);
        }

        return ans;
    }
}
