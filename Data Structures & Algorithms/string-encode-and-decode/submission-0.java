class Solution {
    public String encode(List<String> strs) {
        StringBuilder myStr = new StringBuilder();

        for (String str : strs) {
            myStr.append("#").append(str.length()).append("#").append(str);
        }
        return myStr.toString();
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();

        for (int i = 0; i < str.length(); i++) {
            int j = i + 1;
            while (str.charAt(j) != '#') {
                j++;
            }

            int num = Integer.parseInt(str.substring(i + 1, j));

            list.add(str.substring(j + 1, j + num + 1));

            i = j + num;
        }

        return list;
    }
}
