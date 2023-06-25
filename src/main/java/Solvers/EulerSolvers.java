package Solvers;

import Main.*;
import Physics.*;
import SpaceObjects.*;


import java.util.ArrayList;
import java.util.Arrays;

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
        double [] funcVal = new double[]{1};
        double timeStep = 0.001;
        for (double time = 0; time < 10; time+=timeStep) {
            double [] derVal = new double[]{-funcVal[0]};
        
            funcVal = EulersStep(funcVal, derVal, timeStep);
            System.out.println((funcVal[0]));
            
        }

    }
    //4.53999E-5;


    /**
     * Calculates the next improved Euler's step for updating the 3D value.
     *
     * @param funcVal Current state of the value
     * @param derVal Current state of the derivative
     * @param derValEst Next estimate state of derivative (Computed using Euler's step or estimated via current and the new value)
     * @param h Step size
     * @return Next improved state of the 3D value
     */

    public static double[] ImprovedEulersStep(double[] funcVal, double[] derVal, double[] derValEst, double h){
        double[] funcUpd = new double[funcVal.length];
        for (int i = 0; i < funcUpd.length; i++) {
            funcUpd[i] = funcVal[i] + (h/2)*(derVal[i] + derValEst[i]);
        }

        return funcUpd;
    }



    /**
     * General celestial bodys' position/velocity update method
     * @param timeStep step size
     * */
    public static void update(double timeStep, ArrayList<CollisionBody> planetsList) {


        // in this loop the velocity and position of the planet is calculated for
        // each time step
        ArrayList<CollisionBody> newPos = null;


        newPos = (ArrayList<CollisionBody>) planetsList.clone();


        for (int j = 0; j < planetsList.size(); j++) {
            // Calculate new positions for each planet
            CollisionBody planets = planetsList.get(j);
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

//            if (planetscopy instanceof Spaceship && ((CosmicEnvironment.getTime() == 151)|| (CosmicEnvironment.getDay() >= 200 && CosmicEnvironment.getDay() < 340))) {
//
//                newVelocity = (SpacetripProcess.thrustToTitan((Spaceship) planetscopy, CosmicEnvironment.getDay()));
//
//            }
//            else if(planetscopy instanceof Spaceship && ((CosmicEnvironment.getDay() == 350)|| (CosmicEnvironment.getDay() == 540) || (CosmicEnvironment.getDay() == 651)|| (CosmicEnvironment.getDay() >= 720 && CosmicEnvironment.getDay() < 730))){
//
//                newVelocity=(SpacetripProcess.thrustToReturn((Spaceship) planetscopy, CosmicEnvironment.getDay()));
//            }

            planetscopy.setVelocity(newVelocity);
        }

        planetsList = (ArrayList<CollisionBody>) newPos.clone();

    }



    /**
     * Implements the improved Euler's method to update the velocity
     *
     * and position of each planet and spaceship for a given time step.
     * @param timeStep Time step for updating the positions
     */
//    public static void improvedEulersMethod(double timeStep) {
//        ArrayList<CollisionBody> newPlanets = null;
//        newPlanets = (ArrayList<CollisionBody>) CosmicEntityPanelEnv.planetsList.clone();
//
//
//        for (int j = 0; j < CosmicEntityPanelEnv.planetsList.size(); j++) {
//            // Calculate new positions for each planet
//            CollisionBody planet = CosmicEntityPanelEnv.planetsList.get(j);
//            CollisionBody planetsCopy = newPlanets.get(j);
//
//            double[] acceleration = PhysicsState.getAccelerationVector(planet); // we need the acceleration here
//
//            // Calculate the new velocity
//            double[] newVelocity = EulersStep(planetsCopy.getVelocity(), acceleration, timeStep);
////            planetsCopy.setVelocity(newVelocity);
//
//            // Calculate the new position
//            double[] newPosition = EulersStep(planetsCopy.getPosition(), planetsCopy.getVelocity(),
//                    timeStep);
//
//            CollisionBody dummyPlanet = null;
////            planetsCopy.setPosition(newPosition);
//            if (planetsCopy.getName().equals("Model.Spaceship")) {
//                dummyPlanet = new Spaceship(newPosition, newVelocity, planetsCopy.getMass(), planetsCopy.getMass(), planetsCopy.getName(), null);
//
//            } else {
//                dummyPlanet = new Planet(newPosition, newVelocity, planetsCopy.getMass(), planetsCopy.getMass(), planetsCopy.getName(), null);
//            }
//
//            double[] nextAcceleration = PhysicsState.getAccelerationVector(dummyPlanet);
//            double[] nextNewVelocity = new double[3];
//            double[] nextNewPosition = new double[3];
//
//            for (int i = 0; i < nextNewPosition.length; i++) {
//                nextNewVelocity[i] = planet.getVelocity()[i] + ((timeStep/2) * (acceleration[i] + nextAcceleration[i]));
//                nextNewPosition[i] = planet.getPosition()[i] + ((timeStep/2) * (planet.getVelocity()[i] + nextNewVelocity[i]));
//
//            }
//            planetsCopy.setVelocity(nextNewVelocity);
//
//            planetsCopy.setPosition(nextNewPosition);
//
//        }
//
//        CosmicEntityPanelEnv.planetsList = (ArrayList<CollisionBody>) newPlanets.clone();
//
//    }




}
