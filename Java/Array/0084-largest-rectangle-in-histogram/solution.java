class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] stack = new int[n + 1];
        int top = -1;
        int max = 0;

        for (int i = 0; i <= n; i++) {
            int curr = i == n ? 0 : heights[i];

            while (top >= 0 && heights[stack[top]] > curr) {
                int h = heights[stack[top--]];
                int w = top < 0 ? i : i - stack[top] - 1;
                max = Math.max(max, h * w);
            }

            stack[++top] = i;
        }

        return max;
    }
}