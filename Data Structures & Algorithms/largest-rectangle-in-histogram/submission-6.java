class Solution {
    public int largestRectangleArea(int[] heights) {
    Stack<Integer> stack = new Stack<>();
    int n = heights.length;
    

    for (int i=0; i<n; i++) {
        int left = i-1;
        int right = i+1;
        int width = 1;

        while(left > -1 && heights[i] <= heights[left]) {
            width++;
            left--;
        }

        while(right < n && heights[i] <= heights[right]) {
            width++;
            right++;
        }

        int area = heights[i] * width;
        if (stack.isEmpty() || stack.peek() < area) {
            stack.push(area);
        }
    }   


    return stack.peek();     
    }
}
