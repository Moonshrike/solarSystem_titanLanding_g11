package GitHub.solarSystem_titanLanding_g11.src.main.java.phase1;

import javax.swing.*;
import java.awt.*;

public class CosmicEnvironment extends JPanel { // the game will be implemented here
    final static int FRAME_WIDTH = 1200;
    final static int FRAME_HEIGHT = 800;
//    private CosmicEntity Sun = new CosmicEntity(0, 0, 100, 100, "src/main/resources/phase1/suntest.png");
    public static void main(String[] args) {

        CosmicEnvironment game = new CosmicEnvironment();
        game.mainFrame();

    }

    public CosmicEnvironment(){ // for now its empty
        this.setPreferredSize(new Dimension(FRAME_WIDTH, FRAME_HEIGHT));
        this.setBackground(Color.black);

    }

    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        super.paintComponent(g2);
//        g2.setStroke(new BasicStroke(8.0f));
//        g2.setColor(Color.black);
//        Sun.draw(g2, this);

    }

    public void mainFrame(){
        JFrame frame = new JFrame("Entity Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);

        CosmicEntityPanelEnv panel = new CosmicEntityPanelEnv();
        frame.add(panel);
        frame.setVisible(true);

        while (true) {
            panel.repaint(); // Redraw the panel

            // Move the entity
            panel.updateEntityPosition();

            try {
                Thread.sleep(50); // Pause for 50 milliseconds
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }


    }

}