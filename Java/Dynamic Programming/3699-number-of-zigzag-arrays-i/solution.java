class Solution {
    private static final int MOD = 1_000_000_007;

    public int zigZagArrays(int n, int l, int r) {
        int m = r - l + 1;

        if (n == 1) {
            return m;
        }

        long[] up = new long[m];
        long[] down = new long[m];

        for (int x = 0; x < m; x++) {
            up[x] = x;
            down[x] = m - 1 - x;
        }

        if (n == 2) {
            long ans = 0;
            for (int i = 0; i < m; i++) {
                ans = (ans + up[i] + down[i]) % MOD;
            }
            return (int) ans;
        }

        for (int len = 3; len <= n; len++) {
            long[] nextUp = new long[m];
            long[] nextDown = new long[m];

            long[] pref = new long[m];
            long[] suff = new long[m];

            pref[0] = down[0];
            for (int i = 1; i < m; i++) {
                pref[i] = (pref[i - 1] + down[i]) % MOD;
            }

            suff[m - 1] = up[m - 1];
            for (int i = m - 2; i >= 0; i--) {
                suff[i] = (suff[i + 1] + up[i]) % MOD;
            }

            for (int y = 0; y < m; y++) {
                if (y > 0) {
                    nextUp[y] = pref[y - 1];
                }
                if (y < m - 1) {
                    nextDown[y] = suff[y + 1];
                }
            }

            up = nextUp;
            down = nextDown;
        }

        long ans = 0;
        for (int i = 0; i < m; i++) {
            ans = (ans + up[i] + down[i]) % MOD;
        }

        return (int) ans;
    }
}