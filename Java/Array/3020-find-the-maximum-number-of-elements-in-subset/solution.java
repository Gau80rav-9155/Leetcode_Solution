import java.util.*;

class Solution {
    public int maximumLength(int[] nums) {
        HashMap<Long, Integer> map = new HashMap<>();
        for (int x : nums) {
            map.put((long) x, map.getOrDefault((long) x, 0) + 1);
        }

        int ans = 1;

        if (map.containsKey(1L)) {
            int c = map.get(1L);
            ans = Math.max(ans, (c % 2 == 0) ? c - 1 : c);
        }

        for (long x : map.keySet()) {
            if (x == 1) {
                continue;
            }

            int len = 0;
            long cur = x;

            while (map.getOrDefault(cur, 0) >= 2) {
                len += 2;
                if (cur > 1000000000L) {
                    break;
                }
                cur *= cur;
            }

            if (map.getOrDefault(cur, 0) >= 1) {
                ans = Math.max(ans, len + 1);
            } else {
                ans = Math.max(ans, Math.max(1, len - 1));
            }
        }

        return ans;
    }
}