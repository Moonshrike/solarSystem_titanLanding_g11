package Main;

import SpaceObjects.CollisionBody;
import SpaceObjects.Planet;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class LandingPhase {

    private static final int FRAME_WIDTH = 1280;
    private static final int FRAME_HEIGHT = 720;

    private LandingPanel landingPanel;

    public static ArrayList<CollisionBody> planetsList;


    public void createFrame() {
        JFrame frame = new JFrame("Secondary Simulation");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);

        // Create the landing panel
        landingPanel = new LandingPanel();
        frame.getContentPane().add(landingPanel);

        frame.setVisible(true);
    }

    public void startSimulation() {
        createFrame();

        // Start the secondary simulation loop
        while (true) {
            // Update the secondary simulation logic
            // ...

            // Repaint the landing panel
            landingPanel.repaint();

            // Delay the simulation for a desired interval (e.g., using Thread.sleep())
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // Check the condition for the secondary simulation to continue
            // ...
        }
    }

    private class LandingPanel extends JPanel {
        private BufferedImage saturnImage;
        private BufferedImage titanImage;

        public LandingPanel() {
            try {
                // Load the images for Saturn and Titan
                saturnImage = ImageIO.read(new File("src/main/resources/Saturn.png"));
                titanImage = ImageIO.read(new File("src/main/resources/Titan.png"));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            this.setBackground(Color.BLACK);

            Graphics2D g2d = (Graphics2D) g;

            // Set rendering hints for smooth graphics (optional)
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);

            // Draw Saturn
            double saturnX = 100.0;
            double saturnY = 100.0;
            double saturnScale = 2.0;
            double saturnWidth = saturnImage.getWidth() * saturnScale;
            double saturnHeight = saturnImage.getHeight() * saturnScale;
            g2d.translate(saturnX, saturnY);
            g2d.drawImage(saturnImage, 0, 0, (int) saturnWidth, (int) saturnHeight, null);
            g2d.translate(-saturnX, -saturnY);

            // Draw Titan
            double titanX = 400.0;
            double titanY = 400.0;
            double titanScale = 0.5;
            double titanWidth = titanImage.getWidth() * titanScale;
            double titanHeight = titanImage.getHeight() * titanScale;
            g2d.translate(titanX, titanY);
            g2d.drawImage(titanImage, 0, 0, (int) titanWidth, (int) titanHeight, null);
            g2d.translate(-titanX, -titanY);
        }
    }

}