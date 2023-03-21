package GitHub.solarSystem_titanLanding_g11.src.main.java.phase1;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;


public class CosmicEntity extends JComponent { // Any Entity

    final static double G = 6.6743 * Math.pow(10, -20);
    private long mass;
    private int radius;

    private long posX;
    private long posY;
    private long posZ;
    private long vel1;
    private long vel2;
    private long vel3;
    private int pos;
    private String urlPathToImage;
    public CosmicEntity(long m, long x, long y, long z, int r){
        mass = m;
        radius = r;
        posX = CosmicEnvironment.FRAME_WIDTH/2 + x;
        posY = CosmicEnvironment.FRAME_HEIGHT/2 + y;
        posZ = z;
    }
    /**
     *  Gets mass
     *
     * @return  mass
     */
    public long getMass() { return mass; }
    /**
     *  Sets mass
     *
     * @param  mass
     */
    public void setMass(int mass) {
        this.mass = mass;
    }

    /**
     *  Sets position with 3 coordinated
     *
     * @param  posX position on the X (x1) axis
     * @param  posY position on the Y (x2) axis
     * @param  posY position on the Z (x3) axis
     */

    public void setPosXYZ(int posX, int posZ, int posY) {
        this.posX = posX;
        this.posY = posY;
        this.posZ = posZ;
    }
    /**
     *  Sets velocity vector in 3 dimensions
     *
     * @param  vel1 position on the X (x1) axis
     * @param  vel2 position on the Y (x2) axis
     * @param  vel3 position on the Z (x3) axis
     */
    public void setVel(long vel1, long vel2, long vel3) {
        this.vel1 = vel1;
        this.vel2 = vel2;
        this.vel3 = vel3;
    }

    public long getPosX() {
        return posX;
    }

    public long getPosY() {
        return posY;
    }

    public int getRadius() {
        return radius;
    }

    public void paintComponent (Graphics g){
        Graphics2D g2 = (Graphics2D) g;
        g2.setStroke(new BasicStroke(4.0f));
        g2.setColor(Color.green);

        PlanetCreator planet = new PlanetCreator(this.posX, this.posY, this.radius, Color.red);

        planet.draw(g2);
//
//        Rectangle box = new Rectangle(100, 130, 20, 30);
//
//        g2.draw(box);

    }
    static class PlanetCreator {

        public PlanetCreator(long x, long y, int r, Color color) {
            posX = x;
            posY = y;
            radius = r;

            ringColor = color;
        }

        public void draw(Graphics2D g2) {

            g2.setStroke(new BasicStroke(8.0f));
            g2.setColor(ringColor);


            Ellipse2D.Double planet = new Ellipse2D.Double(posX - radius, posY - radius, 2*radius, 2*radius);

            g2.draw(planet);
        }

        private long posX;
        private int radius;
        private long posY;
        private Color ringColor;

    }


    public static void main(String[] args) {
        System.out.println("The class for an Entity");
    }
}
