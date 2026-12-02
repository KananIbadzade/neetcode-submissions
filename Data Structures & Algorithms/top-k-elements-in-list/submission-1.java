class Solution {
    public int[] topKFrequent(int[] nums, int k) { 
        
        Map<Integer, Integer> group = new HashMap<>();
        // number = frequeny
        for (int i=0; i<nums.length; i++) {
            
            if (!group.containsKey(nums[i])) {
                group.put(nums[i], 1);
            } else {
                 group.put(nums[i], group.get(nums[i]) + 1);
            }
        }

        List<Integer>[] bucket = new ArrayList[nums.length+2];
        // List of arrays
        for(int i=0; i< bucket.length; i++) {
            bucket[i] = new ArrayList<>();
        }

        // frequency is index of each array on the List.
        // values with same frequency are in same array at index of frequency
        for(Integer key :group.keySet()) {
          bucket[group.get(key)].add(key);  
        }

         // Gather top k frequent elements
        List<Integer> result = new ArrayList<>();
        for (int i=bucket.length-1; i>0 && result.size() < k; i--) {
            if (bucket[i] != null) {
                result.addAll(bucket[i]);
            }
        }

        // Easy way to convert List<Integer> to int[]
        int[] resultArray = new int[k];
        for (int i = 0; i < k; i++) {
            resultArray[i] = result.get(i);
        }

        return resultArray;
    }
}


//[1, 2, 2, 2, 3, 3, 4, 4, 4]
//[1=1, 2=3, 3=2, 4=3]
//[1={1},2={3}, 3={2, 4}]
// [2, 7] if k=2
