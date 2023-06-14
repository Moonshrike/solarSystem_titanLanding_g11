package Solvers;

import Main.*;
import Physics.*;
import SpaceObjects.CollisionBody;
public class RungeKutta {

    /**
     * Implements the fourth-order Runge-Kutta method to update the velocity
     * and position of each planet and spaceship for a given time step.
     * @param timeStep Time step for updating the positions
     */
    public static void implRungeKutta4(double timeStep) {
        // Update velocity and position for each planet
        CosmicEntityPanelEnv.planetsList.forEach(planet -> {
            double[] oldVelocity = planet.getVelocity();
            double[] oldPosition = planet.getPosition();

            rungeKutta4(oldPosition, oldVelocity, timeStep, planet);
        });
    }

    public static void rungeKutta4(double[] oldPosition, double[] oldVelocity, double timeStep, CollisionBody planet) {
        double[] k1v = new double[3];
        double[] k2v = new double[3];
        double[] k3v = new double[3];
        double[] k4v = new double[3];

        double[] k1p = new double[3];
        double[] k2p = new double[3];
        double[] k3p = new double[3];
        double[] k4p = new double[3];

        double[] acceleration = PhysicsState.getAccelerationVector(planet);

        for (int i = 0; i < 3; i++) {
            k1v[i] = timeStep * acceleration[i];
            k1p[i] = timeStep * oldVelocity[i];
        }

        for (int i = 0; i < 3; i++) {
            double[] velocity2 = new double[3];
            double[] position2 = new double[3];
            for (int j = 0; j < 3; j++) {
                velocity2[j] = oldVelocity[j] + k1v[j] / 2.0;
                position2[j] = oldPosition[j] + k1p[j] / 2.0;
                planet.setVelocity(velocity2);
                planet.setPosition(position2);
            }

            k2v[i] = timeStep * PhysicsState.getAccelerationVector(planet)[i];
            k2p[i] = timeStep * velocity2[i];
        }

        for (int i = 0; i < 3; i++) {
            double[] velocity3 = new double[3];
            double[] position3 = new double[3];
            for (int j = 0; j < 3; j++) {
                velocity3[j] = oldVelocity[j] + k2v[j] / 2.0;
                position3[j] = oldPosition[j] + k2p[j] / 2.0;
                planet.setVelocity(velocity3);
                planet.setPosition(position3);
            }

            k3v[i] = timeStep * PhysicsState.getAccelerationVector(planet)[i];
            k3p[i] = timeStep * velocity3[i];
        }

        for (int i = 0; i < 3; i++) {
            double[] velocity4 = new double[3];
            double[] position4 = new double[3];
            for (int j = 0; j < 3; j++) {
                velocity4[j] = oldVelocity[j] + k3v[j];
                position4[j] = oldPosition[j] + k3p[j];
                planet.setVelocity(velocity4);
                planet.setPosition(position4);
            }

            k4v[i] = timeStep * PhysicsState.getAccelerationVector(planet)[i];
            k4p[i] = timeStep * velocity4[i];
        }

        double[] newVelocity = new double[3];
        double[] newPosition = new double[3];
        for (int i = 0; i < 3; i++) {
            newVelocity[i] = oldVelocity[i] + (k1v[i] + 2 * k2v[i] + 2 * k3v[i] + k4v[i]) / 6.0;
            newPosition[i] = oldPosition[i] + (k1p[i] + 2 * k2p[i] + 2 * k3p[i] + k4p[i]) / 6.0;
        }

        planet.setVelocity(newVelocity);
        planet.setPosition(newPosition);
    }












}

