class Solution {
    public int[] topKFrequent(int[] nums, int k) { 
        
        Map<Integer, Integer> count = new HashMap<>();
        // number = frequeny
        for (int num : nums) {
            if(!count.containsKey(num)) {
                count.put(num, 1);
            }
            count.put(num, count.get(num) + 1);
        }
        

        List<Integer>[] freq = new ArrayList[nums.length+2];
        // List of arrays
        for (int i=0; i<freq.length; i++) {
            freq[i] = new ArrayList<>();
        }

        // frequency is index of each array on the List.
        // values with same frequency are in same array at index of frequency
        for (Integer key : count.keySet()) {
            int frequency = count.get(key);
            freq[frequency].add(key);
        }

        // Gather top k frequent elements
        List<Integer> result = new ArrayList<>();
        for (int i=freq.length-1; i>0 && result.size() < k; i--) {
            if(!freq[i].isEmpty() && freq[i] != null) {
            result.addAll(freq[i]);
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
