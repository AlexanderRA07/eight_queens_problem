public class Board{
private final int[][] board;
private final int size;

public Board() {
size = 8;
board = new int[size][size];
//for(int i = 0; i < size; i++){
//for(int j = 0; j < size; j++){
//board[i][j] = 0;
//}}
}

public Board(Board other){
this.size = other.size;
this.board = new int[size][size];
for(int i = 0; i < size; i++){
System.arraycopy(other.board[i], 0, this.board[i], 0, size);
}
}

public void placeQueen(int r, int c){
checkRowCol(r, c);
board[r][c] = 1;
}

public void removeQueen(int r, int c){
checkRowCol(r, c);
if(board[r][c] == 1)
board[r][c] = 0;
else{
System.out.println("Queen is not placed at this location.");
}
}

private void checkRowCol(int r, int c) {
    if (r < 0 || r >= size || c < 0 || c >= size) {
        throw new IllegalArgumentException("Row and column must be between 0 and " + (size-1));
    }
}


}

