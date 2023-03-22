package GitHub.solarSystem_titanLanding_g11.src.main.java.phase1;

public class EulerSolverHelper {

    public double[] getGravitationalForce(Planet planet){
        dataStoring collection=new dataStoring();
        double[] gravitationVector=new double[3];
        final double G=6.6743 * Math.pow(10, -20);
        /*for (Planet planets:collection.getData()) {
            if(!planets.equals())
        }*/
        for (int i = 0; i < 3; i++) {
            Planet[] allPlanets = collection.getAllPlanets();
            for (int j = 0; j < allPlanets.length; j++) {
                Planet otherPlanets = allPlanets[j];
                if (otherPlanets.getPosition()[i] - planet.getPosition()[i] != 0) {
                    gravitationVector[i] += (G * otherPlanets.getMass() * planet.getMass()) * ((planet.getPosition()[i] - otherPlanets.getPosition()[i]) / Math.pow(Math.sqrt(Math.pow(planet.getPosition()[i] - otherPlanets.getPosition()[i], 2)), 3));
                    break;
                }
                break;
            }
        }
        for (int i = 0; i < gravitationVector.length; i++) {
            gravitationVector[i]=-gravitationVector[i];
        }
        return gravitationVector;//we obtain a 3d vector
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
        Planet Earth = new Planet(new double[]{-1.48E+08,-2.78E+07,3.37E+04},new double[] {5.05E+00, -2.94E+01, 1.71E-03},5.97E+24,6371);
        double[] ans = getGravitationalForce(Earth);
        System.out.println(ans[0]);
    }


}
