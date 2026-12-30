
import java.awt.*;
import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Conway's Game of Life");

            GameBoard board = new GameBoard();

            // Main control panel
            JPanel controls = new JPanel();
            controls.setLayout(new GridLayout(2, 1, 5, 5));

            // Buttons
            JButton start = new JButton("Start");
            JButton pause = new JButton("Pause");
            JButton step = new JButton("Step");
            JButton clear = new JButton("Clear");
            JButton random = new JButton("Randomize");

            // Generation counter
            JLabel generationLabel =
                new JLabel("Generation: 0");

            // Speed slider
            JLabel speedLabel = new JLabel("Speed: 10");

            JSlider speedSlider = new JSlider(1, 20, 10);

            speedSlider.setMajorTickSpacing(5);
            speedSlider.setMinorTickSpacing(1);
            speedSlider.setPaintTicks(true);
            speedSlider.setPaintLabels(true);

            // Button actions
            start.addActionListener(e ->
                board.startSimulation()
            );

            pause.addActionListener(e ->
                board.pauseSimulation()
            );

            step.addActionListener(e -> {
                board.step();
                generationLabel.setText(
                    "Generation: " + board.getGeneration()
                );
            });

            clear.addActionListener(e -> {
                board.clearBoard();
                generationLabel.setText("Generation: 0");
            });

            random.addActionListener(e -> {
                board.randomizeBoard();
                generationLabel.setText("Generation: 0");
            });

            // Speed control
            speedSlider.addChangeListener(e -> {

                int speed = speedSlider.getValue();

                board.setSimulationSpeed(speed);

                speedLabel.setText("Speed: " + speed);
            });

            // First control row
            JPanel buttonPanel = new JPanel();

            buttonPanel.add(start);
            buttonPanel.add(pause);
            buttonPanel.add(step);
            buttonPanel.add(clear);
            buttonPanel.add(random);
            buttonPanel.add(generationLabel);

            // Second control row
            JPanel speedPanel = new JPanel();

            speedPanel.add(speedLabel);
            speedPanel.add(speedSlider);

            controls.add(buttonPanel);
            controls.add(speedPanel);

            // Generation counter updater
            Timer labelTimer = new Timer(100, e -> {

                generationLabel.setText(
                    "Generation: " + board.getGeneration()
                );

            });

            labelTimer.start();

            // Window setup
            frame.setLayout(new BorderLayout());

            frame.add(board, BorderLayout.CENTER);
            frame.add(controls, BorderLayout.SOUTH);

            frame.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
            );

            frame.pack();

            frame.setLocationRelativeTo(null);

            frame.setResizable(false);

            frame.setVisible(true);

        });
    }
}
