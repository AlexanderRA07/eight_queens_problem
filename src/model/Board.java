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

public int getSize(){ return this.size; }

public boolean queenAt(int a, int b){
    boolean ret = false;

    if(board[a][b] == 1){
        ret = true;
    }

    return ret;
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

public int checkConflicts(int r, int c) {
    int count = 0;
    int left, right, head, under;

    for(int i = 0; i < size; i++){
        if(r != i){
            if(queenAt(i,c)){
                count++;
            }
        }
        
    }

    for(int j = 0; j < size; j++){
        if(queenAt(r,j)){
                count++;
            }
    }

    for(int i = 0; i < size; i++){
        left = r - i;
        right = r + i;

        for(int j = 0; j < size; j++){
            head = c + j;
            under = c - j;
            
            if(left >= 0 && left < size && head >= 0 && head < size){
                if(queenAt(left, head)){
                    count++;
                }
            }
            if(left >= 0 && left < size && under >= 0 && under < size){
                if(queenAt(left, under)){
                    count++;
                }
            }
            if(right >= 0 && right < size && head >= 0 && head < size){
                if(queenAt(right, head)){
                    count++;
                }
            }
            if(right >= 0 && right < size && under >= 0 && under < size){
                if(queenAt(right, under)){
                    count++;
                }
            }
        }
    }

    return count;
}

}

