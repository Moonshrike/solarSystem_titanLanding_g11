package GitHub.solarSystem_titanLanding_g11.src.main.java.phase1;

import java.awt.*;

public abstract class CosmicEntity { // Any Entity

    private final double G = 6.6743 * Math.pow(10, -20);
    private int mass;
    private int radius;

    private long posX;
    private long posY;
    private long posZ;
    private long vel1;
    private long vel2;
    private long vel3;
    private int pos;
    private String urlPathToImage;
    public CosmicEntity(long mass, long posX, long posY, long posZ){
        mass = this.mass;
        posX = this.posX;
        posY = this.posY;
        posZ = this.posZ;

    }
    /**
     *  Gets mass
     *
     * @return  mass
     */
    public int getMass() { return mass; }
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

    public void paint (Graphics g){
        Graphics2D g2 = (Graphics2D) g;
        g2.setStroke(new BasicStroke(4.0f));

        
    }


    public static void main(String[] args) {
        System.out.println("The class for an Entity");
    }
}
