
/**
 *  Class specifies the thrust direction and timing
 *  @author - Pavels Sorocenko, Nikitas Savvides
 * */
public class SpacetripProcess {

    /**
     *  Launches the rocket
     * @param spaceship - Spaceship -on which the launch method will be used
     * */
    public static void launch(Spaceship spaceship){

        double spaceshipEarthEuclideanDistance = PhysicsState.euclideanDist(CosmicEntityPanelEnv.getData.getPlanet(GetData.PlanetName.EARTH).getPosition()[0]
                - CosmicEntityPanelEnv.getData.getPlanet(GetData.PlanetName.EARTH).getPosition()[0], CosmicEntityPanelEnv.getData.getPlanet(GetData.PlanetName.EARTH).getPosition()[1]
                - CosmicEntityPanelEnv.getData.getPlanet(GetData.PlanetName.EARTH).getPosition()[1], CosmicEntityPanelEnv.getData.getPlanet(GetData.PlanetName.EARTH).getPosition()[2]
                - CosmicEntityPanelEnv.getData.getPlanet(GetData.PlanetName.EARTH).getPosition()[2]);

        if (spaceshipEarthEuclideanDistance < 3E6){
            spaceship.setVelocity(spaceship.impulseApplier(new double[]{41, 40, 0}));
        }
    }
    /**
     *  Applies the thrust on the spaceship to get to Titan on a specific day
     * @param spaceship - spaceship that uses thrust
     * @param currentTime - time of the simulation in days at the moment
     * */
    public static double[] thrustToTitan(Spaceship spaceship, double currentTime){

        CollisionBody Titan = CosmicEntityPanelEnv.planetsList.get(8);
        double[] pos = Titan.getPosition();

        double[] distance = new double[3]; //{1.3568028806840527E9, -5.065585905876399E8, -4.482037249484805E7};
        for (int i = 0; i < 3; i++) {
            distance[i] = pos[i] - spaceship.getPosition()[i];
        }
        double timeToReach = 340 - currentTime;
        if (timeToReach == 0) //division by 0 into account
            timeToReach = 1;

        double[] desiredVel = spaceship.getDesiredVelocity(distance, timeToReach);
        double desVelNorm = PhysicsState.euclideanDist(desiredVel[0], desiredVel[1], desiredVel[2]);
        double[] curVel = new double[3];

        for (int i = 0; i < impulse.length; i++) {
            curVel[i] = (Spaceship.getVelocity()[i]);
        }

        double currentVelNorm = PhysicsState.euclideanDist(curVel[0], curVel[1], curVel[2]);
        if(timeToReach>= 70&&(currentVelNorm<(desVelNorm - (0.05*desVelNorm)) || currentVelNorm>(desVelNorm + (0.05*desVelNorm)))){
            return curVel;
        }
//        System.out.println((Arrays.toString(desiredVel)));
//        System.out.println("lol");
        return spaceship.impulseApplier(desiredVel);
    }
    /**
     *  Applies the thrust to the spaceship to stop it
     * @param spaceship - spaceship that uses thrust
     * */
    public static void thrustToStop(Spaceship spaceship){
        CollisionBody Titan = CosmicEntityPanelEnv.planetsList.get(8);
        CollisionBody Earth = CosmicEntityPanelEnv.planetsList.get(3);
        double spaceshipTitanEuclideanDistance = PhysicsState.euclideanDist(Titan.getPosition()[0]-spaceship.getPosition()[0]
        ,Titan.getPosition()[1]-spaceship.getPosition()[1], Titan.getPosition()[2]-spaceship.getPosition()[2]);

        double spaceshipEarthEuclideanDistance = PhysicsState.euclideanDist(Earth.getPosition()[0]-spaceship.getPosition()[0]
                ,Earth.getPosition()[1]-spaceship.getPosition()[1], Earth.getPosition()[2]-spaceship.getPosition()[2]);

        if (spaceshipTitanEuclideanDistance < Titan.getRadius()+200 ){
//            System.out.println(Titan.getName());
            spaceship.setVelocity(spaceship.impulseApplier(new double[]{0, 0, 0}));
        }
        if ((spaceshipEarthEuclideanDistance < Earth.getRadius()+7000 && CosmicEnvironment.getTime() > 700)){
//            System.out.println(Earth.getName());
            spaceship.setVelocity(spaceship.impulseApplier(new double[]{0, 0, 0}));
        }
    }
    /**
     *  Applies the thrust on the spaceship to get to Earth on a specific day after Titan is reached
     * @param spaceship - spaceship that uses thrust
     * @param currentTime - time of the simulation in days at the moment
     * */
    public static double[] thrustToReturn(Spaceship spaceship,double currentTime){
        CollisionBody Earth= CosmicEntityPanelEnv.planetsList.get(3);
        double spaceshipEarthEuclideanDistance=PhysicsState.euclideanDist(Earth.getPosition()[0]-spaceship.getPosition()[0]
                ,Earth.getPosition()[1]-spaceship.getPosition()[1],
                Earth.getPosition()[2]-spaceship.getPosition()[2]);
        double[] pos=Earth.getPosition();
        double[] distance = new double[3]; //{1.3568028806840527E9, -5.065585905876399E8, -4.482037249484805E7};
        for (int i = 0; i < 3; i++) {
            distance[i] = pos[i] - spaceship.getPosition()[i];
        }
        double timeToReach = 730 - currentTime;
        if (timeToReach == 0) //division by 0 into account
            timeToReach = 1;

        double[] desiredVel = spaceship.getDesiredVelocity(distance, timeToReach);
        return spaceship.impulseApplier(desiredVel);

    }


}
