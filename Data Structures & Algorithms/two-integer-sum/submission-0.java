class Solution {
    public int[] twoSum(int[] nums, int target) {
        for(int i=0; i <nums.length; i++) {
            for (int j=1 + i; j <nums.length; j++) {
                if(nums[i] + nums[j] == target && i<j) {
                    return new int[]{i, j};
                } else if(nums[i] + nums[j] == target && i>j) {
                    return new int[]{j, i};
                }
            }
        }
        return null;
    }
}
