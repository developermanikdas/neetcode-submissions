class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max_len = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            HashSet<Character> set = new HashSet<>();
            set.add(s.charAt(i));

            for (int j = i + 1; j < n; j++) {
                if (set.contains(s.charAt(j))) {
                    break;
                } else {
                    set.add(s.charAt(j));
                }
            }

            max_len = Math.max(max_len, set.size());
        }

        return max_len;
    }
}
