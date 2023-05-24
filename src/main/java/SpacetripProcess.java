package main.java;

public class SpacetripProcess {

    public static void launch(Spaceship s){

        double spaceshipEarthEuclideanDistance = PhysicsState.euclideanDist(CosmicEntityPanelEnv.getData.getPlanet(GetData.PlanetName.EARTH).getPosition()[0]
                - CosmicEntityPanelEnv.getData.getPlanet(GetData.PlanetName.EARTH).getPosition()[0], CosmicEntityPanelEnv.getData.getPlanet(GetData.PlanetName.EARTH).getPosition()[1]
                - CosmicEntityPanelEnv.getData.getPlanet(GetData.PlanetName.EARTH).getPosition()[1],CosmicEntityPanelEnv.getData.getPlanet(GetData.PlanetName.EARTH).getPosition()[2]
                - CosmicEntityPanelEnv.getData.getPlanet(GetData.PlanetName.EARTH).getPosition()[2]);
        
        if (spaceshipEarthEuclideanDistance < 3E6){
            s.applyThrustUntilRequiredVelVectorIsReached(new double[]{39, 41, 0});
        }
    }
}
