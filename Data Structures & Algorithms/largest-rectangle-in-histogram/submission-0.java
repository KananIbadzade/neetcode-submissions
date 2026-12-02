class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        Stack<Integer> stack = new Stack<>();

        for (int i=0; i<n; i++) {
            int weight = 1;
            int height = heights[i];
            int back = i-1;
            int front = i+1;

            // check left heights and increase weight till neigbhor hegiht is less than 
            while( back > -1 && heights[back] >= heights[i]) {
                weight++;
                back--;
            }

            // check right heights and increase weight till neigbhor hegiht is less than 
            while(front < n && heights[front] >= heights[i]) {
                weight++;
                front++;
            }

            int area = weight * height;
            if (stack.isEmpty() || stack.peek() < area) {
                stack.push(area);
            }
        }

        return stack.peek();
    }
}
