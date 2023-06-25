package Solvers;

import Main.CosmicEntityPanelEnv;
import Physics.PhysicsState;
import SpaceObjects.*;

import java.util.ArrayList;

public class TaylorsSeries {

    /**
     * Implements the Taylor's series method (second-order) to update the velocity
     * and position of each planet and spaceship for a given time step.
     *
     * @param timeStep Time step for updating the positions
     */
    public static void taylorsSeriesSecond(double timeStep){
        ArrayList<Planet> newPos = null;
        newPos = (ArrayList<Planet>) CosmicEntityPanelEnv.planetsList.clone();

        for (int j = 0; j < CosmicEntityPanelEnv.planetsList.size(); j++) {
            // Calculate new positions for each planet
            CollisionBody planets = CosmicEntityPanelEnv.planetsList.get(j);
            CollisionBody planetscopy = newPos.get(j);
            double[] acceleration = PhysicsState.getAccelerationVector(planets, CosmicEntityPanelEnv.planetsList); // we need the acceleration here

            // Calculate the new velocity
            double[] newVelocity = EulerSolvers.EulersStep(planetscopy.getVelocity(),  acceleration, timeStep);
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
}
