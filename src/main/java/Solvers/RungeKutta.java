package Solvers;

import Main.*;
import Physics.*;
import SpaceObjects.Spaceship;


public class RungeKutta {


    /**
     * Implements the fourth-order Runge-Kutta method to update the velocity
     *
     * and position of each planet and spaceship for a given time step.
     * @param timeStep Time step for updating the positions
     */
    public static void implRungeKutta4(double timeStep) {
        // Update velocity and position for each planet
        CosmicEntityPanelEnv.planetsList.forEach(planets -> {
            double[] oldVelocity = planets.getVelocity();
            double[] oldPosition = planets.getPosition();
            double[] accel = PhysicsState.getAccelerationVector(planets);

            // Calculate new velocity using fourth-order Runge-Kutta method
            double[] newVelocity = rungeKutta4(accel, oldVelocity, timeStep);
            // Calculate new position based on the new velocity
            double[] newPosition = calculateNewPosition(oldPosition, newVelocity, timeStep);

            //The implementation fo the thrust
            if (planets instanceof Spaceship && ((CosmicEnvironment.getTime() >= 150 && CosmicEnvironment.getTime() < 151) || (CosmicEnvironment.getTime() >= 200 && CosmicEnvironment.getTime() < 330))) {
                newVelocity = SpacetripProcess.thrustToTitan((Spaceship) planets, CosmicEnvironment.getTime());
            } else if (planets instanceof Spaceship && ((CosmicEnvironment.getTime() >= 340 && CosmicEnvironment.getTime() < 351) || (CosmicEnvironment.getTime() >= 540 && CosmicEnvironment.getTime() < 541) || (CosmicEnvironment.getTime() > 650 && CosmicEnvironment.getTime() <= 651) || (CosmicEnvironment.getTime() >= 720 && CosmicEnvironment.getTime() < 730))) {
                newVelocity = SpacetripProcess.thrustToReturn((Spaceship) planets, CosmicEnvironment.getTime());
            }

            planets.setVelocity(newVelocity);
            planets.setPosition(newPosition);
        });
    }


    /**
     * Performs the fourth-order Runge-Kutta integration
     *
     * to calculate the new velocity based on the given acceleration.
     * @param accel Array of accelerations
     * @param oldVelocity  Array of velocities
     * @param timeStep Time step for updating the velocities
     * @return Array of new velocities
     */
    public static double[] rungeKutta4(double[] accel, double[] oldVelocity, double timeStep) {
        double[] k1 = new double[3];
        double[] k2 = new double[3];
        double[] k3 = new double[3];
        double[] k4 = new double[3];

        for (int i = 0; i < 3; i++) {
            k1[i] = timeStep * accel[i];
        }

        double[] velocity2 = new double[3];
        for (int i = 0; i < 3; i++) {
            velocity2[i] = oldVelocity[i] + k1[i] / 2.0;
        }


        for (int i = 0; i < 3; i++) {
            k2[i] = timeStep * accel[i];
        }

        double[] velocity3 = new double[3];
        for (int i = 0; i < 3; i++) {
            velocity3[i] = oldVelocity[i] + k2[i] / 2.0;
        }


        for (int i = 0; i < 3; i++) {
            k3[i] = timeStep * accel[i];
        }

        double[] velocity4 = new double[3];
        for (int i = 0; i < 3; i++) {
            velocity4[i] = oldVelocity[i] + k3[i];
        }


        for (int i = 0; i < 3; i++) {
            k4[i] = timeStep * accel[i];
        }

        double[] newVelocity = new double[3];
        for (int i = 0; i < 3; i++) {
            newVelocity[i] = oldVelocity[i] + (k1[i] + 2 * k2[i] + 2 * k3[i] + k4[i]) / 6.0;
        }

        return newVelocity;
    }

    /**
     * Calculates the new position based on the old position, velocity, and time step.
     *
     * @param oldPosition Array of old positions
     * @param velocity Array of velocities
     * @param timeStep Time step for updating the positions
     * @return Array of new positions
     */
    private static double[] calculateNewPosition(double[] oldPosition, double[] velocity, double timeStep) {
        double[] newPosition = new double[3];

        for (int i = 0; i < 3; i++) {
            newPosition[i] = oldPosition[i] + timeStep * velocity[i];
        }

        return newPosition;
    }


}


