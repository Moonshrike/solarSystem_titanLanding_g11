package Physics;

import Main.CosmicEntityPanelEnv;
import SpaceObjects.CollisionBody;

/**
 * The Physics.PhysicsState class provides methods for calculating gravitational forces, acceleration vectors, and Euclidean distances
 */
public class PhysicsState {

    /**
     * Calculates the gravitational force acting on a planet due to other planets.
     *
     * @param planet The planet for which to calculate the gravitational force
     * @return The gravitational force vector acting on the planet
     */
    public static double[] getGravitationalForce(CollisionBody planet) {
        double[] gravitationVector = new double[3];
        final double G = 6.6743 * Math.pow(10, -20);
        outer: for (CollisionBody otherPlanet : CosmicEntityPanelEnv.planetsList) {
            if ((planet.getName().equals("Sun"))) {
                continue outer;
            }

            if (!otherPlanet.getName().equals(planet.getName()) && !otherPlanet.getName().equals("Model.Spaceship")) { // put: !otherPlanet.getName().equals("Model.Spaceship") in emergency

                double euclideanDist = Math.pow(planet.getPosition()[0] - otherPlanet.getPosition()[0], 2)
                        + Math.pow(planet.getPosition()[1] - otherPlanet.getPosition()[1], 2)
                        + Math.pow(planet.getPosition()[2] - otherPlanet.getPosition()[2], 2);
                for (int i = 0; i < 3; i++) {
                    gravitationVector[i] -= (G * otherPlanet.getMass() * planet.getMass())
                            * (((planet.getPosition()[i] - otherPlanet.getPosition()[i])
                            / Math.pow(Math.sqrt(euclideanDist), 3)));
                }
            }
        }

        return gravitationVector;// we obtain a 3d vector
    }


    /**
     * Calculates the acceleration vector of a planet based on the gravitational force acting on it.
     *
     * @param planet The planet for which to calculate the acceleration vector
     * @return The acceleration vector of the planet
     */
    public static double[] getAccelerationVector(CollisionBody planet) {
        double[] gravity = getGravitationalForce(planet);
        double mass = planet.getMass();
        double[] accelerationVector = new double[3];
        for (int i = 0; i < gravity.length; i++) {
            accelerationVector[i] = gravity[i] / mass;
        }
        return accelerationVector; // we obtain a 3d vector
    }

    /**
     * Calculates the Euclidean distance given the coordinates in 3 dimensions.
     *
     * @param x The x-coordinate.
     * @param y The y-coordinate.
     * @param z The z-coordinate.
     * @return The Euclidean distance
     */
    public static double euclideanDist(double x, double y, double z){
        double result = Math.sqrt(Math.pow(x,2) + Math.pow(y, 2)+ Math.pow(z, 2));

        return result;
    }
}