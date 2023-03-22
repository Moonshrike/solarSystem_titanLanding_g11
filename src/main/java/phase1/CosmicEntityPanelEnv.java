//package GitHub.solarSystem_titanLanding_g11.src.main.java.phase1;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

/**
 * The class CosmicEntityPanelEnv is created to store celestial objects and manipulate them
 */
public class CosmicEntityPanelEnv extends JPanel {
    final static double G = 6.6743e-20;
    CosmicEntity sun;
    CosmicEntity earth;
    Image imgSun;
    Image imgEarth;

    public CosmicEntityPanelEnv() {
        try {
            imgSun = ImageIO.read(new File("/Users/mariamasternak/Documents/GitHub/solarSystem_titanLanding_g11/src/main/resources/phase1/suntest.png"));
            imgEarth = ImageIO.read(new File("/Users/mariamasternak/Documents/GitHub/solarSystem_titanLanding_g11/src/main/resources/phase1/earth.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        sun = new CosmicEntity(0, 0, 0, 0,50,1.99e+30, imgSun);
        earth = new CosmicEntity(-1.48e+08, -2.78e+07, 5.05e+00, -2.94e+01, 10, 5.97e+24, imgEarth);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        this.setBackground(Color.black);
        sun.draw(g);
        earth.draw(g);
    }

    public void updateEntityPosition() {

        earth.move(sun);

    }

}
