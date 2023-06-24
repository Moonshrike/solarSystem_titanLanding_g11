package SpaceObjects;

import java.awt.*;

public class LandingModule extends Spaceship{
    private double[] position; // x\y positions
    private double[] velocity;// x\y velocities
    private double[] acceleration;
    private double theta; // in radians
    private double thetaAcceleration;
    private double u; // acceleration from the main thruster
    private double v; // main torque

    public LandingModule(double[] position, double[] velocity, double mass, double radius, String name, Image image, double theta) {
        super(position, velocity, mass, radius, name, image);
        this.theta = theta;
        this.thetaAcceleration = 0;
        this.acceleration = getAcceleration();
    }

    public void turnOnMainThruster(double thrust){
        this.u = thrust;

    }

    public void setAcceleration(double[] acceleration){
//        this.acceleration[0] = this.u * Math.sin(this.theta);
//        this.acceleration[1] = this.u * Math.cos(this.theta) - ValuesTitan.gravity;
        this.acceleration=acceleration;
    }
    public double[] getAcceleration(){
        return acceleration;
    }

    public void setThetaAcceleration() {
        this.thetaAcceleration = v;
    }

    public void setV(double v){
        this.v = v;
    }

    public double getTheta() {
        return theta;
    }



//    public void update(){
//        setThetaAcceleration();
//        setAcceleration();
//    }
}
