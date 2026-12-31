class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }

        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        HashMap<Character, Integer> current_map = new HashMap<>();

        for (int i = 0; i < s1.length(); i++) {
            char ch = s2.charAt(i);
            current_map.put(ch, current_map.getOrDefault(ch, 0) + 1);
        }

        for (int i = 0; i < s2.length() - s1.length(); i++) {
            if (map.equals(current_map)) {
                return true;
            }

            char prev = s2.charAt(i);
            char add = s2.charAt(i + s1.length());

            if (current_map.get(prev) == 1) {
                current_map.remove(prev);
            } else {
                current_map.put(prev, current_map.get(prev) - 1);
            }

            current_map.put(add, current_map.getOrDefault(add, 0) + 1);
        }

        return map.equals(current_map);
    }
}
