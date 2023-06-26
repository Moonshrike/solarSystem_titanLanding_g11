package Controllers;

import Main.LandingPhase;
import SpaceObjects.CollisionBody;
import SpaceObjects.LandingModule;

public class SigmaFeedbackController implements Controller {
    private CollisionBody spaceship;
    public final double maxTorque = 1;
    public final double minTorque = -1;
    public final double maxThrust = LandingConditions.g * 10;

    public SigmaFeedbackController(CollisionBody spaceship) {
        this.spaceship = spaceship;
    }

    public void targetPosition(CollisionBody Titan) {

    }

    public double[] distanceToSurface(CollisionBody Titan, CollisionBody spaceship) {
        double angle = getAngleRelativeToXAndSpaceShipPos(Titan, spaceship);
        double xRad = Math.abs(Math.cos(angle) * 2574.7);
        double yRad = Math.abs(Math.sin(angle) * 2574.7);
        double dx = Math.abs(spaceship.getPosition()[0] - Titan.getPosition()[0]);
        double dy = Math.abs(spaceship.getPosition()[1] - Titan.getPosition()[1]);

        return new double[]{(dx - xRad), (dy - yRad)};
    }

    public double getAngleRelativeToXAndSpaceShipPos(CollisionBody Titan, CollisionBody spaceship) {
        double deltaX = spaceship.getPosition()[0] - Titan.getPosition()[0];
        double deltaY = spaceship.getPosition()[1] - Titan.getPosition()[1];
        double angle = Math.atan2(deltaY, deltaX);
        return (angle);
    }

    public void landing(LandingModule spaceship, CollisionBody Titan, double timeStep) {
        if (isLanded(Titan, spaceship)) {
            LandingPhase.landed = true;
        }
        spaceship.turnOnMainThruster(10);
        setParams(spaceship, spaceship.getU(), rotateTowardsTheTitan(Titan, spaceship), timeStep, Titan);
    }

    public void safeLandingParams(LandingModule spaceship, double thrust, double torque, double timestep, CollisionBody Titan){
        double twoObjAngle = getAngleRelativeToXAndSpaceShipPos(spaceship, Titan) + Math.PI;
        spaceship.setThetaAcceleration(torque);
        spaceship.setThetaVelociity(spaceship.getThetaVelociity() + spaceship.getThetaAcceleration() * timestep);
        double thetaToSet = (spaceship.getTheta() + spaceship.getThetaVelociity() * timestep);
        spaceship.setTheta(thetaToSet);
        System.out.println(Math.toDegrees(torque));
        System.out.println(Math.toDegrees(thetaToSet));
        spaceship.setAcceleration(new double[]{
                thrust * Math.cos(spaceship.getTheta()) + Math.cos(twoObjAngle) * LandingConditions.g,
                thrust * Math.sin(spaceship.getTheta()) + Math.sin(twoObjAngle) * LandingConditions.g
        });

    }

    public double rotateTowardsTheTitan(CollisionBody Titan, LandingModule spaceship) {
        double twoObjAngle = getAngleRelativeToXAndSpaceShipPos(spaceship, Titan);
        double angleDiff = Math.atan2(Math.sin(spaceship.getTheta() - twoObjAngle), Math.cos(spaceship.getTheta() - twoObjAngle));
        if (angleDiff > Math.PI / 6) {
            double sth = (spaceship.getTheta() % (2 * Math.PI) - twoObjAngle);
            return -Math.PI / 18;
        } else if (angleDiff < -Math.PI / 6) {
            System.out.println("yay");
            return Math.PI / 18;
        }
        return 0;
    }

    public void setParams(LandingModule spaceship, double thrust, double torque, double timestep, CollisionBody Titan) {
        double twoObjAngle = getAngleRelativeToXAndSpaceShipPos(spaceship, Titan);
        spaceship.setThetaAcceleration(torque);
        spaceship.setThetaVelociity(spaceship.getThetaVelociity() + spaceship.getThetaAcceleration() * timestep);
        double thetaToSet = (spaceship.getTheta() + spaceship.getThetaVelociity() * timestep);
        spaceship.setTheta(thetaToSet);
        System.out.println(Math.toDegrees(torque));
        System.out.println(Math.toDegrees(thetaToSet));
        spaceship.setAcceleration(new double[]{
                thrust * Math.cos(spaceship.getTheta()) + Math.cos(twoObjAngle) * LandingConditions.g,
                thrust * Math.sin(spaceship.getTheta()) + Math.sin(twoObjAngle) * LandingConditions.g
        });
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
