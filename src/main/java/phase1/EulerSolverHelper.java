public class EulerSolverHelper {

    public double[] getGravitationalForce(Planet planet){
        DataCollection collection=new DataCollection();
        double[] gravitionVector=new double[3];
        final double G=6.6743 * Math.pow(10, -20);
        /*for (Planet planets:collection.getData()) {
            if(!planets.equals())
        }*/
        for (int i = 0; i < 3; i++) {
            for (Planet otherPlanets : collection.getData()){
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
        Planet Mercury = new Planet(new double[]{7.83e06,4.49e07,2.87e06},new double[] {-5.75e01, 1.15e01, 6.22e00},13.30e23,2440);
        double[] array=helper.getGravitationalForce(Mercury);
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
    }
}
