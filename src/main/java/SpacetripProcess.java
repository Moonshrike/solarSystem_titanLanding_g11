package main.java;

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

    public static double[] thrust(Spaceship s,double[] currentVel, double currentTime){
        double[] desiredVel = s.getDesiredVelocity(currentVel, currentTime);

        return s.impulseApplier(desiredVel);
    }

}
