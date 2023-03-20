package GitHub.solarSystem_titanLanding_g11.src.main.java.phase1;

import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class PrematureSystem extends JPanel {

    // Define the distances and sizes of the planets relative to the sun
    private static final int[] PLANET_DISTANCES = {0, 58, 108, 150, 228, 778, 1427, 2871, 4497};
    private static final int[] PLANET_RADII = {20, 2, 5, 5, 3, 30, 28, 13, 12};
    private static final Color[] PLANET_COLORS = {Color.yellow, Color.orange, Color.blue, Color.green, Color.red, Color.cyan, Color.magenta, Color.gray, Color.pink};

    // Define the positions of the planets in their orbits
    private static double[] planetAngles = {0, 0, 0, 0, 0, 0, 0, 0, 0};

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw the sun
        g.setColor(Color.yellow);
        g.fillOval(400, 300, 50, 50);

        // Draw the planets
        for (int i = 1; i < PLANET_DISTANCES.length; i++) {
            double x = PLANET_DISTANCES[i] * Math.cos(Math.toRadians(planetAngles[i])) + 400;
            double y = PLANET_DISTANCES[i] * Math.sin(Math.toRadians(planetAngles[i])) + 300;
            g.setColor(PLANET_COLORS[i]);
            g.fillOval((int) x, (int) y, PLANET_RADII[i] * 2, PLANET_RADII[i] * 2);
            planetAngles[i] += (i + 1) * 0.01; // Update the angle of the planet in its orbit
        }

        // Repaint the panel to update the positions of the planets
        repaint();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Solar System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new PrematureSystem());
        frame.setSize(800, 600);
        frame.setVisible(true);
    }
}