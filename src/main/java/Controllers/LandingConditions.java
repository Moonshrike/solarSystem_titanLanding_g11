package Controllers;

public class LandingConditions {
    public static final double g = 1.352 * Math.pow(10,-3); // km/s^2

    public static final double deltaX = 0.0001; // km
    public static final double deltaTheta = 0.02; // km
    public static final double epsilonX = 0.1; // s^-1
    public static final double epsilonY = 0.0001; // km/s^-1
    public static final double epsilonTheta = 0.01; // rad/s^-1
    public static final double[] landingPad = new double[] {0, 0};

    public static boolean IsLandingSafe(double x, double theta, double dx, double dy, double dTheta){
        return (Math.abs(x) <= deltaX && (theta%(2*Math.PI)<=deltaTheta) && dx <= epsilonX && dy <= epsilonY && dTheta == epsilonTheta);
    }

}
