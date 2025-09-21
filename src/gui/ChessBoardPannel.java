package gui;

import javax.swing.*;
import java.awt.*;
import java.util.HashSet;
import java.util.Set;

/**
 * A JPanel that displays an 8x8 chessboard with queens and highlights.
 */
public class ChessBoardPanel extends JPanel {
    private final int size = 8;
    private final Set<Point> queens = new HashSet<>();
    private Point highlightCell = null;

    public ChessBoardPanel() {
        setPreferredSize(new Dimension(400, 400));
    }

    /** Clear all queens and highlights */
    public void resetBoard() {
        queens.clear();
        highlightCell = null;
        repaint();
    }

    /** Add a queen at row, col */
    public void addQueen(int row, int col) {
        queens.add(new Point(col, row));
        repaint();
    }

    /** Remove a queen (for backtracking) */
    public void removeQueen(int row, int col) {
        queens.remove(new Point(col, row));
        repaint();
    }

    /** Highlight a candidate square */
    public void setHighlight(int row, int col) {
        highlightCell = new Point(col, row);
        repaint();
    }

    /** Clear the highlight */
    public void clearHighlight() {
        highlightCell = null;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int cellSize = getWidth() / size;

        // Draw checkerboard
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if ((row + col) % 2 == 0) {
                    g.setColor(Color.WHITE);
                } else {
                    g.setColor(Color.GRAY);
                }
                g.fillRect(col * cellSize, row * cellSize, cellSize, cellSize);

                // Highlight cell
                if (highlightCell != null && highlightCell.x == col && highlightCell.y == row) {
                    g.setColor(new Color(255, 255, 0, 128)); // transparent yellow
                    g.fillRect(col * cellSize, row * cellSize, cellSize, cellSize);
                }
            }
        }

        // Draw queens
        g.setColor(Color.BLACK);
        for (Point p : queens) {
            int x = p.x * cellSize;
            int y = p.y * cellSize;
            g.fillOval(x + cellSize / 4, y + cellSize / 4, cellSize / 2, cellSize / 2);
        }
    }
}
