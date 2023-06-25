package Solvers;

import Main.CosmicEntityPanelEnv;
import Physics.PhysicsState;
import SpaceObjects.CollisionBody;

import java.util.ArrayList;

public class RungeKutta {

    public static double[] k1Value( double[] derVal, double timeStep ){
        double[] k1 = new double[derVal.length];
        for (int i = 0; i < derVal.length; i++) {
            k1[i] = derVal[i] * timeStep;

        }
        return k1;
    }

    public static double[] k2_AND_k3Value(double[] derVal, double[] k1_OR_k2, double timeStep) {
        double[] k2 = new double[derVal.length];
        for (int i = 0; i < derVal.length; i++) {
            k2[i] = timeStep * derVal[i] * 0.5 ; // Calculate ti + 1/2*hi and wi + 1/2* ki,1
            k2[i] += k1_OR_k2[i] * 0.5;
        }
        return k2;
    }

    public static double[] k4Value(double[] derVal, double[] k3, double timeStep) {
        double[] k4 = new double[derVal.length];
        for (int i = 0; i < derVal.length; i++) {
            k4[i] = timeStep * derVal[i];; // Calculate ti + hi and wi + ki,3
            k4[i] += k3[i];
        }
        return k4;
    }

    public static double[] finalStep(double[] derVal, double[] k1, double[] k2, double[] k3, double[] k4){
        double[] finalState = new double[derVal.length];
        for (int i = 0; i < derVal.length; i++) {
            finalState[i] = derVal[i] + (k1[i] + 2 * k2[i] + 2 * k3[i] + k4[i]) / 6.0;

        }
        return finalState;
        
    }
    public static void main(String[] args) {
        double [] funcVal = new double[]{1};
        double timeStep = 0.01;
        for (double time = 0; time < 10; time+=timeStep) {
            double [] derVal = new double[]{-funcVal[0]};
            double[] k1 = k1Value(derVal, timeStep);
            double[] k2 = k2_AND_k3Value(derVal, k1, timeStep);
            double[] k3 = k2_AND_k3Value(derVal, k2, timeStep);
            double[] k4 = k4Value(derVal, k3, timeStep);

            funcVal = finalStep(funcVal, k1, k2, k3, k4);
            System.out.println((funcVal[0]));
            
        }

    }

    public static void update ( double timeStep){

        ArrayList<CollisionBody> newPos;

        newPos = (ArrayList<CollisionBody>) CosmicEntityPanelEnv.planetsList.clone();

        for (int i = 0; i < CosmicEntityPanelEnv.planetsList.size(); i++) {

            CollisionBody planetsCopy = newPos.get(i);
            double[] oldVelocity = planetsCopy.getVelocity();
            double[] oldPosition = planetsCopy.getPosition();


            // K1 value step:
            double[] acceleration1 = PhysicsState.getAccelerationVector(planetsCopy, CosmicEntityPanelEnv.planetsList);
            double[] k1V = k1Value(acceleration1, timeStep);
            double[] k1P = k1Value(oldVelocity, timeStep);

            double[] velocity1 = new double[3];
            double[] position1 = new double[3];

            for (int u = 0; u < 3; u++) {
                velocity1[u] = oldVelocity[u] + k1V[u];
                position1[u] = oldPosition[u] + k1P[u];
            }

            //planetsCopy.setVelocity(velocity1);
            planetsCopy.setPosition(position1);


            // K2 value step:
            double[] acceleration2 = PhysicsState.getAccelerationVector(planetsCopy, CosmicEntityPanelEnv.planetsList);
            double[] k2V = k2_AND_k3Value(acceleration2, k1V, timeStep);
            double[] k2P = k2_AND_k3Value(planetsCopy.getVelocity(), k1P, timeStep);

            double[] velocity2 = new double[3];
            double[] position2 = new double[3];

            for (int j = 0; j < 3; j++) {
                velocity2[j] = planetsCopy.getVelocity()[j] + k2V[j];
                position2[j] = planetsCopy.getPosition()[j] + k2P[j];
            }

            //planetsCopy.setVelocity(velocity2);
            planetsCopy.setPosition(position2);


            // K3 value step:
            double[] acceleration3 = PhysicsState.getAccelerationVector(planetsCopy, CosmicEntityPanelEnv.planetsList);
            double[] k3V = k2_AND_k3Value(acceleration3, k2V, timeStep);
            double[] k3P = k2_AND_k3Value(planetsCopy.getVelocity(), k2P, timeStep);

            double[] velocity3 = new double[3];
            double[] position3 = new double[3];

            for (int k = 0; k < 3; k++) {
                velocity3[k] = planetsCopy.getVelocity()[k] + k3V[k];
                position3[k] = planetsCopy.getPosition()[k] + k3P[k];
            }

            //planetsCopy.setVelocity(velocity3);
            planetsCopy.setPosition(position3);


            //K4 value step:
            double[] acceleration4 = PhysicsState.getAccelerationVector(planetsCopy, CosmicEntityPanelEnv.planetsList);
            double[] k4V = k4Value(acceleration4, k3V, timeStep);
            double[] k4P = k4Value(planetsCopy.getVelocity(), k3P, timeStep);

            double[] velocity4 = new double[3];
            double[] position4 = new double[3];

            for (int v = 0; v < 3; v++) {
                velocity4[v] = planetsCopy.getVelocity()[v] + k4V[v];
                position4[v] = planetsCopy.getPosition()[v] + k4P[v];
            }

            planetsCopy.setVelocity(velocity4);
            planetsCopy.setPosition(position4);

            //Final Step
            double[] newVelocity = finalStep(oldVelocity, k1V, k2V, k3V, k4V);
            double[] newPosition = finalStep(oldPosition, k1P, k2P, k3P, k4P);

            planetsCopy.setVelocity(newVelocity);
            planetsCopy.setPosition(newPosition);

        }
        CosmicEntityPanelEnv.planetsList = (ArrayList<CollisionBody>) newPos.clone();
    }



}
