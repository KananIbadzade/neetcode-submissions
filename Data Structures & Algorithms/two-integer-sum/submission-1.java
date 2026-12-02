class Solution {
    public int[] twoSum(int[] nums, int target) {
     for (int i=0; i<nums.length-1; i++) {
        int diff = target - nums[i];
        for (int j=1 +i; j<nums.length; j++) {
            if(diff == nums[j]) {
                if(i<j) {
                    return new int[]{i, j};
                } else {
                    return new int[]{j, i};
                }
            }
        }
     }
     return null;
    }
}
