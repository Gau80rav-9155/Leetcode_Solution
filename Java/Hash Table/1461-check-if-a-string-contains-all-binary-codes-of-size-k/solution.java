class Solution {
    public boolean hasAllCodes(String s, int k) {
        int needed = 1 << k; 
        HashSet<String> set = new HashSet<>();

        for (int i = 0; i + k <= s.length(); i++) {
            set.add(s.substring(i, i + k));
            
            if (set.size() == needed) {
                return true;
            }
        }
        return false;
    }
}