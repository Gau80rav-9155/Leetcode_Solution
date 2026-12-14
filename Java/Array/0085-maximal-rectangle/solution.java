class Solution {
    public int maximalRectangle(char[][] matrix) {
        if (matrix.length == 0) return 0;

        int n = matrix[0].length;
        int[] heights = new int[n];
        int max = 0;

        for (char[] row : matrix) {
            for (int j = 0; j < n; j++) {
                heights[j] = row[j] == '1' ? heights[j] + 1 : 0;
            }

            int[] stack = new int[n + 1];
            int top = -1;

            for (int i = 0; i <= n; i++) {
                int curr = i == n ? 0 : heights[i];

                while (top >= 0 && heights[stack[top]] > curr) {
                    int h = heights[stack[top--]];
                    int w = top < 0 ? i : i - stack[top] - 1;
                    max = Math.max(max, h * w);
                }

                stack[++top] = i;
            }
        }

        return max;
    }
}