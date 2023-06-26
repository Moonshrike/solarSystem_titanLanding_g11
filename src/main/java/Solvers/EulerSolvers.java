package Solvers;

import Physics.PhysicsState;
import SpaceObjects.CollisionBody;

import java.util.ArrayList;

public class EulerSolvers {

    /**
     * Method to get the updated \3D value\ using Euler's derivative approximation method
     *
     * @param funcVal current state of value
     * @param derVal  current state of derivative
     * @param h       step size
     * @return funcUpd updated state of \3D value\
     */

    public static double[] EulersStep(double[] funcVal, double[] derVal, double h) {
        double[] funcUpd = new double[funcVal.length];
        for (int i = 0; i < funcUpd.length; i++) {
            funcUpd[i] = funcVal[i] + derVal[i] * h;
        }

        return funcUpd;
    }

    public static void main(String[] args) {
        double[] funcVal = new double[]{1};
        double timeStep = 0.001;
        for (double time = 0; time < 10; time += timeStep) {
            double[] derVal = new double[]{-funcVal[0]};

            funcVal = EulersStep(funcVal, derVal, timeStep);
            System.out.println((funcVal[0]));

        }

    }


    /**
     * Calculates the next improved Euler's step for updating the 3D value.
     *
     * @param funcVal   Current state of the value
     * @param derVal    Current state of the derivative
     * @param derValEst Next estimate state of derivative (Computed using Euler's step or estimated via current and the new value)
     * @param h         Step size
     * @return Next improved state of the 3D value
     */

    public static double[] ImprovedEulersStep(double[] funcVal, double[] derVal, double[] derValEst, double h) {
        double[] funcUpd = new double[funcVal.length];
        for (int i = 0; i < funcUpd.length; i++) {
            funcUpd[i] = funcVal[i] + (h / 2) * (derVal[i] + derValEst[i]);
        }

        return funcUpd;
    }

    /**
     * General celestial bodys' position/velocity update method
     *
     * @param timeStep step size
     */
    public static void update(double timeStep, ArrayList<CollisionBody> planetsList) {
        // in this loop the velocity and position of the planet is calculated for
        // each time step
        ArrayList<CollisionBody> newPos = null;


        newPos = (ArrayList<CollisionBody>) planetsList.clone();


        for (int j = 0; j < planetsList.size(); j++) {
            // Calculate new positions for each planet
            CollisionBody planetscopy = newPos.get(j);

            double[] acceleration = planetscopy.getAcceleration();

            double[] newPosition = ImprovedEulersStep(planetscopy.getPosition(),
                    planetscopy.getVelocity(), EulersStep(planetscopy.getVelocity(), acceleration, timeStep),
                    timeStep);

            planetscopy.setPosition(newPosition);

            double[] newAcceleration = PhysicsState.getAccelerationVector(planetscopy, planetsList); // we compute the acceleration here
            planetscopy.setAcceleration(newAcceleration);

            // Calculate the new velocity
            double[] newVelocity = ImprovedEulersStep(planetscopy.getVelocity(), acceleration, newAcceleration, timeStep);

            planetscopy.setVelocity(newVelocity);
        }

        planetsList = (ArrayList<CollisionBody>) newPos.clone();

    }
}
