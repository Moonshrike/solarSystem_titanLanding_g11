package GitHub.solarSystem_titanLanding_g11.src.main.java.phase1;

import java.util.ArrayList;

public class EulerSolverHelper {
    DataCollection myCollection=new DataCollection();
    ArrayList<Planet> collection=myCollection.getData();

    public double[] getGravitationalForce(Planet planet){
        double[] gravitionVector=new double[3];
        final double G=6.6743 * Math.pow(10, -20);
        /*for (Planet planets:collection.getData()) {
            if(!planets.equals())
        }*/
        for (int i = 0; i < 3; i++) {
            for (Planet otherPlanets : collection){
                if(otherPlanets.getPosition()[i]-planet.getPosition()[i]!=0){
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
    public static void main(String[] args) {
        EulerSolverHelper helper=new EulerSolverHelper();
        Planet Mercury = new Planet(new double[]{7.83E+06,4.49E+07,2.87E+06},new double[] {-5.75E+01, 1.15E+01, 6.22E+00},13.30E+23,2440);
        double[] array=helper.getGravitationalForce(Mercury);
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
    }
}
