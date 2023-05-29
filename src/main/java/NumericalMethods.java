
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

    public static double[] EulersStep(double[] funcVal, double[] derVal, double h) {
        double[] funcUpd = new double[3];
        for (int i = 0; i < 3; i++) {
            funcUpd[i] = funcVal[i] + derVal[i] * h;
        }

        return funcUpd;
    }
    /**
     * Method to get the updated \3D value\ using Improved Euler's derivative approximation
     * method
     *
     * @param funcVal current state of value
     * @param derVal  current state of derivative
     * @param h       step size
     * @return funcUpd updated state of \3D value\
     */
    public static double[] nextImprovedEulersStep(double[] funcVal, double[] derVal, double[] derValNextApprox, double h){
        double[] funcUpd = new double[3];
        for (int i = 0; i < 3; i++) {
            funcUpd[i] = funcVal[i] + (h/2)*(derVal[i] + derValNextApprox[i]);
        }

        return funcUpd;
    }

    /**
     * Method that implements Euler's Step method
     *
     * @param timeStep - step size
     * @return funcUpd updated state of \3D value\
     */
    public static void implEulersMethod(double timeStep) {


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
            double[] newVelocity = NumericalMethods.EulersStep(planetscopy.getVelocity(),  acceleration, timeStep);;
            if (planetscopy instanceof Spaceship && ((CosmicEnvironment.getTime() >= 150 && CosmicEnvironment.getTime() < 151)|| (CosmicEnvironment.getTime() >= 200 && CosmicEnvironment.getTime() < 340))) {
//                System.out.println(Arrays.toString(planets.getVelocity()));
                newVelocity = (SpacetripProcess.thrustToTitan((Spaceship) planetscopy, CosmicEnvironment.getTime()));
//                System.out.println(1);
            }
            else if(planetscopy instanceof Spaceship && ((CosmicEnvironment.getTime() >=350 && CosmicEnvironment.getTime() < 351)|| (CosmicEnvironment.getTime() >= 540 &&CosmicEnvironment.getTime() < 541) || (CosmicEnvironment.getTime() > 650 && CosmicEnvironment.getTime() <= 651)|| (CosmicEnvironment.getTime() >= 720 && CosmicEnvironment.getTime() < 730))){

                newVelocity=(SpacetripProcess.thrustToReturn((Spaceship) planetscopy,CosmicEnvironment.getTime()));
            }

            planetscopy.setVelocity(newVelocity);


             // Calculate the new position
            double[] newPosition = NumericalMethods.EulersStep(planetscopy.getPosition(),
                    planetscopy.getVelocity(),
                    timeStep);



            planetscopy.setPosition(newPosition);

        }

        CosmicEntityPanelEnv.planetsList = (ArrayList<CollisionBody>) newPos.clone();

    }
    /**
     * Method that implements Improved Euler's Step method
     *
     * @param timeStep - step size
     * @return funcUpd updated state of \3D value\
     */
    public static void improvedEulersMethod(double timeStep) {
        ArrayList<CollisionBody> newPlanets = null;
        newPlanets = (ArrayList<CollisionBody>) CosmicEntityPanelEnv.planetsList.clone();


        for (int j = 0; j < CosmicEntityPanelEnv.planetsList.size(); j++) {
            // Calculate new positions for each planet
            CollisionBody planet = CosmicEntityPanelEnv.planetsList.get(j);
            CollisionBody planetsCopy = newPlanets.get(j);

            double[] acceleration = PhysicsState.getAccelerationVector(planet); // we need the acceleration here

            // Calculate the new velocity
            double[] newVelocity = NumericalMethods.EulersStep(planetsCopy.getVelocity(), acceleration, timeStep);
//            planetsCopy.setVelocity(newVelocity);

            // Calculate the new position
            double[] newPosition = NumericalMethods.EulersStep(planetsCopy.getPosition(), planetsCopy.getVelocity(),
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
    /**
     * Method that implements Euler's Step method to compute the Taylor's Series
     *
     * @param timeStep - step size
     * @return funcUpd updated state of \3D value\
     */
    public static void taylorsSeriesSecond(int timeStep){
        ArrayList<Planet> newPos = null;
        newPos = (ArrayList<Planet>) CosmicEntityPanelEnv.planetsList.clone();

        for (int j = 0; j < CosmicEntityPanelEnv.planetsList.size(); j++) {
            // Calculate new positions for each planet
            CollisionBody planets = CosmicEntityPanelEnv.planetsList.get(j);
            CollisionBody planetscopy = newPos.get(j);
            double[] acceleration = PhysicsState.getAccelerationVector(planets); // we need the acceleration here

            // Calculate the new velocity
            double[] newVelocity = NumericalMethods.EulersStep(planetscopy.getVelocity(),  acceleration, timeStep);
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
            double[] newVelocity = NumericalMethods.EulersStep(planetscopy.getVelocity(),  acceleration, timeStep);
            planetscopy.setVelocity(newVelocity);

            // Calculate the new position
            double[] newPosition = NumericalMethods.EulersStep(planetscopy.getPosition(),
                    planetscopy.getVelocity(),
                    timeStep);

            planetscopy.setPosition(newPosition);

        }

        CosmicEntityPanelEnv.planetsList = (ArrayList<CollisionBody>) newPos.clone();
    }
}
