package main.java;

import java.awt.*;
import java.awt.geom.Ellipse2D;

public class Planet implements CollisionBody{
    private double[] position;
    private double[] velocity;
    private final double mass;
    private final double radius;
    private final Image image;
    private final String name;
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

    @Override
    public boolean collide() {
        return false;
    }

    @Override
    public boolean shouldApplyThrustForce(CollisionBody body) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'shouldApplyThrustForce'");
    }

    @Override
    public double[] updateForceVector(double[] arr, CollisionBody body) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateForceVector'");
    }
}