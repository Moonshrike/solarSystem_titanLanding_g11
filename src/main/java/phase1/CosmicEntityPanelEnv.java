package GitHub.solarSystem_titanLanding_g11.src.main.java.phase1;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

/**
 * The class CosmicEntityPanelEnv is created to store celestial objects and manipulate them
 */
public class CosmicEntityPanelEnv extends JPanel {
    final static double G = 6.6743e-11;
    CosmicEntity sun;
    CosmicEntity earth;
    Image imgSun;
    Image imgEarth;

    public CosmicEntityPanelEnv() {
        try {
            imgSun = ImageIO.read(new File("GitHub/solarSystem_titanLanding_g11/src/main/resources/phase1/suntest.png"));
            imgEarth = ImageIO.read(new File("GitHub/solarSystem_titanLanding_g11/src/main/resources/phase1/earth.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        sun = new CosmicEntity(0, 0, 0, 0,50,100, imgSun);
        earth = new CosmicEntity(-200, 200, 1400, 1000, 10, 10, imgEarth);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        this.setBackground(Color.black);
        sun.draw(g);
        earth.draw(g);
    }

    public void updateEntityPosition() {
//        int dx = (int) (Math.random() * 5) - 2;
//        int dy = (int) (Math.random() * 5) - 2;
        earth.move(sun);


    }

}
