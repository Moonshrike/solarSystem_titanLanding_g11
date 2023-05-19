package main.java.phase1;

public class PhysicsStateSpaceship {
    public static double[] getGravitationalForce(Planet planet,double time) {
        double[] gravitionVector = new double[3];
        final double G = 6.6743 * Math.pow(10, -20);
        outer: for (Planet otherPlanets : CosmicEntityPanelEnv.planetsList) {
            if ((planet.getName().equals("Sun"))) {
                continue outer;
            }

            if (!otherPlanets.getName().equals(planet.getName())) {
                double euclideanDist = Math.pow(planet.getPosition()[0] - otherPlanets.getPosition()[0], 2)
                        + Math.pow(planet.getPosition()[1] - otherPlanets.getPosition()[1], 2)
                        + Math.pow(planet.getPosition()[2] - otherPlanets.getPosition()[2], 2);
                for (int i = 0; i < 3; i++) {
                    gravitionVector[i] += (G * otherPlanets.getMass() * planet.getMass())
                            * ((planet.getPosition()[i] - otherPlanets.getPosition()[i])
                            / Math.pow(Math.sqrt(euclideanDist), 3));
                }
            }
        }
        for (int i = 0; i < gravitionVector.length; i++) {
            gravitionVector[i] = -gravitionVector[i];
        }
        return gravitionVector;// we obtain a 3d vector
    }


    public static double[] getImpulseVector(Planet planet,double time,double timeStep) {
        double[] array = getGravitationalForce(planet,time);
        double[] myArr= getGravitationalForce(planet, time+timeStep);
        double[] impulseVector=new double[3];
        for (int i = 0; i < impulseVector.length; i++) {
            impulseVector[i]=myArr[i]-array[i];
        }
        return impulseVector;
    } 
    public static double[] getVelocityVector(Planet planet,double time,double timeStep) {
        double[] arr=getImpulseVector(planet, time, timeStep);
        double mass=planet.getMass();
        double[] velocityVector=new double[3];
        for (int i = 0; i < velocityVector.length; i++) {
            velocityVector[i]=arr[i]/mass;
        }
        return velocityVector;
    }
    public static double[] getPositionVector(Planet planet,double time,double timeStep){
        double[] arr=getVelocityVector(planet, time, timeStep);
        double[] previousPosition=getPositionVector(planet, time-timeStep, timeStep);
        double[] positionVector=new double[3];
        for (int i = 0; i < positionVector.length; i++) {
            positionVector[i]=previousPosition[i]+arr[i]*timeStep;
        }
        return positionVector;
    }
}
