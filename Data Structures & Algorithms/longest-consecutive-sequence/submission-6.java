class Solution {
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        int res = 1;
        int max = 1;
        boolean test = false;
        
        if (nums.length == 0) {
            return 0;
        }


        for (int i=0; i<nums.length-1; i++) {
            int a = nums[i] + 1;
            if (a == nums[i+1]) {
                res++;
                max = Math.max(max, res); // <-- update max if needed
                test = true;
            } else if (nums[i] == nums[i+1]) {
                continue; //skip dublicates
            } else {
                res = 1;
            }
        }

        if (test == true) {
            return max;
        } else {
            return 1;
        }
    }
}
