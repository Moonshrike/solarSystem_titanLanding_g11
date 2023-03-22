package GitHub.solarSystem_titanLanding_g11.src.main.java.phase1;

import java.awt.*;

public class Missle extends CosmicEntity { // object to come close to Titan

    
    public Missle(double x, double y, double xvel, double yvel, int radius, double mass, Image image) {
        super(x, y, xvel, yvel, radius, mass, image);
    }

public class Missle { // object to come close to Titan
    private double mass;
    private double velocity;
    private double x;
    private double y;

    public  Missle(double mass, double velocity, double x, double y) {
        this.mass  = mass;
        this.velocity = velocity;
        this.x = x;
        this.y = y; 
    }

    
    public static void main(String[] args) {

    }
}
