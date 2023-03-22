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
    Planet sun;
    Planet earth;
    Planet mercury;
    Image imgSun;
    Image imgEarth;
    Image imgMercury;

    public CosmicEntityPanelEnv() {
        try {
            imgSun = ImageIO.read(new File("/Users/mariamasternak/Documents/GitHub/solarSystem_titanLanding_g11/src/main/resources/phase1/suntest.png"));
            imgEarth = ImageIO.read(new File("/Users/mariamasternak/Documents/GitHub/solarSystem_titanLanding_g11/src/main/resources/phase1/earth.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        sun = new Planet(new double[]{0,0,0},new double[] {0,0,0},1.99e30,50, imgSun);
        earth = new Planet(new double[]{-1.48e08,-2.78e07,3.37e04},new double[] {5.05e00, -2.94e01, 1.71e-03}, 5.05e+00, 10,  imgEarth);
        mercury = new Planet(new double[]{7.83E+06,4.49E+07,2.87E+06},new double[] {-5.75E+01, 1.15E+01, 6.22E+00},13.30E+23,2440,5, imgMercury);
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
