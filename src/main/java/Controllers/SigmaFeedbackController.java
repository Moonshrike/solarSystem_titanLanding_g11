package Controllers;

import Main.LandingPhase;
import Physics.StochasticWindModel;
import Physics.Vector2D;
import SpaceObjects.CollisionBody;

public class SigmaFeedbackController implements Controller {
    private CollisionBody spaceship;
    private StochasticWindModel windModel; // Stochastic wind model
    public final double maxTorque = 1;
    public final double minTorque = -1;
    public final double maxThrust = LandingConditions.g * 10;

    public SigmaFeedbackController(CollisionBody spaceship, StochasticWindModel windModel) {
        this.spaceship = spaceship;
        this.windModel = windModel;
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
        safeLandingParams(spaceship, spaceship.getU(), rotateTowardsTheTitan(Titan, spaceship), timeStep, Titan);
    }

    public void safeLandingParams(LandingModule spaceship, double thrust, double torque, double timestep, CollisionBody Titan) {
        double twoObjAngle = getAngleRelativeToXAndSpaceShipPos(spaceship, Titan) + Math.PI;
        spaceship.setThetaAcceleration(torque);
        spaceship.setThetaVelociity(spaceship.getThetaVelociity() + spaceship.getThetaAcceleration() * timestep);
        double thetaToSet = spaceship.getTheta() + spaceship.getThetaVelociity() * timestep;
        spaceship.setTheta(thetaToSet);

        // Check if the conditions for a safe landing are satisfied
        double deltaX = spaceship.getPosition()[0] - 0; // Landing pad x-coordinate is 0
        double deltaY = spaceship.getPosition()[1] - 0; // Landing pad y-coordinate is 0

        double deltaTheta = Math.abs(spaceship.getTheta() % (2 * Math.PI)); // Modulo 2π of the current angle

        double deltaVx = Math.abs(spaceship.getVelocity()[0]);
        double deltaVy = Math.abs(spaceship.getVelocity()[1]);

        double deltaThresholdX = 0.0001; // δx = 0.1 m = 10^-4 km
        double deltaThresholdTheta = 0.02; // δθ = 0.02 rad
        double epsilonThresholdX = 0.0001; // εx = 0.1 m/s = 10^-4 km/s
        double epsilonThresholdY = 0.0001; // εy = 0.1 m/s = 10^-4 km/s
        double epsilonThresholdTheta = 0.01; // εθ = 0.01 rad/s

        if (Math.abs(deltaX) <= deltaThresholdX
                && deltaTheta <= deltaThresholdTheta
                && Math.abs(deltaVx) <= epsilonThresholdX
                && Math.abs(deltaVy) <= epsilonThresholdY) {
            // Safe landing conditions are satisfied
            System.out.println("Safe landing achieved!");
            // Additional code for safe landing actions, if needed
        } else {
            // Safe landing conditions are not satisfied
            System.out.println("Safe landing conditions not met.");
            // Additional code for handling unsafe landing, if needed
        }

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

        // Apply wind effect on acceleration
        Vector2D windAcceleration = windModel.getAcceleration();
        double windAccelerationX = windAcceleration.getX();
        double windAccelerationY = windAcceleration.getY();

        spaceship.setThetaAcceleration(torque);
        spaceship.setThetaVelociity(spaceship.getThetaVelociity() + spaceship.getThetaAcceleration() * timestep);
        double thetaToSet = (spaceship.getTheta() + spaceship.getThetaVelociity() * timestep);
        spaceship.setTheta(thetaToSet);
        spaceship.setAcceleration(new double[]{
                thrust * Math.cos(spaceship.getTheta()) + Math.cos(twoObjAngle) * LandingConditions.g + windAccelerationX,
                thrust * Math.sin(spaceship.getTheta()) + Math.sin(twoObjAngle) * LandingConditions.g + windAccelerationY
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