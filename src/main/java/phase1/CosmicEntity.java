package GitHub.solarSystem_titanLanding_g11.src.main.java.phase1;

public abstract class CosmicEntity { // Any Entity

    private int mass;
    private int vol;

    private int posX;
    private int posY;
    private String urlPathToImage;
    public CosmicEntity(int mass, int posX, int posY){
        mass = this.mass;
        posX = this.posX;
        posY = this.posY;
    }

    public int getMass() {
        return mass;
    }

    public void setMass(int mass) {
        this.mass = mass;
    }

    public static void main(String[] args) {
        System.out.println("The class for an Entity");
    }
}
