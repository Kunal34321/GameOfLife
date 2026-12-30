
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import javax.swing.*;

public class GameBoard extends JPanel {

    private final int rows = 40;
    private final int cols = 40;
    private final int cellSize = 15;

    private boolean[][] cells = new boolean[rows][cols];

    private Timer timer;
    private int generation = 0;

    public GameBoard() {

        setPreferredSize(new Dimension(
            cols * cellSize,
            rows * cellSize
        ));

        setBackground(Color.BLACK);

        // Simulation timer
        timer = new Timer(200, e -> advanceGeneration());

        // Mouse interaction
        addMouseListener(new MouseAdapter() {

            @Override
            public void mousePressed(MouseEvent e) {

                int col = e.getX() / cellSize;
                int row = e.getY() / cellSize;

                if (row < rows && col < cols) {

                    cells[row][col] = !cells[row][col];

                    repaint();
                }
            }
        });
        

        // Space bar shortcut
        setFocusable(true);

        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
            .put(KeyStroke.getKeyStroke("SPACE"), "nextGeneration");

        getActionMap().put("nextGeneration", new AbstractAction() {

            @Override
            public void actionPerformed(ActionEvent e) {
                step();
            }
        });
    }

    // Advance one generation
    public void advanceGeneration() {

        cells = GameEngine.nextGeneration(cells);

        generation++;

        repaint();
    }

    // Start simulation
    public void startSimulation() {
        timer.start();
    }

    // Pause simulation
    public void pauseSimulation() {
        timer.stop();
    }

    // Advance one step
    public void step() {
        if (!timer.isRunning()) {
            advanceGeneration();
        }
    }

    // Clear board
    public void clearBoard() {

        timer.stop();

        cells = new boolean[rows][cols];

        generation = 0;

        repaint();
    }
    public void setSimulationSpeed(int speed) {

    // Lower delay means faster simulation
    int delay = 1050 - (speed * 50);

    timer.setDelay(delay);
}

    // Generate random cells
    public void randomizeBoard() {

        timer.stop();

        Random random = new Random();

        for (int row = 0; row < rows; row++) {

            for (int col = 0; col < cols; col++) {

                cells[row][col] = random.nextDouble() < 0.3;
            }
        }

        generation = 0;

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        for (int row = 0; row < rows; row++) {

            for (int col = 0; col < cols; col++) {

                if (cells[row][col]) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(Color.BLACK);
                }

                g.fillRect(
                    col * cellSize,
                    row * cellSize,
                    cellSize,
                    cellSize
                );

                g.setColor(Color.GRAY);

                g.drawRect(
                    col * cellSize,
                    row * cellSize,
                    cellSize,
                    cellSize
                );
            }
        }
    }

    public int getGeneration() {
        return generation;
    }
}

