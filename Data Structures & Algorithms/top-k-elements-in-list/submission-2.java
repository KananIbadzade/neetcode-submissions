class Solution {
    public int[] topKFrequent(int[] nums, int k) { 
        HashMap<Integer, Integer> map = new HashMap<>();
        

        for (int i=0; i<nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        List<Integer>[] list = new List[nums.length+1];
        for (int key : map.keySet()) {
            int freq = map.get(key);
            if (list[freq] == null) {
                list[freq] = new ArrayList<>();
            }   
            list[freq].add(key);
        }

        List<Integer> result = new ArrayList<>();
        for (int i=list.length-1; i>=0 && result.size() < k; i--) {
            if (list[i] != null) {
                result.addAll(list[i]);
            }
        }

        int[] resultArray = new int[k];
        for (int i=0; i<k; i++) {
            resultArray[i] = result.get(i);
        }

        return resultArray;
    }
}


//[1, 2, 2, 2, 3, 3, 4, 4, 4]
//[1=1, 2=3, 3=2, 4=3]
//[1={1},2={3}, 3={2, 4}]
// [2, 4] if k=2
