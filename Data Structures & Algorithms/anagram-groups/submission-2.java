class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            int[] count = new int[26];

            for (char ch : s.toCharArray()) {
                count[ch - 'a']++;
            }

            String word = Arrays.toString(count);

            // if sorted string exits, push the original string to the values
            if (map.containsKey(word)) {
                map.get(word).add(s);
                // if not exist, add the string
            } else {
                map.put(word, new ArrayList<>());
                map.get(word).add(s);
            }
        }

        return new ArrayList<>(map.values());
    }
}
