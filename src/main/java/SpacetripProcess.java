package main.java;

import java.util.Arrays;

public class SpacetripProcess {

    public static void launch(Spaceship s){

        double spaceshipEarthEuclideanDistance = PhysicsState.euclideanDist(CosmicEntityPanelEnv.getData.getPlanet(GetData.PlanetName.EARTH).getPosition()[0]
                - CosmicEntityPanelEnv.getData.getPlanet(GetData.PlanetName.EARTH).getPosition()[0], CosmicEntityPanelEnv.getData.getPlanet(GetData.PlanetName.EARTH).getPosition()[1]
                - CosmicEntityPanelEnv.getData.getPlanet(GetData.PlanetName.EARTH).getPosition()[1],CosmicEntityPanelEnv.getData.getPlanet(GetData.PlanetName.EARTH).getPosition()[2]
                - CosmicEntityPanelEnv.getData.getPlanet(GetData.PlanetName.EARTH).getPosition()[2]);
        
        if (spaceshipEarthEuclideanDistance < 3E6){
            s.setVelocity(s.impulseApplier(new double[]{41, 40, 0}));
        }
    }

    public static double[] thrust(Spaceship s, double currentTime){
        double[] distance = {1.3587691822324224E9, -4.9851664467095464E8, -4.5062949970974445E7};
        for (int i = 0; i < 3; i++) {
            distance[i] -= s.getPosition()[i];
        }
        double timeToReach = 350 - currentTime;
        if (timeToReach == 0)
            timeToReach = 1;

        double[] desiredVel = s.getDesiredVelocity(distance, timeToReach);
//        System.out.println((Arrays.toString(desiredVel)));
//        System.out.println("lol");
        return s.impulseApplier(desiredVel);
    }

}
