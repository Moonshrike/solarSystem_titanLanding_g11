package GitHub.solarSystem_titanLanding_g11.src.main.java.phase1;

import java.awt.*;
import java.awt.geom.Ellipse2D;

public class Planet {
    private double[] position;
    private double[] velocity;
    private double mass;
    private double radius;
    private Image image;
    private String name;
    //private CosmicEntityPanelEnv env=new CosmicEntityPanelEnv();

    public Planet(double[] position, double[] velocity, double mass, double radius,String name,Image image) {
        this.position = position;
        this.velocity = velocity;
        this.mass = mass;
        this.radius = radius;
        this.name=name;
        this.image = image;
    }

    public double[] getPosition() {
        return position;
    }

    public double[] getVelocity() {
        return velocity;
    }

    public double getMass() {
        return mass;
    }

    public double getRadius() {
        return radius;
    }
    public String getName(){
        return name;
    }

    public void setPosition(double[] position) {
        this.position = position;
    }

    public void setVelocity(double[] velocity) {
        this.velocity = velocity;
    }

    public void draw(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        Shape shape = new Ellipse2D.Double(position[0], position[1], radius * 2, radius * 2);

        if (image != null) {
            int imgWidth = (int) (this.radius * 2);
            int imgHeight = (int) (this.radius * 2);
            double imgX = this.position[0] / 3000000;
            double imgY = this.position[1] / 3000000;

            g.drawImage(image, (int) ( imgX + CosmicEnvironment.FRAME_WIDTH / 2 - this.radius), (int) (imgY + CosmicEnvironment.FRAME_HEIGHT / 2 - this.radius), imgHeight, imgWidth, null);
        }
    }

//     public void move(double vX, double vY, double dt) {
//
//         this.position[0] += vX * dt;
//         this.position[1] += vY * dt;
//
////         double[] positionArr=env.getPositionVector(planet, 14*24*60*60);
////         this.position[0]=positionArr[0];
////         this.position[1]=positionArr[1];
//         // double dt = 50000;
//
//         // double dist = Math.sqrt(Math.pow(position[0] - sun.getPosition()[0], 2) + Math.pow(position[1] - sun.getPosition()[1], 2));
//         // double F = (CosmicEntityPanelEnv.G * this.getMass() * sun.getMass()) / (dist * dist);
//         // double Fx = -F * (position[0] - sun.getPosition()[0]) / dist; // x-component of gravitational force
//         // double Fy = -F * (position[1] - sun.getPosition()[1]) / dist;
//         // double ax = Fx / this.getMass(); // x-component of acceleration
//         // double ay = Fy / this.getMass(); // y-component of acceleration
//         // this.velocity[0] += ax * dt; // update x-velocity
//         // this.velocity[1] += ay * dt; // update y-velocity
//         // this.position[0] += this.velocity[0] * dt; // update x-position
//         // this.position[1] += this.velocity[1] * dt; // update y-position
//
//     }
}