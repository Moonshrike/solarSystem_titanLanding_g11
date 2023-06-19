package Controllers;

public class EquationSolver {
    /**
     * solve second derivative using formula: f''(x)=  (f(x+h)-2f(x)+f(x-h))/h^2
     * @param previous
     * @return
     */
    public double secondDerivative(double timeStep,double previous_Y,double current_Y,double next_Y){
        double secondDer= (next_Y-2*current_Y+previous_Y)/Math.pow(timeStep,2);
        return secondDer;
    }
    public double[] equationSolver(double firstRow,double secondRow){
        double[] thetaAndUArray=new double[2];
        double[] solution = new double[2];

        double theta = Math.atan2(firstRow, secondRow);

        // Solve for u
        double u = secondRow / Math.cos(theta);

        solution[0] = u;
        solution[1] = theta;

        return solution;
    }
}