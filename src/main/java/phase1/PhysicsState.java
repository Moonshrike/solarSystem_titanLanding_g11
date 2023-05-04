package main.java.phase1;

public class PhysicsState {

    public static double[] getGravitationalForce(Planet planet) {
        double[] gravitionVector = new double[3];
        final double G = 6.6743 * Math.pow(10, -20);

        outer: for (Planet otherPlanets : CosmicEntityPanelEnv.planetsList) {
            if ((planet.getName().equals("Sun"))) {
                continue outer;
            }

            if (!otherPlanets.getName().equals(planet.getName())) {
                double euclideanDist = Math.pow(planet.getPosition()[0] - otherPlanets.getPosition()[0], 2)
                        + Math.pow(planet.getPosition()[1] - otherPlanets.getPosition()[1], 2)
                        + Math.pow(planet.getPosition()[2] - otherPlanets.getPosition()[2], 2);
                for (int i = 0; i < 3; i++) {
                    gravitionVector[i] += (G * otherPlanets.getMass() * planet.getMass())
                            * ((planet.getPosition()[i] - otherPlanets.getPosition()[i])
                            / Math.pow(Math.sqrt(euclideanDist), 3));
                }
            }
        }
        for (int i = 0; i < gravitionVector.length; i++) {
            gravitionVector[i] = -gravitionVector[i];
        }
        return gravitionVector;// we obtain a 3d vector
    }




    public static double[] getAccelerationVector(Planet planet) {
        double[] array = getGravitationalForce(planet);
        double mass = planet.getMass();
        double[] accelerationVector = new double[3];
        for (int i = 0; i < array.length; i++) {
            accelerationVector[i] = array[i] / mass;
        }
        return accelerationVector; // we obtain a 3d vector
    }
}