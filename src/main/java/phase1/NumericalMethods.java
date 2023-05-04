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

    public static double[] improvedEulersMethod(double[] funcVal, double[] derVal, double h) {
        double[] funcUpd = new double[3];
        double[] temp = new double[3];
        for (int i = 0; i < temp.length; i++) {
            temp[i] = funcUpd[i] + h * derVal[i];
        }

        double[] eulersIntermediate = eulersMethod(funcVal, temp, h);

        for (int i = 0; i < 3; i++) {
            eulersIntermediate[i] += h;
            funcUpd[i] = funcVal[i] + (h / 2) * (derVal[i] + eulersIntermediate[i]);
        }

        return funcUpd;
    }
}
