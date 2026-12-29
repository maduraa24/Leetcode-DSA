class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<String> seen = new HashSet<>();

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char num = board[i][j];

                //if we cant add the number to the hashset, it seems it is a duplicate
                if (num != '.') 
                //add the value to the hashset only if its a number, if the cell is empty, move to the next value
                { 
                    if (!seen.add(num + " at row " + i) ||
                        !seen.add(num + " at col " + j) ||
                        !seen.add(num + " at box " + i / 3 + "-" + j / 3)) {
                        return false;
                    }
                }
            }
        }

        return true;
    }
}