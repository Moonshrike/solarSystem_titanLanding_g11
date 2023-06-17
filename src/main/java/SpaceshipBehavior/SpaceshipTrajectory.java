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
        if ((CosmicEnvironment.getDay() > 100 && CosmicEnvironment.getDay() < 340)) {
//            System.out.println("PSSSC");
            CollisionBody Titan = CosmicEntityPanelEnv.planetsList.get(8);
            double[] pos = Titan.getPosition();

            double[] distance = new double[3]; //{1.3568028806840527E9, -5.065585905876399E8, -4.482037249484805E7};
            for (int i = 0; i < 3; i++) {
                distance[i] = pos[i] - spaceship.getPosition()[i];
            }
            double timeToReach = 341 * 24 * 60 * 60 - CosmicEnvironment.getTime();
            if (timeToReach == 0) //division by 0 into account
                timeToReach = 1;

            double[] desiredVel = spaceship.getDesiredVelocity(distance, timeToReach);



//            System.out.println(Arrays.toString(desiredVel) + Arrays.toString(distance) + timeToReach);
            spaceship.setVelocity(spaceship.impulseApplier(HillClimbingAlgorithm.hillClimb(desiredVel)));
//            spaceship.setVelocity(HillClimbingAlgorithm.hillClimb(desiredVel));
//
            }
//        else if(((CosmicEnvironment.getDay() == 350)|| (CosmicEnvironment.getDay() == 540) || (CosmicEnvironment.getDay() == 651)|| (CosmicEnvironment.getDay() >= 720 && CosmicEnvironment.getDay() < 730))){
//
//            velocity=(SpacetripProcess.thrustToReturn((Spaceship) spaceship, CosmicEnvironment.getDay()));
//        }
//
    }



}
