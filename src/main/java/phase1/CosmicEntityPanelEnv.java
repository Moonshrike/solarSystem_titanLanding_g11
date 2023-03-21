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
    CosmicEntity sun;
    Image imgSun;

    public CosmicEntityPanelEnv() {
        try {
            imgSun = ImageIO.read(new File("GitHub/solarSystem_titanLanding_g11/src/main/resources/phase1/suntest.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        sun = new CosmicEntity(0, 0, 100, 100, imgSun);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        this.setBackground(Color.black);
        sun.draw(g);
    }

    public void updateEntityPosition() {
//        int dx = (int) (Math.random() * 5) - 2;
//        int dy = (int) (Math.random() * 5) - 2;
//        sun.move(dx, dy);


    }

}
