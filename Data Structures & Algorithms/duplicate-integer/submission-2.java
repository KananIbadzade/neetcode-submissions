class Solution {
    public boolean hasDuplicate(int[] nums) {
        for (int i=0; i < nums.length; i++) {
            int check = nums[i];
            for (int j= 1 + i; j < nums.length; j++) {
                if (check == nums[j]) {
                    return true;
                } 
            }
        }
        return false;
    }
}
