class Solution {
    public boolean isValidSudoku(char[][] board) {
        ArrayList<HashSet<Character>> rowList = new ArrayList<>();

        // init the 9 row hashSet
        for (int i = 0; i < board.length; i++) {
            rowList.add(new HashSet<>());
        }
        // checking row wise
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char current = board[i][j];

                if (current == '.') {
                    continue;
                } else {
                    if (!rowList.get(i).add(current)) {
                        return false;
                    }
                }
            }
        }

        ArrayList<HashSet<Character>> colList = new ArrayList<>();

        // init the 9 col hashSet
        for (int i = 0; i < board.length; i++) {
            colList.add(new HashSet<>());
        }
        // checking col wise
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char current = board[j][i];
                if (current == '.') {
                    continue;
                } else {
                    if (!colList.get(i).add(current)) {
                        return false;
                    }
                }
            }
        }

        ArrayList<HashSet<Character>> boxList = new ArrayList<>();

        // init the 9 box hashSet
        for (int i = 0; i < board.length; i++) {
            boxList.add(new HashSet<>());
        }
        // checking box wise
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char current = board[i][j];
                // int box = j / 3 * 3 + i / 3;
                int box = i / 3 * 3 + j / 3;
                if (current == '.') {
                    continue;
                } else {
                    if (!boxList.get(box).add(current)) {
                        return false;
                    }
                }
            }
        }

        return true;
    }
}
