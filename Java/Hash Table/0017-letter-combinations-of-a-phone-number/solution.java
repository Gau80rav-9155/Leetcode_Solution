import java.util.*;

class Solution {
    public List<String> letterCombinations(String digits) {
        if (digits.length() == 0) return new ArrayList<>();

        String[] map = {
            "", "", "abc", "def", "ghi",
            "jkl", "mno", "pqrs", "tuv", "wxyz"
        };

        List<String> ans = new ArrayList<>();
        solve(digits, 0, new StringBuilder(), map, ans);
        return ans;
    }

    void solve(String digits, int index, StringBuilder curr, String[] map, List<String> ans) {
        if (index == digits.length()) {
            ans.add(curr.toString());
            return;
        }

        String letters = map[digits.charAt(index) - '0'];

        for (char c : letters.toCharArray()) {
            curr.append(c);
            solve(digits, index + 1, curr, map, ans);
            curr.deleteCharAt(curr.length() - 1);
        }
    }
}