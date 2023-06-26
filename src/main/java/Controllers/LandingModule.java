package Controllers;

import SpaceObjects.Spaceship;

import java.awt.*;

public class LandingModule extends Spaceship {
    private double[] position; // x\y positions
    private double[] velocity;// x\y velocities
    private double[] acceleration;
    private double theta; // in radians
    private double thetaVelociity = 0;
    private double thetaAcceleration = 0;
    private double u; // acceleration from the main thruster
    private double v; // main torque
    private double mainThrust;

    public LandingModule(double[] position, double[] velocity, double mass, double radius, String name, Image image, double theta) {
        super(position, velocity, mass, radius, name, image);
        this.theta = theta;
    }

    public void turnOnMainThruster(double thrust) {
        this.u = thrust;

    }
    public double getMainThrust() {
        return mainThrust;
    }

    public void setAcceleration(double[] acceleration) {
        this.acceleration = acceleration;
    }

    @Override
    public double[] getAcceleration() {
        return acceleration;
    }


    public void setThetaAcceleration(double torque) {
        this.thetaAcceleration = torque;
    }

    public double getThetaAcceleration() {
        return thetaAcceleration;
    }

    public void setV(double v) {
        this.v = v;
    }

    public double getU() {
        return u;
    }

    public void setTheta(double theta) {
        this.theta = theta;
    }
    public void setRotation(double rotation) {
    }

    public double getTheta() {
        return theta;
    }

    public double getThetaVelociity() {
        return thetaVelociity;
    }

    public void setThetaVelociity(double thetaVelociity) {
        this.thetaVelociity = thetaVelociity;
    }
}
