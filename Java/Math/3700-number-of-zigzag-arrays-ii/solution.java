class Solution {
    static final long MOD = 1_000_000_007L;

    private long[][] multiply(long[][] a, long[][] b) {
        int n = a.length;
        long[][] c = new long[n][n];

        for (int i = 0; i < n; i++) {
            for (int k = 0; k < n; k++) {
                if (a[i][k] == 0) continue;
                for (int j = 0; j < n; j++) {
                    c[i][j] = (c[i][j] + a[i][k] * b[k][j]) % MOD;
                }
            }
        }
        return c;
    }

    private long[][] power(long[][] a, long e) {
        int n = a.length;
        long[][] r = new long[n][n];

        for (int i = 0; i < n; i++) r[i][i] = 1;

        while (e > 0) {
            if ((e & 1) == 1) r = multiply(r, a);
            a = multiply(a, a);
            e >>= 1;
        }

        return r;
    }

    public int zigZagArrays(int n, int l, int r) {
        int m = r - l + 1;

        if (n == 1) return m;

        int size = 2 * m;
        long[][] t = new long[size][size];

        for (int v = 0; v < m; v++) {
            for (int u = 0; u < v; u++) {
                t[v][m + u] = 1;
            }
            for (int u = v + 1; u < m; u++) {
                t[m + v][u] = 1;
            }
        }

        long[] base = new long[size];

        for (int a = 0; a < m; a++) {
            for (int b = 0; b < m; b++) {
                if (a == b) continue;
                if (b > a) base[b]++;
                else base[m + b]++;
            }
        }

        long[][] p = power(t, n - 2);

        long ans = 0;

        for (int i = 0; i < size; i++) {
            long cur = 0;
            for (int j = 0; j < size; j++) {
                cur = (cur + p[i][j] * base[j]) % MOD;
            }
            ans = (ans + cur) % MOD;
        }

        return (int) ans;
    }
}