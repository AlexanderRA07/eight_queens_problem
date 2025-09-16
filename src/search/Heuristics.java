//the hueristic function(s)

public class Heuristics {
    static int attackingPairs(Board board){
        int ret = 0;

        for(int i = 0; i < board.getSize(); i++){
            for(int j = 0; j < board.getSize(); j++){
                if(board.queenAt(i,j)){
                    ret = board.checkConflicts(i,j);
                }
            }
        }

        return ret;
    }
}