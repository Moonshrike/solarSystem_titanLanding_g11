package SpaceObjects;

import Main.*;
import Physics.PhysicsState;


import java.awt.*;
import java.awt.geom.Ellipse2D;


/**
 * Creates an instance of the spaceship
 * not all the methods are used yet
 */
public class Spaceship implements CollisionBody {

    private double mass = 50000;
    private double radius;
    private String name = "Model.Spaceship";
    private Image image;
    private double[] position;
    private double[] velocity;
    private double[] acceleration;
    private final double maxThrust = 30000000;
    private double fuelConsumed = 0;
    private double fuelPerStep = 0;
    private double impulseNorm = 0;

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
    public void setAcceleration(double[] acceleration) { this.acceleration = acceleration; }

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

    public void setFuelConsumption(double addFuelConsumption) {
        this.fuelConsumed += addFuelConsumption;
    }

    public double distTravelled() {
        return 0;
    }

    //check
    public double getImpulse(double stepSize) {
        return (stepSize) * this.maxThrust;
    }

    // use impulse only when maxThrust is applied
    // integration in manual
    public double getVelImp(double stepSize) {
        return (getImpulse(stepSize)) / getMass();
        //add this velocity to velocity calcuated from Euler or other solvers
    }


//    public double[] getTotalForce() {
//        double[] forceVector = new double[3];
//        final double G = 6.6743 * Math.pow(10, -20);
//
//        outer:
//        for (CollisionBody otherPlanets : CosmicEntityPanelEnv.planetsList) {
//            double euclideanDist = Math.pow(getPosition()[0] - otherPlanets.getPosition()[0], 2)
//                    + Math.pow(getPosition()[1] - otherPlanets.getPosition()[1], 2)
//                    + Math.pow(getPosition()[2] - otherPlanets.getPosition()[2], 2);
//            for (int i = 0; i < 3; i++) {
//                forceVector[i] += (G * otherPlanets.getMass() * getMass())
//                        * ((getPosition()[i] - otherPlanets.getPosition()[i])
//                        / Math.pow(Math.sqrt(euclideanDist), 3));
//            }
//        }
//        for (int i = 0; i < forceVector.length; i++) {
//            forceVector[i] = -forceVector[i];
//        }
//        for (CollisionBody otherPlanets : CosmicEntityPanelEnv.planetsList) {
//            if (shouldApplymaxThrustForce(otherPlanets)) {
//                forceVector = updateForceVector(forceVector, otherPlanets);
//                break;
//            }
//        }
//        return forceVector;// we obtain a 3d vector
//    }
//    public boolean shouldApplymaxThrustForce(CollisionBody otherPlanets) {
//        double euclideanDist = Math.pow(getPosition()[0] - otherPlanets.getPosition()[0], 2)
//        + Math.pow(getPosition()[1] - otherPlanets.getPosition()[1], 2)
//        + Math.pow(getPosition()[2] - otherPlanets.getPosition()[2], 2);
//        if(otherPlanets.getName().equals("Earth")){
//            if(euclideanDist<=otherPlanets.getRadius()){   //check
//                return true;
//            }
//        }
//        if(otherPlanets.getName().equals("Titan")){
//            if(euclideanDist<=200){  //check
//                return true;
//            }
//        }
//        return false;
//    }

//    public double[] updateForceVector(double[] forceVector, CollisionBody planet) {
//        double differenceXCoordinate=Math.abs(getVelocity()[0]-planet.getVelocity()[0]);
//        double differenceYCoordinate=Math.abs(getVelocity()[1]-planet.getVelocity()[1]);
//        double differenceZCoordinate=Math.abs(getVelocity()[2]-planet.getVelocity()[2]);
//        double add=Math.sqrt(2)*maxThrust;
//        if(differenceXCoordinate>=differenceYCoordinate && differenceXCoordinate>=differenceZCoordinate){
//            forceVector[1]+=add;
//            forceVector[2]+=add;
//        }
//        else if(differenceYCoordinate>=differenceXCoordinate && differenceYCoordinate>=differenceZCoordinate){
//            forceVector[0]+=add;
//            forceVector[2]+=add;
//        }
//        else{
//            forceVector[0]+=add;
//            forceVector[1]+=add;
//        }
//        return forceVector;
//     }


    public boolean collide() {
        return false;
    }

    @Override
    public void draw(Graphics g, double adjustedX, double adjustedY , double scale) {

        if (image != null) {
            int imgWidth = (int) (this.radius * 2);
            int imgHeight = (int) (this.radius * 2);
            double imgX = adjustedX / scale;
            double imgY = adjustedY / scale;

            g.drawImage(image, (int) (imgX + CosmicEnvironment.FRAME_WIDTH / 2 - this.radius), (int) (imgY + CosmicEnvironment.FRAME_HEIGHT / 2 - this.radius), imgWidth, imgHeight, null);
        }
    }


    //  public boolean shouldApplymaxThrustForce(){
    //     for (Model.Planet otherPlanets : Main.CosmicEnvironment.Controller.CosmicEntityPanelEnv.planetsList){
    //         double euclideanDist = Math.pow(getPosition()[0] - otherPlanets.getPosition()[0], 2)
    //             + Math.pow(getPosition()[1] - otherPlanets.getPosition()[1], 2)
    //             + Math.pow(getPosition()[2] - otherPlanets.getPosition()[2], 2);
    //         if(otherPlanets.getName().equals("Earth")){
    //             if(euclideanDist<=otherPlanets.getRadius()){ //check 
    //                 return true;
    //             }
    //         }
    //         if(otherPlanets.getName().equals("Titan")){
    //             if(euclideanDist<=200){  //check 
    //                 return true;
    //             }
    //         } 
    //     }
    //     return false;
    //     return false;
    // }

    public double[] getDesiredVelocity(double[] distance, double time) {

        double[] desVel = new double[3];

        for (int i = 0; i < desVel.length; i++) {
            desVel[i] = distance[i] / (time);
        }

        return desVel;
    }

    public void setRequiredVelocity(double[] vel, double time) {
        double[] reqVel = new double[3];
        double[] desVel = getDesiredVelocity(vel, time);
        for (int i = 0; i < reqVel.length; i++) {
            reqVel[i] = desVel[i] - vel[i];
        }

        setVelocity(reqVel);
    }

    public double getFuelPerStep(double[] desVel){
        double[] impulse = new double[3];
        double[] updatedVel = new double[3];

//        for (int i = 0; i < desVel.length; i++) {
//            desVel[i]= desVel[i] + errorApplier(desVel[i],this.getVelocity()[i])*desVel[i];
//        }
        for (int i = 0; i < impulse.length; i++) {
            impulse[i] = this.getMass() * (desVel[i] - this.getVelocity()[i]);
        }

        double impulseNorm = PhysicsState.euclideanDist(impulse[0], impulse[1], impulse[2]);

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

//        for (int i = 0; i < desVel.length; i++) {
//            desVel[i]= desVel[i] + errorApplier(desVel[i],this.getVelocity()[i])*desVel[i];
//        }
        for (int i = 0; i < impulse.length; i++) {
            impulse[i] = this.getMass() * (desVel[i] - this.getVelocity()[i]);
        }

        double impulseNorm = PhysicsState.euclideanDist(impulse[0], impulse[1], impulse[2]);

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

    public double errorApplier(double desVel, double currentVel) {
        double absError = (desVel-currentVel);
        double relativeError = (absError /(desVel))*100;

        if(Math.abs(relativeError)>5){
            relativeError=5;
        }
        return relativeError;
    }
}
