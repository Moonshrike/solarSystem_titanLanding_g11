package SpaceshipBehavior;

import Main.CosmicEntityPanelEnv;
import Physics.PhysicsState;
import SpaceObjects.CollisionBody;

/**
 * The class that creates hill climbing method
 **/
public class HillClimbingAlgorithm {

    /**
     * @param
     *
     **/
    public static void hillClimb(){
        double[][] desiredVelocities = generateDesiredVelocities();
        double currentDistance = CosmicEntityPanelEnv.getClosestDistance();
        
        for (double[] desiredVelocity : desiredVelocities) {
            double desiredNorm = PhysicsState.euclideanDist(desiredVelocity[0], desiredVelocity[1], desiredVelocity[2]);
            if (currentDistance - desiredNorm == 0){

            }

        }
    }

    public static double HCFlight(CollisionBody spaceship) {
        return spaceship.getFuelPerStep();
    }

}
