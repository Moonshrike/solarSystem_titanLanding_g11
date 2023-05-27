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

    public static double[] thrustToTitan(Spaceship s, double currentTime){

        CollisionBody Titan = CosmicEntityPanelEnv.planetsList.get(8);
        double[] pos = Titan.getPosition();

        double[] distance = new double[3]; //{1.3568028806840527E9, -5.065585905876399E8, -4.482037249484805E7};
        for (int i = 0; i < 3; i++) {
            distance[i] = pos[i] - s.getPosition()[i];
        }
        double timeToReach = 340 - currentTime;
        if (timeToReach == 0)
            timeToReach = 1;

        double[] desiredVel = s.getDesiredVelocity(distance, timeToReach);
//        System.out.println((Arrays.toString(desiredVel)));
//        System.out.println("lol");
        return s.impulseApplier(desiredVel);
    }

    public static double[] thrustToStop(Spaceship s, double currentTime){

        CollisionBody Titan = CosmicEntityPanelEnv.planetsList.get(8);
        double[] pos = Titan.getPosition();

        double[] distance = new double[3]; //{1.3568028806840527E9, -5.065585905876399E8, -4.482037249484805E7};
        for (int i = 0; i < 3; i++) {
            distance[i] = pos[i] - s.getPosition()[i];
        }
        double timeToReach = 340 - currentTime;
        if (timeToReach == 0)
            timeToReach = 1;

        double[] desiredVel = s.getDesiredVelocity(distance, timeToReach);
//        System.out.println((Arrays.toString(desiredVel)));
//        System.out.println("lol");
        return s.impulseApplier(desiredVel);
    }

}
