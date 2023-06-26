package SpaceshipBehavior;

import Main.CosmicEntityPanelEnv;
import Main.CosmicEnvironment;
import SpaceObjects.CollisionBody;
import SpaceObjects.Spaceship;

public class SpaceshipTrajectory {

    public static void flight(Spaceship spaceship) {

        if ((CosmicEnvironment.getDay() > 100) && CosmicEntityPanelEnv.needTitanBeReached) {
            int planetNumber = 8;
            CollisionBody Titan = CosmicEntityPanelEnv.planetsList.get(planetNumber);
            double[] pos = Titan.getPosition();

            double[] distance = new double[3];
            for (int i = 0; i < 3; i++) {
                distance[i] = pos[i] + Titan.getRadius() - spaceship.getPosition()[i];
            }
            double timeToReach = 341 * 24 * 60 * 60 - CosmicEnvironment.getTime();
            if (timeToReach == 0) //division by 0 into account
                timeToReach = 1;

            double[] desiredVel = spaceship.getDesiredVelocity(distance, timeToReach);
            spaceship.setVelocity(spaceship.impulseApplier(HillClimbingAlgorithm.hillCLimb(desiredVel, planetNumber)));

            if (CosmicEntityPanelEnv.getDistToDesiredPlanet(planetNumber) < 4000) {
                CosmicEntityPanelEnv.needTitanBeReached = false;
                CosmicEntityPanelEnv.needEarthBeReached = true;
            }
//
        }
        if ((CosmicEntityPanelEnv.needEarthBeReached)) {
            int planetNumber = 3;
            CollisionBody Earth = CosmicEntityPanelEnv.planetsList.get(planetNumber);
            double[] pos = Earth.getPosition();

            double[] distance = new double[3];
            for (int i = 0; i < 3; i++) {
                distance[i] = pos[i] - spaceship.getPosition()[i];
            }
            double timeToReach = 730 * 24 * 60 * 60 - CosmicEnvironment.getTime();
            if (timeToReach == 0) //division by 0 into account
                timeToReach = 1;

            double[] desiredVel = spaceship.getDesiredVelocity(distance, timeToReach);
            spaceship.setVelocity(spaceship.impulseApplier(HillClimbingAlgorithm.hillCLimb(desiredVel, planetNumber)));
            if (CosmicEntityPanelEnv.getDistToDesiredPlanet(planetNumber) < 10000) {
                CosmicEntityPanelEnv.isSimulationFinished = true;
            }
        }
//
    }


}
