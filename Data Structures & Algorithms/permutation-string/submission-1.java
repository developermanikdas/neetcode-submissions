class Solution {
    public boolean checkInclusion(String s1, String s2) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (int i = 0; i <= s2.length() - s1.length(); i++) {
            HashMap<Character, Integer> current_map = new HashMap<>();

            for (int j = i; j < i + s1.length(); j++) {
                char ch = s2.charAt(j);
                current_map.put(ch, current_map.getOrDefault(ch, 0) + 1);
            }

            if (map.equals(current_map)) {
                return true;
            }
        }

        return false;
    }
}
