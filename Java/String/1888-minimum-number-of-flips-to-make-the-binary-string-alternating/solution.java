class Solution {
    public int minFlips(String s) {
        int n = s.length();
        String str = s + s;

        int diff1 = 0, diff2 = 0;
        int res = Integer.MAX_VALUE;

        for (int i = 0; i < str.length(); i++) {

            char expected1 = (i % 2 == 0) ? '0' : '1';
            char expected2 = (i % 2 == 0) ? '1' : '0';

            if (str.charAt(i) != expected1) diff1++;
            if (str.charAt(i) != expected2) diff2++;

            if (i >= n) {
                char prev = str.charAt(i - n);

                char exp1 = ((i - n) % 2 == 0) ? '0' : '1';
                char exp2 = ((i - n) % 2 == 0) ? '1' : '0';

                if (prev != exp1) diff1--;
                if (prev != exp2) diff2--;
            }

            if (i >= n - 1) {
                res = Math.min(res, Math.min(diff1, diff2));
            }
        }

        return res;
    }
}