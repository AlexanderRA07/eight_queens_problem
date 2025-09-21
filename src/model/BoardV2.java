//GPT refined verison of my code 
package model;

public class BoardV2 {
    private final int[][] board;
    private final int size;

    public Board() {
        size = 8;
        board = new int[size][size];
    }

    public Board(Board other) {
        this.size = other.size;
        this.board = new int[size][size];
        for (int i = 0; i < size; i++) {
            System.arraycopy(other.board[i], 0, this.board[i], 0, size);
        }
    }

    public void placeQueen(int r, int c) {
        checkRowCol(r, c);
        board[r][c] = 1;
    }

    public boolean removeQueen(int r, int c) {
        checkRowCol(r, c);
        if (board[r][c] == 1){
            board[r][c] = 0;
            return true;
        }else
            return false
            //System.out.println("Queen is not placed at this location.");
    }

    private void checkRowCol(int r, int c) {
        if (r < 0 || r >= size || c < 0 || c >= size) {
            throw new IllegalArgumentException("Row and column must be between 0 and " + (size - 1));
        }
    }

    // Debug print of board
    public void show() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(hasQueen(i, j) ? "X " : "_ ");
            }
            System.out.println();
        }
    }

    public boolean hasQueen(int r, int c) {
        return board[r][c] == 1;
    }

    public int getSize() {
        return size;
    }

    public int countQueens() {
        int ret = 0;
        for (int i = 0; i < size; i++)
            for (int j = 0; j < size; j++)
                if (hasQueen(i, j))
                    ret++;
        return ret;
    }

    // Counts attacking queens (double-counts each pair)
    public int countAttackingPairs() {
        int ret = 0;
        for (int i = 0; i < size; i++)
            for (int j = 0; j < size; j++)
                if (hasQueen(i, j))
                    ret += checkDup(i, j);
        return ret / 2;
    }

    private int checkDup(int r, int c) {
        int ret = 0;

        for (int i = 0; i < size; i++) {
            if (i != r) ret += board[i][c]; // column
            if (i != c) ret += board[r][i]; // row

            if (i != 0) {
                // down-right
                if (r + i < size && c + i < size) ret += board[r + i][c + i];
                // down-left
                if (r + i < size && c - i >= 0) ret += board[r + i][c - i];
                // up-right
                if (r - i >= 0 && c + i < size) ret += board[r - i][c + i];
                // up-left
                if (r - i >= 0 && c - i >= 0) ret += board[r - i][c - i];
            }
        }

        return ret;
    }
}

