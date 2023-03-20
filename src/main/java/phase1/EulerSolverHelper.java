package main.java.phase1;


public class EulerSolverHelper {

    public double[] getGravitationalForce(Planet planet){
        DataCollection collection=new DataCollection();
        double[] gravitionVector=new double[3];
        final double G=6.6743 * Math.pow(10, -20);
        for (int i = 0; i < 3; i++) {
            for (Planet otherPlanets : collection.getData()){
                gravitionVector[i]+=(G* otherPlanets.getMass()*planet.getMass())*((planet.getPosition()-otherPlanets.getPosition())/Math.pow(Math.sqrt(planet.getPosition()-otherPlanets.getPosition()),3));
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
        Planet Earth = new Planet(new double[]{-1.48E+08,-2.78E+07,3.37E+04},new double[] {5.05E+00, -2.94E+01, 1.71E-03},5.97E+24,6371);
        System.out.println(helper.getGravitationalForce(Earth));
    }
}
