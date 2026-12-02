class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
    List<List<Integer>> result = new ArrayList<>();
    int n = nums.length;

    Arrays.sort(nums);

    for (int i=0; i<n-2; i++) {
        if (nums[i] > 0) break;

        if (i>0 && nums[i] == nums[i-1]) continue;

            int target = 0-nums[i];
            int pt1 = i+1;
            int pt2 = n-1;
            while(pt1<pt2) {
                List<Integer> list = new ArrayList<>();
                int sum = nums[pt1]+nums[pt2];

                if (sum == target) {  
                    list.add(nums[i]);
                    list.add(nums[pt1]);
                    list.add(nums[pt2]); 
                    result.add(list);
                    pt1++;
                    pt2--;

                    while(pt1<pt2 && nums[pt1] == nums[pt1-1]) pt1++;
                    while(pt1<pt2 && nums[pt2] == nums[pt2+1]) pt2--;

                } else if (sum<target) {
                    pt1++;
                } else {
                    pt2--;
                }
            }  
    }

    return result;
    }
}