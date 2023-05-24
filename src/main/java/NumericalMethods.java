package main.java;

import java.util.ArrayList;

public class NumericalMethods {

    /**
     * Method to get the updated \3D value\ using Euler's derivative approximation
     * method
     * 
     * @param funcVal current state of value
     * @param derVal  current state of derivative
     * @param h       step size
     * @return funcUpd updated state of \3D value\
     */

    public static double[] nextEulersStep(double[] funcVal, double[] derVal, double h) {
        double[] funcUpd = new double[3];
        for (int i = 0; i < 3; i++) {
            funcUpd[i] = funcVal[i] + derVal[i] * h;
        }

        return funcUpd;
    }

    public static double[] nextImprovedEulersStep(double[] funcVal, double[] derVal, double[] derValNextApprox, double h){
        double[] funcUpd = new double[3];
        for (int i = 0; i < 3; i++) {
            funcUpd[i] = funcVal[i] + (h/2)*(derVal[i] + derValNextApprox[i]);
        }

        return funcUpd;
    }

    public static void eulersMethod(double timeStep) {


        // in this loop the velocity and position of the planet is calculated for
        // each time step
        ArrayList<CollisionBody> newPos = null;
        newPos = (ArrayList<CollisionBody>) CosmicEntityPanelEnv.planetsList.clone();

        for (int j = 0; j < CosmicEntityPanelEnv.planetsList.size(); j++) {
            // Calculate new positions for each planet
            CollisionBody planets = CosmicEntityPanelEnv.planetsList.get(j);
            CollisionBody planetscopy = newPos.get(j);
            double[] acceleration = PhysicsState.getAccelerationVector(planets); // we need the acceleration here

            // Calculate the new velocity
            double[] newVelocity = NumericalMethods.nextEulersStep(planetscopy.getVelocity(),  acceleration, timeStep);
//            if(){
//                double[] thrustVel = calculateThrust();
//                for(){
//                    newVelocity[i] += thrustVel[i];
//                }
//            }
             planetscopy.setVelocity(newVelocity);

             // Calculate the new position
            double[] newPosition = NumericalMethods.nextEulersStep(planetscopy.getPosition(),
                    planetscopy.getVelocity(),
                    timeStep);



            planetscopy.setPosition(newPosition);

        }

        CosmicEntityPanelEnv.planetsList = (ArrayList<CollisionBody>) newPos.clone();

    }

    public static void improvedEulersMethod(double timeStep) {
        ArrayList<CollisionBody> newPlanets = null;
        newPlanets = (ArrayList<CollisionBody>) CosmicEntityPanelEnv.planetsList.clone();


        for (int j = 0; j < CosmicEntityPanelEnv.planetsList.size(); j++) {
            // Calculate new positions for each planet
            CollisionBody planet = CosmicEntityPanelEnv.planetsList.get(j);
            CollisionBody planetsCopy = newPlanets.get(j);

            double[] acceleration = PhysicsState.getAccelerationVector(planet); // we need the acceleration here

            // Calculate the new velocity
            double[] newVelocity = NumericalMethods.nextEulersStep(planetsCopy.getVelocity(), acceleration, timeStep);
//            planetsCopy.setVelocity(newVelocity);

            // Calculate the new position
            double[] newPosition = NumericalMethods.nextEulersStep(planetsCopy.getPosition(), planetsCopy.getVelocity(),
                    timeStep);

            CollisionBody dummyPlanet = null;
//            planetsCopy.setPosition(newPosition);
            if (planetsCopy.getName().equals("Spaceship")) {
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

    public static void taylorsSeriesSecond(int timeStep){
        ArrayList<Planet> newPos = null;
        newPos = (ArrayList<Planet>) CosmicEntityPanelEnv.planetsList.clone();

        for (int j = 0; j < CosmicEntityPanelEnv.planetsList.size(); j++) {
            // Calculate new positions for each planet
            CollisionBody planets = CosmicEntityPanelEnv.planetsList.get(j);
            CollisionBody planetscopy = newPos.get(j);
            double[] acceleration = PhysicsState.getAccelerationVector(planets); // we need the acceleration here

            // Calculate the new velocity
            double[] newVelocity = NumericalMethods.nextEulersStep(planetscopy.getVelocity(),  acceleration, timeStep);
            planetscopy.setVelocity(newVelocity);

            // Calculate the new position
            double[] newPosition = new double[3];

            for (int i = 0; i < newPosition.length; i++) {
                newPosition[i] = planetscopy.getPosition()[i] + timeStep*planets.getVelocity()[i] + (Math.pow(timeStep, 2)/2) * acceleration[i];
            }

            planetscopy.setPosition(newPosition);

        }

        CosmicEntityPanelEnv.planetsList = (ArrayList<CollisionBody>) newPos.clone();
    }

    public static void updateValues(double timeStep){
        // in this loop the velocity and position of the planet is calculated for
        // each time step
        ArrayList<CollisionBody> newPos = null;
        newPos = (ArrayList<CollisionBody>) CosmicEntityPanelEnv.planetsList.clone();

        for (int j = 0; j < CosmicEntityPanelEnv.planetsList.size(); j++) {
            // Calculate new positions for each planet
            CollisionBody planets = CosmicEntityPanelEnv.planetsList.get(j);
            CollisionBody planetscopy = newPos.get(j);
            double[] acceleration = PhysicsState.getAccelerationVector(planets); // we need the acceleration here

            // Calculate the new velocity
            double[] newVelocity = NumericalMethods.nextEulersStep(planetscopy.getVelocity(),  acceleration, timeStep);
            planetscopy.setVelocity(newVelocity);

            // Calculate the new position
            double[] newPosition = NumericalMethods.nextEulersStep(planetscopy.getPosition(),
                    planetscopy.getVelocity(),
                    timeStep);

            planetscopy.setPosition(newPosition);

        }

        CosmicEntityPanelEnv.planetsList = (ArrayList<CollisionBody>) newPos.clone();
    }

    // this would be the method to run in the update method.
    public static void solveAM(double timeStep) {
        // in this loop the velocity and position of the planet is calculated for
        // each time step
        ArrayList<Planet> newPos = null;
        newPos = (ArrayList<Planet>) CosmicEntityPanelEnv.planetsList.clone();

        //loop through all the planets
        for (int j = 0; j < CosmicEntityPanelEnv.planetsList.size(); j++) {
            // Calculate new positions for each planet
            CollisionBody planets = CosmicEntityPanelEnv.planetsList.get(j);
            CollisionBody planetscopy = newPos.get(j);

            // calculate the accleration of each planet
            double[] acceleration = PhysicsState.getAccelerationVector(planets); 

            // Calculate the new velocity using Adams-Moulton method
            double[] newVelocity = NumericalMethods.predictAndCorrect(planetscopy.getVelocity(), acceleration, timeStep);
            planetscopy.setVelocity(newVelocity);

            // Calculate the new position using Adams-Moulton method
            double[] newPosition = NumericalMethods.predictAndCorrect(planetscopy.getPosition(), planetscopy.getVelocity(), timeStep);
            planetscopy.setPosition(newPosition);
        }
        // update
        CosmicEntityPanelEnv.planetsList = (ArrayList<CollisionBody>) newPos.clone();
        
    }

    // Adams-Moulton method implementation used by the AM solve method
    static double[] predictAndCorrect(double[] previousValues, double[] previousVelocity, double timeStep) {
        double[] predicted = new double[previousValues.length];
        double[] corrected = new double[previousValues.length];

        // Predict the next state using Adams-Bashforth method
        for (int i = 0; i < previousValues.length; i++) {
            predicted[i] = previousValues[i] + timeStep * previousVelocity[i];
        }

        // Correct the predicted values using Adams-Moulton method
        double[] initialSlope = PhysicsState.getAccelerationVector(CosmicEntityPanelEnv.planetsList.get(0));
        double[] lastVelocity = new double[3];
        lastVelocity[0] = previousVelocity[0];
        lastVelocity[1] = previousVelocity[1];
        lastVelocity[2] = previousVelocity[2];

        // run through the previous values, and apply the formula to find the correct approx.
        for (int i = 0; i < previousValues.length; i++) {
            corrected[i] = predicted[i] + (timeStep / 2) * (initialSlope[i] + lastVelocity[i]);
        }
        // return the approximation
        return corrected;
    }//
}
