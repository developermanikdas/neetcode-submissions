class Solution {
    public static String sortString(String word) {
        // 1. Convert String to char[]
        char[] charArray = word.toCharArray();

        // 2. Sort char[]
        Arrays.sort(charArray);

        // 3. Convert char[] back to String
        String newWord = new String(charArray);

        // 4. Return sorted String
        return newWord;
    }

    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            String word = sortString(s);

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
