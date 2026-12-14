class Solution {
    public List<String> braceExpansionII(String expression) {
        Set<String> result = parse(expression, 0, expression.length()).set;
        return new ArrayList<>(result);
    }

    static class Node {
        Set<String> set;
        int index;

        Node(Set<String> set, int index) {
            this.set = set;
            this.index = index;
        }
    }

    private Node parse(String s, int i, int n) {
        Set<String> res = new TreeSet<>();
        Set<String> current = new TreeSet<>();
        current.add("");

        while (i < n && s.charAt(i) != '}') {
            char c = s.charAt(i);

            if (c == ',') {
                res.addAll(current);
                current = new TreeSet<>();
                current.add("");
                i++;
            } else if (c == '{') {
                Node node = parse(s, i + 1, n);
                current = multiply(current, node.set);
                i = node.index + 1;
            } else {
                Set<String> part = new TreeSet<>();
                part.add(String.valueOf(c));
                current = multiply(current, part);
                i++;
            }
        }

        res.addAll(current);
        return new Node(res, i);
    }

    private Set<String> multiply(Set<String> a, Set<String> b) {
        Set<String> res = new TreeSet<>();

        for (String x : a) {
            for (String y : b) {
                res.add(x + y);
            }
        }

        return res;
    }
}