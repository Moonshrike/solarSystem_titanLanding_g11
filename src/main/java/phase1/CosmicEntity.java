package GitHub.solarSystem_titanLanding_g11.src.main.java.phase1;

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
    public CosmicEntity(long mass, long posX, long posY){
        mass = this.mass;
        posX = this.posX;
        posY = this.posY;

    }

    public int getMass() { return mass; }

    public void setMass(int mass) {
        this.mass = mass;
    }

    public void setPosXYZ(int posX, int posZ, int posY) {
        this.posX = posX;
        this.posY = posY;
        this.posZ = posZ;
    }

    public void setVel(long vel1, long vel2, long vel3) {
        this.vel1 = vel1;
        this.vel2 = vel2;
        this.vel3 = vel3;
    }

    public static void main(String[] args) {
        System.out.println("The class for an Entity");
    }
}
