package Controllers;

public class EquationSolver {
    /**
     * solve second derivative using formula: f''(x)=  (f(x+h)-2f(x)+f(x-h))/h^2
     * @param timeStep
     * @param previous_Y
     * @param current_Y
     * @param next_Y
     * @return
     */
    public double secondDerivative(double timeStep,double previous_Y,double current_Y,double next_Y){
        double secondDer= (next_Y-2*current_Y+previous_Y)/Math.pow(timeStep,2);
        return secondDer;
    }

    /**
     * need to check Umax and Vmax
     * need to do second derivative of theta to check Vmax(we need previous,current and next theta: so we need to solve the equation for the next step)
     * @param firstRow
     * @param secondRow
     * @return
     */
    public double[] equationSolver(double derX,double derY){
        double[] thetaAndUArray=new double[2];
        double[] solution = new double[2];

        double theta = Math.atan2(derY, derX);

        // Solve for u
        double u = derY / Math.cos(theta);

        solution[0] = u;
        solution[1] = theta;

        return solution;
    }
}