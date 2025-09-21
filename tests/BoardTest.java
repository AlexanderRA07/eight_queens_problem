package tests;

import model.BoardV2;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BoardV2Test {

    @Test
    public void testEmptyBoard() {
        BoardV2 b = new BoardV2();
        assertEquals(0, b.countQueens());
        assertEquals(0, b.countAttackingPairs());
    }

    @Test
    public void testPlaceQueen() {
        BoardV2 b = new BoardV2();
        b.placeQueen(0, 0);
        assertTrue(b.hasQueen(0, 0));
        assertEquals(1, b.countQueens());
    }

    @Test
    public void testRemoveQueenSuccess() {
        BoardV2 b = new BoardV2();
        b.placeQueen(0, 0);
        assertTrue(b.removeQueen(0, 0));
        assertFalse(b.hasQueen(0, 0));
        assertEquals(0, b.countQueens());
    }

    @Test
    public void testRemoveQueenFail() {
        BoardV2 b = new BoardV2();
        assertFalse(b.removeQueen(3, 3));
        assertEquals(0, b.countQueens());
    }

    @Test
    public void testOutOfBoundsThrows() {
        BoardV2 b = new BoardV2();
        assertThrows(IllegalArgumentException.class, () -> b.placeQueen(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> b.placeQueen(0, 8));
        assertThrows(IllegalArgumentException.class, () -> b.removeQueen(8, 0));
    }

    @Test
    public void testCopyConstructorDeepCopy() {
        BoardV2 b1 = new BoardV2();
        b1.placeQueen(2, 2);

        BoardV2 b2 = new BoardV2(b1);
        assertTrue(b2.hasQueen(2, 2));

        // Change b2, b1 should not change
        b2.removeQueen(2, 2);
        assertTrue(b1.hasQueen(2, 2));
        assertFalse(b2.hasQueen(2, 2));
    }

    @Test
    public void testAttackingPairsRow() {
        BoardV2 b = new BoardV2();
        b.placeQueen(0, 0);
        b.placeQueen(0, 7);
        assertEquals(1, b.countAttackingPairs()); // row attack
    }

    @Test
    public void testAttackingPairsCol() {
        BoardV2 b = new BoardV2();
        b.placeQueen(0, 0);
        b.placeQueen(7, 0);
        assertEquals(1, b.countAttackingPairs()); // column attack
    }

    @Test
    public void testAttackingPairsDiagonal() {
        BoardV2 b = new BoardV2();
        b.placeQueen(0, 0);
        b.placeQueen(7, 7);
        assertEquals(1, b.countAttackingPairs()); // main diagonal
    }

    @Test
    public void testNonAttackingQueens() {
        BoardV2 b = new BoardV2();
        b.placeQueen(0, 0);
        b.placeQueen(1, 2);
        b.placeQueen(2, 4);
        b.placeQueen(3, 6);

        assertEquals(4, b.countQueens());
        assertEquals(0, b.countAttackingPairs());
    }
}
