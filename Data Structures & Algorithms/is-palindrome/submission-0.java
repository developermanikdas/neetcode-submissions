class Solution {
    public boolean isPalindrome(String s) {
        String s2 = "";

        for (int i = 0; i < s.length(); i++) {
            if (Character.isLetterOrDigit(s.charAt(i))) {
                s2 = s2 + s.charAt(i);
            }
        }
        s2 = s2.toLowerCase();
        int s2_len = s2.length();

        for (int i = 0; i < s2_len / 2; i++) {
            boolean matched = s2.charAt(i) != s2.charAt(s2_len - 1 - i);
            if (matched) {
                return false;
            }
        }

        return true;
    }
}
