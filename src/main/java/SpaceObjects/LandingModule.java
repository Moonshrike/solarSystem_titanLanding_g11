package SpaceObjects;

import java.awt.*;

public class LandingModule extends Spaceship{
    private double[] position; // x\y positions
    private double[] velocity;// x\y velocities
    private double yAcceleration;
    private double xAcceleration;
    private double theta; // in radians
    private double thetaAcceleration;
    private double u; // acceleration from the main thruster
    private double v; // main torque

    public LandingModule(double[] position, double[] velocity, double mass, double radius, String name, Image image, double theta) {
        super(position, velocity, mass, radius, name, image);
        this.theta = theta;
    }

    public void turnOnMainThruster(double thrust){
        this.u = thrust;

    }
    public void setyAcceleration(){
        this.yAcceleration = this.u * Math.cos(this.theta) - ValuesTitan.gravity;

    }

    public void setxAcceleration(){
        this.xAcceleration = this.u * Math.sin(this.theta);
    }

    public void setThetaAcceleration(double thetaAcceleration) {
        this.thetaAcceleration = v;
    }
}
