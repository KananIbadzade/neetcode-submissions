class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0 ) return 0;

        Set<Integer> set = new HashSet<>();
        int maxLength = 0;

        for (int num : nums) {
            set.add(num);
        }

        for (int num : nums) {
            if (!set.contains(num-1)) {
                int currLength = 1;

                while (set.contains(num+1)) {
                    num++;
                    currLength++;
                }
                maxLength = Math.max(currLength, maxLength);
            }
        }

        return maxLength;
    }
}
