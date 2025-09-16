class HeuristicTest {

    void testAttackingPairs() {
        Board b = new Board()
        int h = Heuristic.attackingPairs(b)
        assert h >= 0
    }
}
