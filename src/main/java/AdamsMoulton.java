

import java.util.ArrayList;

public class AdamsMoulton {
    public static void implAdamsMoulton(double timeStep) {
        // in this loop the velocity and position of the planet is calculated for
        // each time step
        ArrayList<Planet> newPos = null;
        newPos = (ArrayList<Planet>) CosmicEntityPanelEnv.planetsList.clone();

        //loop through all the planets
        for (int j = 0; j < CosmicEntityPanelEnv.planetsList.size(); j++) {
            // Calculate new positions for each planet
            CollisionBody planets = CosmicEntityPanelEnv.planetsList.get(j);
            CollisionBody planetsCopy = newPos.get(j);

            // calculate the acceleration of each planet
            double[] acceleration = PhysicsState.getAccelerationVector(planets);

            // Calculate the new velocity using Adams-Moulton method
            double[] newVelocity = predictAndCorrect(planetsCopy.getVelocity(), acceleration, timeStep);
            planetsCopy.setVelocity(newVelocity);

            // Calculate the new position using Adams-Moulton method
            double[] newPosition = predictAndCorrect(planetsCopy.getPosition(), planetsCopy.getVelocity(), timeStep);
            planetsCopy.setPosition(newPosition);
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

        // Solve ODEs using Adams-Moulton method
        double[] initialSlope = PhysicsState.getAccelerationVector(CosmicEntityPanelEnv.planetsList.get(0));
        corrected = adamsMoulton(predicted, previousVelocity, timeStep, initialSlope);

        // return the approximation
        return corrected;
    }

    static double[] adamsMoulton(double[] predicted, double[] previousVelocity, double timeStep, double[] initialSlope) {
        double[] corrected = new double[predicted.length];
        double[] lastVelocity = new double[3];
        lastVelocity[0] = previousVelocity[0];
        lastVelocity[1] = previousVelocity[1];
        lastVelocity[2] = previousVelocity[2];

        // run through the predicted values, and apply the formula to find the correct approximation
        for (int i = 0; i < predicted.length; i++) {
            corrected[i] = predicted[i] + (timeStep / 2) * (initialSlope[i] + lastVelocity[i]);
        }

        return corrected;
    }

}
