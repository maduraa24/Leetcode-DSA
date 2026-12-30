class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<String> createdhashset = new HashSet<>();

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char num = board[i][j];

                //if we cant add the number to the hashset, it seems it is a duplicate
                if (num != '.') 
                //add the value to the hashset only if its a number, if the cell is empty, move to the next value
                { 
                    if (!createdhashset.add(num + " at row " + i) ||
                        !createdhashset.add(num + " at col " + j) ||
                        !createdhashset.add(num + " at box " + i / 3 + "-" + j / 3)) {
                        return false;
                    }
                    //so for every single value it gives as 
                    //5 at row 0
                    //5 at col 0
                    //5 at box 0-0

                }
            }
        }
        return true;
    }
}

// The ! does not stop add() from running. Java runs createdhashSet.add(...) first, then ! flips the true or false it returns.

// - New label: add() adds it and returns true; !true is false.
// - Duplicate label: add() doesn’t add it and returns false; !false is true.

// So !createdhashSet.add(...) means “the add failed because this label was already there.”