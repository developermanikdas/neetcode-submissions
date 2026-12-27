class Solution {
    public boolean isValidSudoku(char[][] board) {
        ArrayList<HashSet<Character>> rowList = new ArrayList<>();
        ArrayList<HashSet<Character>> colList = new ArrayList<>();
        ArrayList<HashSet<Character>> boxList = new ArrayList<>();

        for (int i = 0; i < board.length; i++) {
            rowList.add(new HashSet<>());
            colList.add(new HashSet<>());
            boxList.add(new HashSet<>());
        }

        // checking row wise
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                int box = i / 3 * 3 + j / 3;
                char current = board[i][j];

                if (current == '.') {
                    continue;
                } else {
                    if (!rowList.get(i).add(current) || !colList.get(j).add(current)
                        || !boxList.get(box).add(current)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
