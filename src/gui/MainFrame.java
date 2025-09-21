package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MainFrame extends JFrame {
    private final ChessBoardPanel boardPanel = new ChessBoardPanel();
    private final JButton stepButton = new JButton("Step");
    private final JButton autoRunButton = new JButton("Auto Run");
    private final JButton pauseButton = new JButton("Pause/Resume");
    private final JButton resetButton = new JButton("Reset");
    private final JSlider speedSlider = new JSlider(100, 1000, 500);
    private final JComboBox<String> algoSelector = new JComboBox<>(new String[]{"Greedy Search", "A* Search"});

    private Timer autoTimer;
    private boolean autoRunning = false;

    // Dummy state for illustration
    private int currentRow = 0;
    private int currentCol = 0;
    private boolean highlightPhase = true;
    private int statesTried = 0;
    private int queensPlaced = 0;

    public MainFrame() {
        super("8 Queens Visualizer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(boardPanel, BorderLayout.CENTER);

        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new FlowLayout());
        controlPanel.add(stepButton);
        controlPanel.add(autoRunButton);
        controlPanel.add(pauseButton);
        controlPanel.add(resetButton);
        controlPanel.add(new JLabel("Speed:"));
        controlPanel.add(speedSlider);
        controlPanel.add(new JLabel("Algorithm:"));
        controlPanel.add(algoSelector);

        add(controlPanel, BorderLayout.SOUTH);

        // Timer for auto run
        autoTimer = new Timer(speedSlider.getValue(), this::doStep);

        // Slider listener adjusts timer delay
        speedSlider.addChangeListener(e -> autoTimer.setDelay(speedSlider.getValue()));

        // Button actions
        stepButton.addActionListener(this::doStep);
        autoRunButton.addActionListener(e -> startAutoRun());
        pauseButton.addActionListener(e -> togglePause());
        resetButton.addActionListener(e -> resetBoard());

        pack();
        setVisible(true);
    }

    /** Perform one visual step (highlight → confirm/reject) */
    private void doStep(ActionEvent e) {
        if (highlightPhase) {
            // Highlight current cell
            boardPanel.setHighlight(currentRow, currentCol);
            highlightPhase = false;
        } else {
            // Clear highlight and decide whether to place queen
            boardPanel.clearHighlight();

            // Dummy placement logic: place queen if row == col
            if (currentRow == currentCol) {
                boardPanel.addQueen(currentRow, currentCol);
                statesTried++;
                queensPlaced++;

                // If a full solution is reached
                if (queensPlaced == 8) {
                    stopAutoRun();
                    JOptionPane.showMessageDialog(
                            this,
                            "Solution found!\nBoard states tried: " + statesTried,
                            "8 Queens",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                }
            }

            // Advance to next cell
            currentCol++;
            if (currentCol >= 8) {
                currentCol = 0;
                currentRow++;
            }
            highlightPhase = true;

            if (currentRow >= 8) {
                stopAutoRun();
            }
        }
    }

    /** Start auto running */
    private void startAutoRun() {
        autoRunning = true;
        autoTimer.start();
    }

    /** Toggle pause/resume */
    private void togglePause() {
        if (autoRunning) {
            if (autoTimer.isRunning()) {
                autoTimer.stop();
            } else {
                autoTimer.start();
            }
        }
    }

    /** Stop auto run */
    private void stopAutoRun() {
        autoRunning = false;
        autoTimer.stop();
    }

    /** Reset board and algorithm state */
    private void resetBoard() {
        stopAutoRun();
        boardPanel.resetBoard();
        currentRow = 0;
        currentCol = 0;
        highlightPhase = true;
        statesTried = 0;
        queensPlaced = 0;

        // Pick algorithm from selector
        String algo = (String) algoSelector.getSelectedItem();
        System.out.println("Resetting board with algorithm: " + algo);

        // TODO: Replace with actual algorithm initialization
        // e.g., currentStepper = new GreedySearch(board) or new AStarSearch(board)
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}
