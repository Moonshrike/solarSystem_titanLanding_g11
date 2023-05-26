package main.java;

import java.util.Arrays;

public class PhysicsState {

    public static double[] getGravitationalForce(CollisionBody planet) {
        double[] gravitionVector = new double[3];
        final double G = 6.6743 * Math.pow(10, -20);
        outer: for (CollisionBody otherPlanet : CosmicEntityPanelEnv.planetsList) {
            if ((planet.getName().equals("Sun"))) {
                continue outer;
            }

            if (!otherPlanet.getName().equals(planet.getName()) && !otherPlanet.getName().equals("Spaceship")) { // put: !otherPlanet.getName().equals("Spaceship") in emergency

                double euclideanDist = Math.pow(planet.getPosition()[0] - otherPlanet.getPosition()[0], 2)
                        + Math.pow(planet.getPosition()[1] - otherPlanet.getPosition()[1], 2)
                        + Math.pow(planet.getPosition()[2] - otherPlanet.getPosition()[2], 2);
                for (int i = 0; i < 3; i++) {
                    gravitionVector[i] -= (G * otherPlanet.getMass() * planet.getMass())
                            * (((planet.getPosition()[i] - otherPlanet.getPosition()[i])
                            / Math.pow(Math.sqrt(euclideanDist), 3)));
                }
            }
//            if(planet.getName().equals("Titan"))
//                System.out.println(euclideanDist(gravitionVector[0], gravitionVector[1], gravitionVector[2]));
//            if(planet.getName().equals("Spaceship")){
//                for (CollisionBody otherPlanets : CosmicEntityPanelEnv.planetsList) {
//                    if(planet.shouldApplyThrustForce(otherPlanets)){
//                        gravitionVector=planet.updateForceVector(gravitionVector,otherPlanets);
//                        break;
//                    }
//                }
//            }
        }

        return gravitionVector;// we obtain a 3d vector
    }


    public static double[] getAccelerationVector(CollisionBody planet) {
        double[] gravity = getGravitationalForce(planet);
        double mass = planet.getMass();
        double[] accelerationVector = new double[3];
        for (int i = 0; i < gravity.length; i++) {
            accelerationVector[i] = gravity[i] / mass;
        }
        return accelerationVector; // we obtain a 3d vector
    }

    public static double euclideanDist(double x, double y, double z){
        double result = Math.sqrt(Math.pow(x,2) + Math.pow(y, 2)+ Math.pow(z, 2));

        return result;
    }
}