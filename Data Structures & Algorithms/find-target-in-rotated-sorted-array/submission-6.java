class Solution {
    //binary search (one pass)
    //  4, 5, 6, 1, 2, 3

    public int search(int[] nums, int target) {
        int n = nums.length-1;
        int l = 0;
        int r = n;

        while(l<=r) {
            int mid = (l+r)/2;

            if (nums[mid] == target) {
                return mid;
            }
            
            if (nums[mid] > nums[r]) {
                if (target >= nums[0] && target <= nums[mid]) {
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            } else {
                if (target >= nums[mid] && target <= nums[r]) {
                    l = mid + 1;
                } else {
                    r = mid - 1;
                }
            }
        }

        return -1;
    }
}
