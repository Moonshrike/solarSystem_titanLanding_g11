package Solvers;

import Main.*;
import Physics.*;
import SpaceObjects.*;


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
        double[] funcUpd = new double[3];
        for (int i = 0; i < 3; i++) {
            funcUpd[i] = funcVal[i] + derVal[i] * h;
        }

        return funcUpd;
    }


    /**
     * Calculates the next improved Euler's step for updating the 3D value.
     *
     * @param funcVal Current state of the value
     * @param derVal Current state of the derivative
     * @param derValNextApprox Next approximate state of the derivative
     * @param h Step size
     * @return Next improved state of the 3D value
     */
    public static double[] nextImprovedEulersStep(double[] funcVal, double[] derVal, double[] derValNextApprox, double h){
        double[] funcUpd = new double[3];
        for (int i = 0; i < 3; i++) {
            funcUpd[i] = funcVal[i] + (h/2)*(derVal[i] + derValNextApprox[i]);
        }

        return funcUpd;
    }

    /**
     * Implements the Euler's method to update the velocity and position of each
     * planet and spaceship for a given time step. The thrust of the spaceship is also integrated in this method
     *
     * @param timeStep Time step for updating the positions
     */
    public static void implEulersMethod(double timeStep) {


        // in this loop the velocity and position of the planet is calculated for
        // each time step
        ArrayList<CollisionBody> newPos = null;
        newPos = (ArrayList<CollisionBody>) CosmicEntityPanelEnv.planetsList.clone();

        for (int j = 0; j < CosmicEntityPanelEnv.planetsList.size(); j++) {
            // Calculate new positions for each planet
            CollisionBody planets = CosmicEntityPanelEnv.planetsList.get(j);
            CollisionBody planetscopy = newPos.get(j);

            double[] newPosition = EulersStep(planetscopy.getPosition(),
                    planetscopy.getVelocity(),
                    timeStep);

            planetscopy.setPosition(newPosition);

            double[] acceleration = PhysicsState.getAccelerationVector(planets); // we need the acceleration here

            // Calculate the new velocity
            double[] newVelocity = EulersStep(planetscopy.getVelocity(),  acceleration, timeStep);;
            if (planetscopy instanceof Spaceship && ((CosmicEnvironment.getTime() >= 150 && CosmicEnvironment.getTime() < 151)|| (CosmicEnvironment.getTime() >= 200 && CosmicEnvironment.getTime() < 340))) {

                newVelocity = (SpacetripProcess.thrustToTitan((Spaceship) planetscopy, CosmicEnvironment.getTime()));

            }
            else if(planetscopy instanceof Spaceship && ((CosmicEnvironment.getTime() >=350 && CosmicEnvironment.getTime() < 351)|| (CosmicEnvironment.getTime() >= 540 && CosmicEnvironment.getTime() < 541) || (CosmicEnvironment.getTime() > 650 && CosmicEnvironment.getTime() <= 651)|| (CosmicEnvironment.getTime() >= 720 && CosmicEnvironment.getTime() < 730))){

                newVelocity=(SpacetripProcess.thrustToReturn((Spaceship) planetscopy, CosmicEnvironment.getTime()));
            }

            planetscopy.setVelocity(newVelocity);


             // Calculate the new position


        }

        CosmicEntityPanelEnv.planetsList = (ArrayList<CollisionBody>) newPos.clone();

    }

    /**
     * Implements the improved Euler's method to update the velocity
     *
     * and position of each planet and spaceship for a given time step.
     * @param timeStep Time step for updating the positions
     */
    public static void improvedEulersMethod(double timeStep) {
        ArrayList<CollisionBody> newPlanets = null;
        newPlanets = (ArrayList<CollisionBody>) CosmicEntityPanelEnv.planetsList.clone();


        for (int j = 0; j < CosmicEntityPanelEnv.planetsList.size(); j++) {
            // Calculate new positions for each planet
            CollisionBody planet = CosmicEntityPanelEnv.planetsList.get(j);
            CollisionBody planetsCopy = newPlanets.get(j);

            double[] acceleration = PhysicsState.getAccelerationVector(planet); // we need the acceleration here

            // Calculate the new velocity
            double[] newVelocity = EulersStep(planetsCopy.getVelocity(), acceleration, timeStep);
//            planetsCopy.setVelocity(newVelocity);

            // Calculate the new position
            double[] newPosition = EulersStep(planetsCopy.getPosition(), planetsCopy.getVelocity(),
                    timeStep);

            CollisionBody dummyPlanet = null;
//            planetsCopy.setPosition(newPosition);
            if (planetsCopy.getName().equals("Model.Spaceship")) {
                dummyPlanet = new Spaceship(newPosition, newVelocity, planetsCopy.getMass(), planetsCopy.getMass(), planetsCopy.getName(), null);

            } else {
                dummyPlanet = new Planet(newPosition, newVelocity, planetsCopy.getMass(), planetsCopy.getMass(), planetsCopy.getName(), null);
            }

            double[] nextAcceleration = PhysicsState.getAccelerationVector(dummyPlanet);
            double[] nextNewVelocity = new double[3];
            double[] nextNewPosition = new double[3];

            for (int i = 0; i < nextNewPosition.length; i++) {
                nextNewVelocity[i] = planet.getVelocity()[i] + ((timeStep/2) * (acceleration[i] + nextAcceleration[i]));
                nextNewPosition[i] = planet.getPosition()[i] + ((timeStep/2) * (planet.getVelocity()[i] + nextNewVelocity[i]));

            }
            planetsCopy.setVelocity(nextNewVelocity);

            planetsCopy.setPosition(nextNewPosition);

        }

        CosmicEntityPanelEnv.planetsList = (ArrayList<CollisionBody>) newPlanets.clone();

    }




}
