package GitHub.solarSystem_titanLanding_g11.src.main.java.phase1;

import javax.swing.*;

public class CosmicEnvironment extends JFrame { // the game will be implemented here
    public static void main(String[] args) {
        JFrame frame = new JFrame();

        final int FRAME_WIDTH = 1920;
        final int FRAME_HEIGHT = 1080;
        frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);
        frame.setTitle("CE_G11");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setVisible(true);

    }
}
