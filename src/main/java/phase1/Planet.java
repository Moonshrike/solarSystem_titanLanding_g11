package GitHub.solarSystem_titanLanding_g11.src.main.java.phase1;

public class Planet {
    public static double[] position;
    public static double[] velocity;
    public static double mass;
    public static double radius;

    public Planet(double[] position, double[] velocity, double mass, double radius ) {
        this.position = position;
        this.velocity = velocity;
        this.mass = mass;
        this.radius = radius;
    }

    public double[] getPosition() {
        return position;
    }

    public double[] getVelocity(){
        return velocity;
    }

    public double getMass() {
        return mass;
    }

    public double getRadius() {
        return radius;
    }
    public void setPosition(double[] position) {
        this.position = position;
    }

    public void setVelocity(double[] velocity) {
        this.velocity = velocity;
    }


}
