package GitHub.solarSystem_titanLanding_g11.src.main.java.phase1;

import javax.swing.*;
import java.awt.*;

public class CosmicEnvironment extends JPanel { // the game will be implemented here
    final static int FRAME_WIDTH = 1200;
    final static int FRAME_HEIGHT = 800;
    public static void main(String[] args) {

        JFrame frame = new JFrame();


        frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);
        frame.setTitle("CE_G11");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
//        System.out.println(frame.getBounds().getSize());



        CosmicEntity planet = new CosmicEntity(300, 0, 0, 0, 8, "src/main/resources/phase1/sun.png");
        frame.add(planet);

        frame.setVisible(true);

    }

    public void paint(Graphics g) {

        Toolkit t=Toolkit.getDefaultToolkit();
        Image i=t.getImage("p3.gif");
        g.drawImage(i, 120,100,this);

    }

}