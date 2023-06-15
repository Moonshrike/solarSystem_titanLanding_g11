package SpaceshipBehavior;

import Main.CosmicEnvironment;
import Physics.SpacetripProcess;
import SpaceObjects.CollisionBody;
import SpaceObjects.Spaceship;

public class SpaceshipTrajectory {

    public static void flight(CollisionBody spaceship){

        double[] velocity = spaceship.getVelocity();

        if (((CosmicEnvironment.getTime() == 151)|| (CosmicEnvironment.getDay() >= 200 && CosmicEnvironment.getDay() < 340))) {

             velocity = (SpacetripProcess.thrustToTitan((Spaceship) spaceship, CosmicEnvironment.getDay()));

        }
        else if(((CosmicEnvironment.getDay() == 350)|| (CosmicEnvironment.getDay() == 540) || (CosmicEnvironment.getDay() == 651)|| (CosmicEnvironment.getDay() >= 720 && CosmicEnvironment.getDay() < 730))){

            velocity=(SpacetripProcess.thrustToReturn((Spaceship) spaceship, CosmicEnvironment.getDay()));
        }

        spaceship.setVelocity(velocity);
    }



}
