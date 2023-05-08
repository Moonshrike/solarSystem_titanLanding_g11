package main.java.phase1;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class CE2 extends JPanel { // the game will be implemented here
    final static int FRAME_WIDTH = 1200;
    final static int FRAME_HEIGHT = 800;

    public static void main(String[] args) {

        CE2 game = new CE2();
        game.mainFrame();
    }

    public CE2() { // for now its empty
        this.setPreferredSize(new Dimension(FRAME_WIDTH, FRAME_HEIGHT));
        this.setBackground(Color.black);
    }

    public void mainFrame() {
        JFrame frame = new JFrame("Entity Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);
        // input pannel
        JPanel inputPanel = new JPanel();
        inputPanel.setBackground(Color.black);
        // че за хуйня
        JLabel xLabel = new JLabel("Enter X coordinate: ");
        xLabel.setForeground(Color.white);
        JLabel yLabel = new JLabel("Enter Y coordinate: ");
        yLabel.setForeground(Color.white);
        JLabel zLabel = new JLabel("Enter Z coordinate: ");
        zLabel.setForeground(Color.white);

        JTextField xField = new JTextField(10);
        JTextField zField = new JTextField(10);
        JTextField yField = new JTextField(10);

        inputPanel.add(xLabel);
        inputPanel.add(xField);
        inputPanel.add(yLabel);
        inputPanel.add(yField);
        inputPanel.add(zLabel);
        inputPanel.add(zField);
        frame.add(inputPanel, BorderLayout.NORTH);

        // JButton

        CosmicEntityPanelEnv panel = new CosmicEntityPanelEnv();
        frame.add(panel);

        JButton startButton = new JButton("START");

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                gameLoop(panel);
            }
        });

        inputPanel.add(startButton);
        frame.setVisible(true);
        // gameLoop(panel);
    }

    public void gameLoop(CosmicEntityPanelEnv panel) {
        for (int index = 0; index < 365; index++) {

            panel.repaint(); // Redraw the panel

            // Move the entity
            panel.updateEntityPosition();

            if (index % 31 == 0) {
                System.out.println("It is the " + index + "day");
                System.out.println(Arrays.toString(panel.getPositionsOfThePlanets()));
            }

            try {
                Thread.sleep(10); // Pause for 50 milliseconds
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
