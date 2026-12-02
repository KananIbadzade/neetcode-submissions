class Solution {
    public int trap(int[] height) {
        int n = height.length;
        if (height == null || n == 0) return 0;
        int l=0;
        int r=n-1;
        int maxL = height[l];
        int maxR = height[r];
        int res =0;

        while (l<r) {
            if (height[l]<height[r]) {
                l++;
                maxL = Math.max(maxL, height[l]);
                res += maxL - height[l];
            } else {
                r--;
                maxR = Math.max(maxR, height[r]);
                res += maxR - height[r];
            }
        }

        return res;
    }
}
