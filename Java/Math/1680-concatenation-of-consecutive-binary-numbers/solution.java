class Solution {
    public int concatenatedBinary(int n) {
        long mod = 1000000007L;
        long ans = 0;
        int bits = 0;
        for (int i = 1; i <= n; i++) {
            if ((i & (i - 1)) == 0) bits++;
            ans = ((ans << bits) + i) % mod;
        }
        return (int) ans;
    }
}