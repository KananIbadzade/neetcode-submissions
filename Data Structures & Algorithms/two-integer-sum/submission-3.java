class Solution {
    public int[] twoSum(int[] nums, int target) {
     
    for (int j=0; j< nums.length-1; j++) {
        
        int diff = target - nums[j];

        for (int i=1+j; i<nums.length; i++) {
    
            if (diff == nums[i]) {
                return new int[]{j, i};
            }
        }
    }
        return null;
    }
}
