package Physics;

import Main.CosmicEntityPanelEnv;
import SpaceObjects.CollisionBody;

import java.util.ArrayList;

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
    public static double[] getGravitationalForce(CollisionBody planet, ArrayList<CollisionBody> planetList) {
        double[] gravitationVector = new double[planet.getPosition().length];
        final double G = 6.6743 * Math.pow(10, -20);
        outer: for (CollisionBody otherPlanet : planetList) {
            if ((planet.getName().equals("Sun"))) {
                continue outer;
            }

            if (!otherPlanet.getName().equals(planet.getName()) && !otherPlanet.getName().equals("Model.Spaceship")) { // put: !otherPlanet.getName().equals("Model.Spaceship") in emergency

                double euclideanDist = euclideanDist(planet.getPosition(), otherPlanet.getPosition());
                for (int i = 0; i < planet.getPosition().length; i++) {
                    gravitationVector[i] -= (G * otherPlanet.getMass() * planet.getMass())
                            * (((planet.getPosition()[i] - otherPlanet.getPosition()[i])
                            / Math.pow((euclideanDist), 3)));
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
    public static double[] getAccelerationVector(CollisionBody planet, ArrayList<CollisionBody> planetList) {
        double[] gravity = getGravitationalForce(planet, planetList);
        double mass = planet.getMass();
        double[] accelerationVector = new double[planet.getPosition().length];
        for (int i = 0; i < gravity.length; i++) {
            accelerationVector[i] = gravity[i] / mass;
        }
        return accelerationVector; // we obtain a 3d vector
    }

    /**
     * Calculates the Euclidean distance given the coordinates in 3 dimensions.
     *
     * @param vector
     * @return The Euclidean distance
     */
    public static double magnitude(double[] vector){
        double result = 0;
        for (int i = 0; i < vector.length; i++) {
            result += Math.pow(vector[i], 2);
        }
        return Math.sqrt(result);
    }
    public static double euclideanDist(double[] vectorOne, double[] vectorTwo){
        double result = 0;
        for (int i = 0; i < vectorOne.length; i++) {
            result += Math.pow(vectorOne[i] - vectorTwo[i], 2);
        }
        return Math.sqrt(result);
    }
}