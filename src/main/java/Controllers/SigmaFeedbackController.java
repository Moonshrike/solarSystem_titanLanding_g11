package Controllers;

import Main.CosmicEntityPanelEnv;
import Main.LandingPhase;
import Physics.PhysicsState;
import SpaceObjects.CollisionBody;
import SpaceObjects.LandingModule;

public class SigmaFeedbackController implements Controller {
    private CollisionBody spaceship;
    public final double maxTorque = 1;
    public final double minTorque = -1;
    public final double maxThrust = LandingConditions.g * 10;
    public SigmaFeedbackController(CollisionBody spaceship){
        this.spaceship = spaceship;
    }

    public void targetPosition(CollisionBody Titan){

    }

    public double[] distanceToSurface(CollisionBody Titan, CollisionBody spaceship) {
        double angle = getAngleRelativeToXAndSpaceShipPos(Titan, spaceship);
        double xRad = Math.abs(Math.cos(angle) * 2574.7);
        double yRad = Math.abs(Math.sin(angle) * 2574.7);
        double dx = Math.abs(spaceship.getPosition()[0] - Titan.getPosition()[0]);
        double dy = Math.abs(spaceship.getPosition()[1] - Titan.getPosition()[1]);

        return new double[] {(dx - xRad), (dy - yRad)};
    }

    public double getAngleRelativeToXAndSpaceShipPos(CollisionBody Titan, CollisionBody spaceship){
        return Math.atan((spaceship.getPosition()[1] - Titan.getPosition()[1])/(spaceship.getPosition()[0] - Titan.getPosition()[0]));

    }

    public void landing(LandingModule spaceship,CollisionBody Titan, double timeStep){
        if (isLanded(Titan, spaceship)) LandingPhase.landed = true;
        spaceship.turnOnMainThruster(1);
        setParams(spaceship, spaceship.getU(), rotateTowardsTheTitan(Titan, spaceship), spaceship.getTheta(), timeStep, Titan);
    }


    public double thrusterController(LandingModule spaceship,CollisionBody Titan){
        if (true) return 0;
        return 0;
    }

    public double rotateTowardsTheTitan(CollisionBody Titan, LandingModule spaceship){
        double twoObjAngle = getAngleRelativeToXAndSpaceShipPos(spaceship, Titan);
        if (Math.abs(spaceship.getTheta() - twoObjAngle) <=Math.PI/144) {return 0;}
        else if(twoObjAngle - spaceship.getTheta() > Math.PI/144) {return minTorque;}
        else if(twoObjAngle - spaceship.getTheta() < -Math.PI/144) {return maxTorque;}
        return 0;
    }

    public void setParams(LandingModule spaceship, double thrust, double torque, double theta, double timestep, CollisionBody Titan){
        double twoObjAngle = getAngleRelativeToXAndSpaceShipPos(spaceship, Titan);
//        System.out.println(Math.sin(twoObjAngle*LandingConditions.g) + " " + Math.cos(twoObjAngle*LandingConditions.g));
        spaceship.setAcceleration(new double[]{thrust*Math.sin(theta) - Math.sin(twoObjAngle)*LandingConditions.g,thrust*Math.cos(theta) - Math.cos(twoObjAngle)*LandingConditions.g});

        spaceship.setThetaAcceleration(torque);
        spaceship.setThetaVelociity(spaceship.getThetaVelociity() + spaceship.getThetaAcceleration() * timestep);
        spaceship.setTheta(spaceship.getTheta() + spaceship.getThetaVelociity() * timestep);
        System.out.println(spaceship.getTheta());
    }

    @Override
    public boolean isLanded(CollisionBody Titan, CollisionBody spaceship) {
        return distanceToSurface(Titan, spaceship)[0] < 0.1 && distanceToSurface(Titan, spaceship)[1] < 0.1;
    }

    @Override
    public boolean isLandedSafely() {
        return false;
    }


}
