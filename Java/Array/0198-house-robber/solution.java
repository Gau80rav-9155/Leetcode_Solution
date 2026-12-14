class Solution {
    public int rob(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        int prev2 = 0; 
        int prev1 = 0; 
        for (int v : nums) {
            int cur = Math.max(prev1, prev2 + v);
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }
}
