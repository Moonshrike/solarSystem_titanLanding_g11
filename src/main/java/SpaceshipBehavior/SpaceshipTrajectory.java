package SpaceshipBehavior;

import Main.CosmicEntityPanelEnv;
import Main.CosmicEnvironment;
import Physics.SpacetripProcess;
import SpaceObjects.CollisionBody;
import SpaceObjects.Spaceship;

import java.util.Arrays;

public class SpaceshipTrajectory {

    public static void flight(Spaceship spaceship){

        //


        if ((CosmicEnvironment.getDay() > 100) && CosmicEntityPanelEnv.needTitanBeReached) {
//            System.out.println("PSSSC");
            int planetNumber = 8;
            CollisionBody Titan = CosmicEntityPanelEnv.planetsList.get(planetNumber);
            double[] pos = Titan.getPosition();

            double[] distance = new double[3]; //{1.3568028806840527E9, -5.065585905876399E8, -4.482037249484805E7};
            for (int i = 0; i < 3; i++) {
                distance[i] = pos[i] + Titan.getRadius() - spaceship.getPosition()[i];
            }
            double timeToReach = 341 * 24 * 60 * 60 - CosmicEnvironment.getTime();
            if (timeToReach == 0) //division by 0 into account
                timeToReach = 1;

            double[] desiredVel = spaceship.getDesiredVelocity(distance, timeToReach);

//            System.out.println(Arrays.toString(desiredVel) + Arrays.toString(distance) + timeToReach);
//            if(CosmicEntityPanelEnv.getDistToDesiredPlanet(planetNumber) - 2000 > 6000){
            spaceship.setVelocity(spaceship.impulseApplier(HillClimbingAlgorithm.gradientDescent(desiredVel, planetNumber)));
//            }

//            spaceship.setVelocity(HillClimbingAlgorithm.hillClimb(desiredVel));
            if(CosmicEntityPanelEnv.getDistToDesiredPlanet(planetNumber) < 4000){
                CosmicEntityPanelEnv.needTitanBeReached = false;
                CosmicEntityPanelEnv.needEarthBeReached = true;
            }
//
        }
        if((CosmicEntityPanelEnv.needEarthBeReached)){
            int planetNumber = 3;
            CollisionBody Earth = CosmicEntityPanelEnv.planetsList.get(planetNumber);
            double[] pos = Earth.getPosition();

            double[] distance = new double[3]; //{1.3568028806840527E9, -5.065585905876399E8, -4.482037249484805E7};
            for (int i = 0; i < 3; i++) {
                distance[i] = pos[i] - spaceship.getPosition()[i];
            }
            double timeToReach = 730 * 24 * 60 * 60 - CosmicEnvironment.getTime();
            if (timeToReach == 0) //division by 0 into account
                timeToReach = 1;

            double[] desiredVel = spaceship.getDesiredVelocity(distance, timeToReach);

//            System.out.println(Arrays.toString(desiredVel) + Arrays.toString(distance) + timeToReach);
            spaceship.setVelocity(spaceship.impulseApplier(HillClimbingAlgorithm.gradientDescent(desiredVel, planetNumber)));
//            spaceship.setVelocity(HillClimbingAlgorithm.hillClimb(desiredVel));
            if (CosmicEntityPanelEnv.getDistToDesiredPlanet(planetNumber) < 10000){
                CosmicEntityPanelEnv.isSimulationFinished = true;
            }
        }
//
    }



}
