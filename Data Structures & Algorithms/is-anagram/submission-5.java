class Solution {
    public boolean isAnagram(String s, String t) {
        int n = s.length();

        if (n != t.length()) {
            return false;
        }

        int[] freq = new int[26];

        for (int i = 0; i < n; i++) {
            int index = s.charAt(i) - 'a';
            freq[index]++;
        }

        for (int i = 0; i < n; i++) {
            int index = t.charAt(i) - 'a';
            freq[index]--;
        }

        for (int num : freq) {
            if (num != 0) {
                return false;
            }
        }

        return true;
    }
}
