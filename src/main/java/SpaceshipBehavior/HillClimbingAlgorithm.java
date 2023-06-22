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
       // System.out.println(Arrays.toString(panel.spaceship.getVelocity()));
        hillClimb(new double[] {39, -30, 0});
    }
    public static double[] hillClimb(double[] desVel){
        double[] currentVelocity = CosmicEntityPanelEnv.spaceship.getVelocity();

//        System.out.println("Bop-beep");

        double[] currentDir = angleOfTrajectory(currentVelocity);
//        System.out.println(Arrays.toString(desVel));
        double[] desDir = angleOfTrajectory(desVel);
//        System.out.println(Arrays.toString(currentVelocity));
        double desVelMagnitude = PhysicsState.euclideanDist(desVel[0], desVel[1], desVel[2]);



        boolean isOnTheRightDirection = true;
        for(int d=0;d<3;d++){
            if (Math.abs(currentDir[d] - desDir[d]) > Math.PI/18){
                isOnTheRightDirection = false;
                break;
            }
        }
        if (isOnTheRightDirection) return currentVelocity;

//        System.out.println("Beep-bop");

        double[][] desiredVelocities = createArrays(400, currentVelocity);
//        System.out.println(Arrays.deepToString(desiredVelocities));
//        double currentDistance = CosmicEntityPanelEnv.getClosestDistance();
        ArrayList<Double> fuelSpent = new ArrayList<>();
//        ArrayList<Double> distanceMinimized = new ArrayList<>();


        for (double[] desiredVelocity : desiredVelocities) {
//            double desiredNorm = PhysicsState.euclideanDist(desiredVelocity[0], desiredVelocity[1], desiredVelocity[2]);

//            distanceMinimized.add(Math.abs(desiredNorm - currentDistance));
            fuelSpent.add(HCFlight(desiredVelocity));
//            System.out.println(Arrays.toString(desiredVelocity));
////            distanceMinimized.sort();
//
//            System.out.println(Math.abs(desiredNorm - currentDistance));
//            System.out.println(HCFlight(desiredVelocity));

        }

        double fuelMinima = fuelSpent.get(0);
        double fuelMinimaChoice;
        int index = 0;
        for (int i = 1; i < desiredVelocities.length; i++) {
            double[] desiredAngle = angleOfTrajectory(desiredVelocities[i]);
            if(Math.abs(desiredAngle[0] - desDir[0]) < Math.PI/18 && Math.abs(desiredAngle[1] - desDir[1]) < Math.PI/18 && Math.abs(desiredAngle[2] - desDir[2]) < Math.PI/18){
                fuelMinimaChoice = fuelSpent.get(i);
                double desiredVelocityMagnitude = PhysicsState.euclideanDist(desiredVelocities[i][0], desiredVelocities[i][1], desiredVelocities[i][2]);
                if (fuelMinimaChoice < fuelMinima && desVelMagnitude <= desiredVelocityMagnitude){
                    fuelMinima = fuelMinimaChoice;
                    index = i;
                }
            }
        }
        System.out.println(fuelMinima + " " + index);
        System.out.println(Arrays.toString(desVel));
        System.out.println(Arrays.toString(desiredVelocities[index]));

        return desiredVelocities[index];
    }

    public static double[] angleOfTrajectory(double[] vector){
        double vectorNorm = PhysicsState.euclideanDist(vector[0], vector[1], vector[2]);

        return new double[] {Math.acos(vector[0]/vectorNorm), Math.acos(vector[1]/vectorNorm), Math.acos(vector[2]/vectorNorm)};
    }

    public static double HCFlight(double[] desVel) {
        return CosmicEntityPanelEnv.spaceship.getFuelPerStep(desVel);
    }

    public static double[][] createArrays(double percentage, double[] inpArray){
        double[] minArray = new double[3];
        double[] maxArray = new double[3];
        for(int d=0;d<3;d++){
            minArray[d] = inpArray[d] - (inpArray[d]*percentage/100);
            maxArray[d] = inpArray[d] + (inpArray[d]*percentage/100);
        }
        double max = 1+(percentage/100);
        double min = 1-(percentage/100);
        double[][] listArray = new double[4000][3];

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
