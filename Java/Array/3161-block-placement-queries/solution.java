import java.util.*;

class Solution {
    int[] seg;
    int MAX;

    void update(int node, int l, int r, int idx, int val) {
        if (l == r) {
            seg[node] = val;
            return;
        }

        int mid = (l + r) >> 1;

        if (idx <= mid)
            update(node * 2, l, mid, idx, val);
        else
            update(node * 2 + 1, mid + 1, r, idx, val);

        seg[node] = Math.max(seg[node * 2], seg[node * 2 + 1]);
    }

    int query(int node, int l, int r, int ql, int qr) {
        if (ql > r || qr < l) return 0;

        if (ql <= l && r <= qr) return seg[node];

        int mid = (l + r) >> 1;

        return Math.max(
            query(node * 2, l, mid, ql, qr),
            query(node * 2 + 1, mid + 1, r, ql, qr)
        );
    }

    public List<Boolean> getResults(int[][] queries) {
        MAX = 0;

        for (int[] q : queries)
            MAX = Math.max(MAX, q[1]);

        MAX++;

        seg = new int[4 * (MAX + 1)];

        TreeSet<Integer> set = new TreeSet<>();
        set.add(0);
        set.add(MAX);

        update(1, 0, MAX, MAX, MAX);

        List<Boolean> ans = new ArrayList<>();

        for (int[] q : queries) {
            if (q[0] == 1) {
                int x = q[1];

                Integer prev = set.lower(x);
                Integer next = set.higher(x);

                set.add(x);

                update(1, 0, MAX, x, x - prev);
                update(1, 0, MAX, next, next - x);

            } else {
                int x = q[1];
                int sz = q[2];

                Integer prev = set.floor(x);

                int best = query(1, 0, MAX, 0, x);
                best = Math.max(best, x - prev);

                ans.add(best >= sz);
            }
        }

        return ans;
    }
}