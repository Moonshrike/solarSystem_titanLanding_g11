package main.java.phase1;

public class NumericalMethods {

    /**
     * Method to get the updated \3D value\ using Euler's derivative approximation
     * method
     * 
     * @param funcVal current state of value
     * @param derVal  current state of derivative
     * @param h       step size
     * @return funcUpd updated state of \3D value\
     */

    public static double[] eulersMethod(double[] funcVal, double[] derVal, double h) {
        double[] funcUpd = new double[3];
        for (int i = 0; i < 3; i++) {
            funcUpd[i] = funcVal[i] + derVal[i] * h;
        }

        return funcUpd;
    }
}
