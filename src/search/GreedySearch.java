class GreedySearch {

    // Perform greedy search to minimize attacking pairs
    Board solve(Board initialBoard) {
        Board current = initialBoard
        while (!current.isGoalState()) {
            // Find the best move that reduces attacking pairs
            Board next = bestNeighbor(current)
            if (next == current) 
                break  // Local minimum
            current = next
        }
        return current
    }

    // Returns the board with minimal heuristic after one move
    Board bestNeighbor(Board board)
}
