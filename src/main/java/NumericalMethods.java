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

    public static double[] eulersMethod(double[] funcVal, double[] derVal, double h) {
        double[] funcUpd = new double[3];
        for (int i = 0; i < 3; i++) {
            funcUpd[i] = funcVal[i] + derVal[i] * h;
        }

        return funcUpd;
    }

    public static void implementationOfNumericalMethod(double timeStep) {

        // in this loop the velocity and position of the planet is calculated for
        // each time step
        ArrayList<Planet> newPos = null;
        newPos = (ArrayList<Planet>) CosmicEntityPanelEnv.planetsList.clone();

        for (int j = 0; j < CosmicEntityPanelEnv.planetsList.size(); j++) {
            // Calculate new positions for each planet
            Planet planets = CosmicEntityPanelEnv.planetsList.get(j);
            Planet planetscopy = newPos.get(j);
             double[] acceleration = PhysicsState.getAccelerationVector(planets); // we need the acceleration here

            // Calculate the new velocity
            double[] newVelocity = NumericalMethods.eulersMethod(planetscopy.getVelocity(), acceleration, timeStep);
             planetscopy.setVelocity(newVelocity);

                // Calculate the new position
            double[] newPosition = NumericalMethods.eulersMethod(planetscopy.getPosition(),
                    planetscopy.getVelocity(),
                    timeStep);

            planetscopy.setPosition(newPosition);

                // planetsList = newPos;

                // planets.setPosition(newPosition);
                // planets.move(newVelocity[0], newVelocity[1], timeStep);

                // Print new position for planets

                // System.out.printf("Planet %s position: (%.2f, %.2f, %.2f)\n",
                // planets.getName(), newPosition[0] , newPosition[1], newPosition[2]);
        }

        CosmicEntityPanelEnv.planetsList = (ArrayList<Planet>) newPos.clone();
            // System.out.println(Arrays.toString(spaceship.getVelocity()));


    }

    public static double[] improvedEulersMethod(double[] funcVal, double[] derVal, double h) {
        double[] funcUpd = new double[3];
        double[] temp = new double[3];
        for (int i = 0; i < temp.length; i++) {
            temp[i] = funcVal[i] + h * derVal[i];
        }

        double[] eulersIntermediate = eulersMethod(funcVal, temp, h);

        for (int i = 0; i < 3; i++) {
            funcUpd[i] = funcVal[i] + (h / 2) * (derVal[i] + eulersIntermediate[i]);
        }

        return funcUpd;
    }
}
