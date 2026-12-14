class Solution {
    public boolean isScramble(String s1, String s2) {
        int n = s1.length();
        if (n != s2.length()) return false;
        if (s1.equals(s2)) return true;

        int[][][] dp = new int[n][n][n + 1];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j][1] = s1.charAt(i) == s2.charAt(j) ? 1 : -1;
            }
        }

        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len <= n; i++) {
                for (int j = 0; j + len <= n; j++) {
                    for (int k = 1; k < len; k++) {
                        if ((dp[i][j][k] == 1 && dp[i + k][j + k][len - k] == 1) ||
                            (dp[i][j + len - k][k] == 1 && dp[i + k][j][len - k] == 1)) {
                            dp[i][j][len] = 1;
                            break;
                        }
                    }

                    if (dp[i][j][len] == 0) {
                        dp[i][j][len] = -1;
                    }
                }
            }
        }

        return dp[0][0][n] == 1;
    }
}