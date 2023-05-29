

public class SpacetripProcess {

    public static void launch(Spaceship s){

        double spaceshipEarthEuclideanDistance = PhysicsState.euclideanDist(CosmicEntityPanelEnv.getData.getPlanet(GetData.PlanetName.EARTH).getPosition()[0]
                - CosmicEntityPanelEnv.getData.getPlanet(GetData.PlanetName.EARTH).getPosition()[0], CosmicEntityPanelEnv.getData.getPlanet(GetData.PlanetName.EARTH).getPosition()[1]
                - CosmicEntityPanelEnv.getData.getPlanet(GetData.PlanetName.EARTH).getPosition()[1], CosmicEntityPanelEnv.getData.getPlanet(GetData.PlanetName.EARTH).getPosition()[2]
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
        if (timeToReach == 0) //division by 0 into account
            timeToReach = 1;

        double[] desiredVel = s.getDesiredVelocity(distance, timeToReach);
//        System.out.println((Arrays.toString(desiredVel)));
//        System.out.println("lol");
        return s.impulseApplier(desiredVel);
    }

    public static void thrustToStop(Spaceship s){
        CollisionBody Titan = CosmicEntityPanelEnv.planetsList.get(8);
        CollisionBody Earth = CosmicEntityPanelEnv.planetsList.get(3);
        double spaceshipTitanEuclideanDistance = PhysicsState.euclideanDist(Titan.getPosition()[0]-s.getPosition()[0]
        ,Titan.getPosition()[1]-s.getPosition()[1], Titan.getPosition()[2]-s.getPosition()[2]);

        double spaceshipEarthEuclideanDistance = PhysicsState.euclideanDist(Earth.getPosition()[0]-s.getPosition()[0]
                ,Earth.getPosition()[1]-s.getPosition()[1], Earth.getPosition()[2]-s.getPosition()[2]);

        if (spaceshipTitanEuclideanDistance < Titan.getRadius()+200 ){
            System.out.println(Titan.getName());
            s.setVelocity(s.impulseApplier(new double[]{0, 0, 0}));
        }
        if ((spaceshipEarthEuclideanDistance < Earth.getRadius()+70000 && CosmicEnvironment.getTime() > 300)){
            System.out.println(Earth.getName());
            s.setVelocity(s.impulseApplier(new double[]{0, 0, 0}));
        }
    }

    public static double[] thrustToStartReturn(Spaceship spaceship,double time){
        CollisionBody Earth= CosmicEntityPanelEnv.planetsList.get(3);
        double spaceshipEarthEuclideanDistance=PhysicsState.euclideanDist(Earth.getPosition()[0]-spaceship.getPosition()[0]
                ,Earth.getPosition()[1]-spaceship.getPosition()[1],
                Earth.getPosition()[2]-spaceship.getPosition()[2]);
        double[] pos=Earth.getPosition();
        double[] distance = new double[3]; //{1.3568028806840527E9, -5.065585905876399E8, -4.482037249484805E7};
        for (int i = 0; i < 3; i++) {
            distance[i] = pos[i] - spaceship.getPosition()[i];
        }
        double timeToReach = 720 - time;
        if (timeToReach == 0) //division by 0 into account
            timeToReach = 1;

        double[] desiredVel = spaceship.getDesiredVelocity(distance, timeToReach);
        return spaceship.impulseApplier(desiredVel);

    }


}
