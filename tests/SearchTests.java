class SearchTest {

    void testGreedySearch() {
        Board b = new Board()
        Board solution = new GreedySearch().solve(b)
        assert solution.isGoalState()
    }

    void testAStarSearch() {
        Board b = new Board()
        Board solution = new AStarSearch().solve(b)
        assert solution.isGoalState()
    }
}
