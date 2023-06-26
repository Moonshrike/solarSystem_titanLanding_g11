package SpaceObjects;

import Main.CosmicEntityPanelEnv;
import Physics.PhysicsState;

import java.awt.*;


/**
 * Creates an instance of the spaceship
 */
public class Spaceship implements CollisionBody {

    private double mass;
    private double radius;
    private String name;
    private Image image;
    private double[] position;
    private double[] velocity;
    private double[] acceleration;
    private final double maxThrust = 30000000;
    private double fuelConsumed = 0;
    private double fuelPerStep = 0;

    public Spaceship(double[] position, double[] velocity, double mass, double radius, String name, Image image) {
        this.position = position;
        this.velocity = velocity;
        this.mass = mass;
        this.radius = radius;
        this.name = name;
        this.image = image;
    }

    public double[] getPosition() {
        return this.position;
    }

    public double[] getVelocity() {
        return this.velocity;
    }

    @Override
    public double[] getAcceleration() {
        return this.acceleration;
    }

    @Override
    public void setVelocity(double[] vel) {
        this.velocity = vel;
    }

    @Override
    public void setPosition(double[] pos) {
        this.position = pos;
    }

    @Override
    public void setAcceleration(double[] acceleration) {
        this.acceleration = acceleration;
    }

    public double getMass() {
        return mass;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getRadius() {
        return 0;
    }


    public double getFuelConsumed() {
        return this.fuelConsumed;
    }

    public boolean collide() {
        return false;
    }

    @Override
    public void draw(Graphics g, double adjustedX, double adjustedY, double scale, double W, double H) {

        if (image != null) {
            int imgWidth = (int) (this.radius * 2);
            int imgHeight = (int) (this.radius * 2);
            double imgX = adjustedX / scale;
            double imgY = adjustedY / scale;

            g.drawImage(image, (int) (imgX + W / 2 - this.radius), (int) (imgY + H / 2 - this.radius), imgWidth, imgHeight, null);
        }
    }

    public double[] getDesiredVelocity(double[] distance, double time) {

        double[] desVel = new double[3];

        for (int i = 0; i < desVel.length; i++) {
            desVel[i] = distance[i] / (time);
        }

        return desVel;
    }

    public double getFuelPerStep(double[] desVel) {
        double[] impulse = new double[3];
        double[] updatedVel = new double[3];

        for (int i = 0; i < impulse.length; i++) {
            impulse[i] = this.getMass() * (desVel[i] - this.getVelocity()[i]);
        }

        double impulseNorm = PhysicsState.magnitude(impulse);

        if (impulseNorm <= maxThrust * 60) {
            for (int i = 0; i < impulse.length; i++) {
                updatedVel[i] = this.getVelocity()[i] + impulse[i] / this.getMass();
            }
            this.fuelPerStep = impulseNorm * 0.001 * 60;
        } else { // do the magnitude thing
            for (int i = 0; i < impulse.length; i++) {
                updatedVel[i] = this.getVelocity()[i] + ((impulse[i] / impulseNorm) * maxThrust) / this.getMass();
            }
            this.fuelPerStep = maxThrust * 0.001 * 60;
        }
        return fuelPerStep;
    }

    public double[] impulseApplier(double[] desVel) {
        double[] impulse = new double[3];
        double[] updatedVel = new double[3];

        for (int i = 0; i < impulse.length; i++) {
            impulse[i] = this.getMass() * (desVel[i] - this.getVelocity()[i]);
        }

        double impulseNorm = PhysicsState.magnitude(impulse);

        if (impulseNorm <= maxThrust * 60) {
            for (int i = 0; i < impulse.length; i++) {
                updatedVel[i] = this.getVelocity()[i] + impulse[i] / this.getMass();
            }
            this.fuelPerStep = impulseNorm * 0.001 * CosmicEntityPanelEnv.timeStep;
        } else { // do the magnitude thing
            for (int i = 0; i < impulse.length; i++) {
                updatedVel[i] = this.getVelocity()[i] + ((impulse[i] / impulseNorm) * maxThrust) / this.getMass();
            }
            this.fuelPerStep = maxThrust * 0.001 * CosmicEntityPanelEnv.timeStep;
        }
        this.fuelConsumed += fuelPerStep;
        return updatedVel;
    }

}
