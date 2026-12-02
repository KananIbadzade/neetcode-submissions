class Solution {
    // pivot + binary search
    public int search(int[] nums, int target) {
      int pivot_index = findPiv(nums);
      int res = -1;
      
        if (target <= nums[nums.length-1] && target >= nums[pivot_index]) {
            res = binarySearch(nums, pivot_index, nums.length-1, target);
        } else {
            res = binarySearch(nums, 0, pivot_index-1, target);
        }

        return res;
    }

    public int findPiv(int[] nums) {
        if (nums.length == 1) return 0;
        if (nums[0] < nums[nums.length-1]) return 0;

        int l = 0;
        int r = nums.length-1;

        while(l<r) {
            int mid = (l+r)/2;

            if (nums[mid] > nums[mid+1]) return mid+1;
            if (nums[mid-1] > nums[mid]) return mid;

            if (nums[mid] > nums[r]) {
                l = mid+1;
            } else {
                r = mid;
            }
        }

        return r;
    }

    public int binarySearch(int[] nums, int l, int r, int target) {
        while(l<=r) {
            int mid = (l+r)/2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] > target) {
                r = mid-1;
            } else {
                l = mid+1;
            }
        }

        return -1;
    }
}
