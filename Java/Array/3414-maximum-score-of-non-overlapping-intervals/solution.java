class Solution {
    public int[] maximumWeight(List<List<Integer>> intervals) {
        int n = intervals.size();

        int[][] a = new int[n][4];
        for (int i = 0; i < n; i++) {
            a[i][0] = intervals.get(i).get(0);
            a[i][1] = intervals.get(i).get(1);
            a[i][2] = intervals.get(i).get(2);
            a[i][3] = i;
        }

        Arrays.sort(a, (x, y) -> {
            if (x[1] != y[1]) return Integer.compare(x[1], y[1]);
            return Integer.compare(x[3], y[3]);
        });

        int[] prev = new int[n];
        for (int i = 0; i < n; i++) {
            int lo = 0, hi = i - 1;
            int ans = -1;

            while (lo <= hi) {
                int mid = (lo + hi) >>> 1;
                if (a[mid][1] < a[i][0]) {
                    ans = mid;
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            }
            prev[i] = ans;
        }

        long[][] dp = new long[n + 1][5];
        List<Integer>[][] path = new ArrayList[n + 1][5];

        for (int i = 0; i <= n; i++) {
            for (int k = 0; k <= 4; k++) {
                path[i][k] = new ArrayList<>();
            }
        }

        for (int i = 1; i <= n; i++) {
            for (int k = 1; k <= 4; k++) {
                dp[i][k] = dp[i - 1][k];
                path[i][k] = new ArrayList<>(path[i - 1][k]);

                int p = prev[i - 1] + 1;
                long score = dp[p][k - 1] + a[i - 1][2];

                List<Integer> candidate = new ArrayList<>(path[p][k - 1]);
                candidate.add(a[i - 1][3]);
                Collections.sort(candidate);

                if (score > dp[i][k] ||
                    (score == dp[i][k] && compare(candidate, path[i][k]) < 0)) {
                    dp[i][k] = score;
                    path[i][k] = candidate;
                }
            }
        }

        List<Integer> best = path[n][1];

        for (int k = 2; k <= 4; k++) {
            if (dp[n][k] > dp[n][best.size()] ||
                (dp[n][k] == dp[n][best.size()] &&
                 compare(path[n][k], best) < 0)) {
                best = path[n][k];
            }
        }

        int[] result = new int[best.size()];
        for (int i = 0; i < best.size(); i++) {
            result[i] = best.get(i);
        }

        return result;
    }

    private int compare(List<Integer> a, List<Integer> b) {
        int n = Math.min(a.size(), b.size());

        for (int i = 0; i < n; i++) {
            if (!a.get(i).equals(b.get(i))) {
                return Integer.compare(a.get(i), b.get(i));
            }
        }

        return Integer.compare(a.size(), b.size());
    }
}