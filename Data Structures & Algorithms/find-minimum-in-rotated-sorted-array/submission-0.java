class Solution {
    /*
    [3, 4, 5, 6, 1, 2]
    l=0, r=5
    mid = 2 (5) compare with arr[r]
    l= mid
    
    l=2 (5), r=5 (2)
    mid=3 (6) compare with arr[r]
    l=mid

    l=3 (6), r=5 (2)
    mid=4 (1) compare with arr[r]
    r= mid

    l=3 (6), r(4) 1
    mid=3 (6) comapre with arr[r]
    l

    */
    public int findMin(int[] nums) {
        if (nums.length == 1) return nums[0];
        int l = 0;
        int r = nums.length-1;

        if (nums[0] < nums[r]) return nums[0];
        

        while(l<r) {
            int mid = (l+r)/2;

            if (nums[mid] > nums[mid+1]) return nums[mid+1];
            if (nums[mid] < nums[mid-1]) return nums[mid];

            if (nums[mid] < nums[r]) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }

        return l;
    }
}
