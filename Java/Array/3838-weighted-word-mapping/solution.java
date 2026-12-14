class Solution {
    public String mapWordWeights(String[] words, int[] weights) {
        StringBuilder ans = new StringBuilder();

        for (String word : words) {
            int total = 0;

            for (char ch : word.toCharArray()) {
                total += weights[ch - 'a'];
            }

            int rem = total % 26;
            ans.append((char) ('z' - rem));
        }

        return ans.toString();
    }
}