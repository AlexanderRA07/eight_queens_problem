class BoardTest {

    void testCountAttackingPairs() {
        Board b = new Board()
        assert b.countAttackingPairs() >= 0
    }

    void testMoveQueen() {
        Board b = new Board()
        b.moveQueen(0, 3)
        assert b.queens.get(0).row == 3
    }
}
