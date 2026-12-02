class Solution {
    public int maxArea(int[] height) {
        int n = height.length;

        int pt1 = 0;
        int pt2 = n-1;
        int res = 0;

        while (pt1<pt2) {
            int h = Math.min(height[pt1], height[pt2]);
            int l = pt2 - pt1; 
            int area = h * l;
            res = Math.max(res, area);

            if (height[pt1] <= height[pt2]) {
                pt1++;
            } else {
                pt2--;
            }
        }

        return res;
    }
}