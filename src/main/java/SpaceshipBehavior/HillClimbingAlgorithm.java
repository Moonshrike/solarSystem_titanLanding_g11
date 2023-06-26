package SpaceshipBehavior;

import Main.CosmicEntityPanelEnv;
import Physics.PhysicsState;
import SpaceObjects.CollisionBody;
import SpaceObjects.Spaceship;

import javax.print.DocFlavor;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * The class that creates hill climbing method
 **/
public class HillClimbingAlgorithm {

    /**
     * @param
     *
     **/
//{39, -30, -33}
    public static void main(String[] args) {

        CosmicEntityPanelEnv panel = new CosmicEntityPanelEnv();

        hillCLimb(new double[] {39, -30, -33}, 8);
    }
    /**
     * hillclimb finds the best velocity to reach desired Planet using random generation
     * @param desVel target velocity
     * @param desiredPlanetNumber target planet in the @see CosmicEntityPanelEnv.planetlist
     * */
    public static double[] hillCLimb(double[] desVel, int desiredPlanetNumber){
        double[] currentVelocity = CosmicEntityPanelEnv.spaceship.getVelocity();

//        System.out.println("Bop-beep");

        double[] currentDir = angleOfTrajectory(currentVelocity);
//        System.out.println(Arrays.toString(desVel));
        double[] desDir = angleOfTrajectory(desVel);
//        System.out.println(Arrays.toString(currentVelocity));
        double desVelMagnitude = PhysicsState.magnitude(desVel);



        boolean isOnTheRightDirection = true;
        for(int d=0;d<3;d++){
            if (Math.abs(currentDir[d] - desDir[d]) > Math.PI/18){
                isOnTheRightDirection = false;
                break;
            }
        }
        if (isOnTheRightDirection) return currentVelocity;

//        System.out.println("Beep-bop");

        double[][] desiredVelocities = createArrays(450, currentVelocity);
//        System.out.println(Arrays.deepToString(desiredVelocities));
        double currentDistance = CosmicEntityPanelEnv.getDistToDesiredPlanet(desiredPlanetNumber);
        double[] currentDistanceinArray = CosmicEntityPanelEnv.getDistToDesiredPlanetInArray(desiredPlanetNumber);
        ArrayList<Double> fuelSpent = new ArrayList<>();
        ArrayList<Double> distanceMinimized = new ArrayList<>();


        for (double[] desiredVelocity : desiredVelocities) {
            double desiredNorm = PhysicsState.magnitude(desiredVelocity);

//            distanceMinimized.add((PhysicsState.euclideanDist(currentDistanceinArray[0] - desiredVelocity[0], currentDistanceinArray[1] - desiredVelocity[1], currentDistanceinArray[2] - desiredVelocity[2])));
            fuelSpent.add(HCFlight(desiredVelocity));
//            System.out.println(Arrays.toString(desiredVelocity));] currentDistanceinArray
////            distanceMinimized.sort();
//
//            System.out.println(Math.abs(desiredNorm - currentDistance));
//            System.out.println(HCFlight(desiredVelocity));

        }

        double currentMinima= fuelSpent.get(0);
        double currentMinimaChoice = 0;
        int index = 0;
        for (int i = 1; i < desiredVelocities.length; i++) {
//            double[] desiredAngle = angleOfTrajectory(desiredVelocities[i]);
//            if(Math.abs(desiredAngle[0] - desDir[0]) < Math.PI/18 && Math.abs(desiredAngle[1] - desDir[1]) < Math.PI/18 && Math.abs(desiredAngle[2] - desDir[2]) < Math.PI/18) {
//                System.out.println("yay");
//            }
//
//
//            currentMinimaChoice = distanceMinimized.get(i)*fuelSpent.get(i);
//            if (currentMinima > currentMinimaChoice){
//                currentMinima = currentMinimaChoice;
//                index = i;
//            }
            double[] desiredAngle = angleOfTrajectory(desiredVelocities[i]);
            if(Math.abs(desiredAngle[0] - desDir[0]) < Math.PI/18 && Math.abs(desiredAngle[1] - desDir[1]) < Math.PI/18 && Math.abs(desiredAngle[2] - desDir[2]) < Math.PI/18){
                currentMinimaChoice = fuelSpent.get(i);
                double desiredVelocityMagnitude = PhysicsState.magnitude(desiredVelocities[i]);
                if (currentMinimaChoice < currentMinima && desVelMagnitude <= desiredVelocityMagnitude){
                    currentMinima = currentMinimaChoice;
                    index = i;
                }
            }
        }
//        System.out.println(currentMinima + " " + index);
//        System.out.println(Arrays.toString(desVel));
//        System.out.println(Arrays.toString(desiredVelocities[index]));

        return desiredVelocities[index];
    }
/**
 * @param vector nD vector
 * @return nD array of angles in each dimension
 * */
    public static double[] angleOfTrajectory(double[] vector){
        double vectorNorm = PhysicsState.magnitude(vector);

        return new double[] {Math.acos(vector[0]/vectorNorm), Math.acos(vector[1]/vectorNorm), Math.acos(vector[2]/vectorNorm)};
    }
    /**
     * @param desVel chosen velocity to test the fuel output
     * @return fuel spent
     * */
    public static double HCFlight(double[] desVel) {
        return CosmicEntityPanelEnv.spaceship.getFuelPerStep(desVel);
    }
/** Random vector generator
 * @param percentage how each vector differs from the inpArray
 * @param inpArray from which the randomised set of vectors is derived
 * */
    public static double[][] createArrays(double percentage, double[] inpArray){
        double[] minArray = new double[3];
        double[] maxArray = new double[3];
        for(int d=0;d<3;d++){
            minArray[d] = inpArray[d] - (inpArray[d]*percentage/100);
            maxArray[d] = inpArray[d] + (inpArray[d]*percentage/100);
        }
        double max = 1+(percentage/100);
        double min = 1-(percentage/100);
        double[][] listArray = new double[10000][3];

        for(int iA=0; iA<listArray.length; iA++){
            for(int d=0;d<listArray[iA].length;d++){
                listArray[iA][d] = ((Math.random() * (max - min)) + min)*inpArray[d];
            }
        }
        for(int d=0;d<3;d++){
            listArray[48][d] = minArray[d];
            listArray[49][d] = maxArray[d];
        }

        return listArray;
    }


}
