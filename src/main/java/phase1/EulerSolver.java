package GitHub.solarSystem_titanLanding_g11.src.main.java.phase1;

import java.util.ArrayList;


public class EulerSolver {
    CosmicEntityPanelEnv env=new CosmicEntityPanelEnv();
    ArrayList<Planet> collection=env.planetsList;

    public double[] getGravitationalForce(Planet planet){
        double[] gravitionVector=new double[3];
        final double G=6.6743 * Math.pow(10, -20);
        for (int i = 0; i < 3; i++) {
            for (Planet otherPlanets : collection){
                if(otherPlanets.getPosition()[i]-planet.getPosition()[i]!=0 && (int)otherPlanets.getMass()!=50000 && !planet.getName().equals("Sun")){
                    gravitionVector[i]+=(G*otherPlanets.getMass()*planet.getMass())*((planet.getPosition()[i]-otherPlanets.getPosition()[i])/Math.pow(Math.sqrt(Math.pow(planet.getPosition()[i]-otherPlanets.getPosition()[i],2)),3));
                }
            }
        }
        for (int i = 0; i < gravitionVector.length; i++) {
            gravitionVector[i]=-gravitionVector[i];
        }
        return gravitionVector;//we obtain a 3d vector
    }

    public double[] getAccelerationVector(Planet planet){
        double[] array=getGravitationalForce(planet);
        double mass=planet.getMass();
        double[] accelerationVector=new double[3];
        for(int i=0;i<array.length;i++){
            accelerationVector[i]=array[i]/mass;
        }
        return accelerationVector;//we obtain a 3d vector
    }
    public void eulerMethod(int nrSteps, double timeStep) {

        for (int i = 0; i < nrSteps; i++) {   // in this loop the velocity and position of the planet is calculated for each time step
            // Calculate new positions for each planet
            for (int j = 0; j < collection.size(); j++) {
                Planet planet = collection.get(j);
                double[] acceleration =getAccelerationVector(planet); //we need the acceleration here

                // Calculate the new velocity
                double[] newVelocity = new double[3];
                for (int k = 0; k < 3; k++) {
                    newVelocity[k] = planet.getVelocity()[k] + acceleration[k] * timeStep;
                }
                planet.setVelocity(newVelocity);

                // Calculate the new position
                double[] newPosition = new double[3];
                for (int g = 0; g < 3; g++) {
                    newPosition[g] = planet.getPosition()[g] + planet.getVelocity()[g] * timeStep;
                }
                planet.setPosition(newPosition);

                // Print new position for planets
               // System.out.printf("Planet %s position: (%.2f, %.2f, %.2f)\n", planet.getName(), newPosition[0] , newPosition[1], newPosition[2]);
            }
        }
    }
    // public double[] getPosition(Planet planet,double timeStep){
    //     double[] arr=new double[3];
    //     for (Planet planets : collection) {
    //         if(planet.getName().equals(planets.getName())){
    //             eulerMethod(1, timeStep);
    //             arr=planets.getPosition();
    //         }
    //     }
    //     return arr;
    // }

    public static void main(String[] args) {
        EulerSolver helper=new EulerSolver();
        double[] initPosition=helper.env.Earth.getPosition();
        for(double d : initPosition){
            System.out.println(d);
        }
        double timeStep = 14*24*60*60;
        double totalTime =365*24*60*60;
        int nrStep = (int)(totalTime/timeStep);

        helper.eulerMethod(nrStep,timeStep);
        double[] newPosition=helper.env.Earth.getPosition();
        for(double d : newPosition) {
            System.out.println(d);
        }
    }
}