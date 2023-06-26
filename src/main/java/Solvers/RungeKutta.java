package Solvers;

import Main.*;
import Physics.PhysicsState;
import SpaceObjects.*;
import java.util.ArrayList;
import java.util.function.BiFunction;

/**
 * This class implements the Runge-Kutta method for solving ordinary differential equations.
 */
public class RungeKutta {

    /**
     * Calculates the intermediate value of k1 for the 4th order Runge-Kutta method.
     *
     * @param t0       The initial time.
     * @param derVal   The derivative value at time t0.
     * @param timeStep The time step size.
     * @param F        The function defining the derivative.
     * @return The value of k1.
     */
    public static DoubleVector k1Value(double t0, DoubleVector derVal, double timeStep, BiFunction<Double, DoubleVector, DoubleVector> F) {
        DoubleVector k1 = new DoubleVector(null);
        k1 = F.apply(t0, derVal).scalarMultiplication(timeStep);
        return k1;
    }

    /**
     * Calculates the intermediate value of k2 for the 4th order Runge-Kutta method.
     *
     * @param t0       The initial time.
     * @param derVal   The derivative value at time t0.
     * @param h        The time step size.
     * @param k1       The value of k1.
     * @param F        The function defining the derivative.
     * @return The value of k2.
     */
    public static DoubleVector k2Value(double t0, DoubleVector derVal, double h, DoubleVector k1, BiFunction<Double, DoubleVector, DoubleVector> F) {
        DoubleVector k2 = new DoubleVector(null);
        k2 = F.apply(t0 + h / 2, derVal.addition(k1.scalarMultiplication(0.5))).scalarMultiplication(h);
        return k2;
    }

    /**
     * Calculates the intermediate value of k3 for the 4th order Runge-Kutta method.
     *
     * @param t0       The initial time.
     * @param derVal   The derivative value at time t0.
     * @param h        The time step size.
     * @param k2       The value of k2.
     * @param F        The function defining the derivative.
     * @return The value of k3.
     */
    public static DoubleVector k3Value(double t0, DoubleVector derVal, double h, DoubleVector k2, BiFunction<Double, DoubleVector, DoubleVector> F) {
        DoubleVector k3 = new DoubleVector(null);
        k3 = F.apply(t0 + h / 2, derVal.addition(k2.scalarMultiplication(0.5))).scalarMultiplication(h);
        return k3;
    }

    /**
     * Calculates the intermediate value of k4 for the 4th order Runge-Kutta method.
     *
     * @param t0       The initial time.
     * @param derVal   The derivative value at time t0.
     * @param h        The time step size.
     * @param k3       The value of k3.
     * @param F        The function defining the derivative.
     * @return The value of k4.
     */
    public static DoubleVector k4Value(double t0, DoubleVector derVal, double h, DoubleVector k3, BiFunction<Double, DoubleVector, DoubleVector> F) {
        DoubleVector k4 = new DoubleVector(null);
        k4 = F.apply(t0 + h, derVal.addition(k3)).scalarMultiplication(h);
        return k4;
    }



    /**
     * Updates the positions and velocities of the collision bodies using the 4th order Runge-Kutta method
     * taking in consideration this relation:"The acceleration is the time-derivative of velocity,
     * so is the second-derivative of position"
     * @param timeStep     The time step size.
     * @param planetsList  The list of collision bodies.
     */
    public static void update(double timeStep, ArrayList<CollisionBody> planetsList) {
        ArrayList<CollisionBody> newPos = new ArrayList<>(planetsList.size());
        newPos = (ArrayList<CollisionBody>) planetsList.clone();

        for (int j = 0; j < planetsList.size(); j++) {
            // Calculate new positions for each planet
            CollisionBody planetsCopy = newPos.get(j);

            DoubleVector oldVelocity = new DoubleVector(planetsCopy.getVelocity());
            DoubleVector oldPosition = new DoubleVector(planetsCopy.getPosition());

            // K1 value step:
            double[] acceleration1 = PhysicsState.getAccelerationVector(planetsCopy, CosmicEntityPanelEnv.planetsList);
            DoubleVector k1V = k1Value(0.0, oldVelocity, timeStep, (t, derVal) -> new DoubleVector(acceleration1));
            DoubleVector k1P = k1Value(0.0, oldPosition, timeStep, (t, derVal) -> oldVelocity);


            // K2 value step:
            DoubleVector velocity1 = oldVelocity.addition(k1V);
            DoubleVector position1 = oldPosition.addition(k1P);
            planetsCopy.setVelocity(velocity1.getValues());
            planetsCopy.setVelocity(position1.getValues());

            double[] acceleration2 = PhysicsState.getAccelerationVector(planetsCopy, CosmicEntityPanelEnv.planetsList);
            DoubleVector k2V = k2Value(0.0, velocity1, timeStep, k1V, (t, derVal) -> new DoubleVector(acceleration2));
            DoubleVector k2P = k2Value(0.0, position1, timeStep, k1P, (t, derVal) -> velocity1);


            // K3 value step:
            DoubleVector velocity2 = oldVelocity.addition(k2V.scalarMultiplication(0.5));
            DoubleVector position2 = oldPosition.addition(k2P.scalarMultiplication(0.5));
            planetsCopy.setVelocity(velocity2.getValues());
            planetsCopy.setVelocity(position2.getValues());

            double[] acceleration3 = PhysicsState.getAccelerationVector(planetsCopy, CosmicEntityPanelEnv.planetsList);
            DoubleVector k3V = k3Value(0.0, velocity2, timeStep, k2V, (t, derVal) -> new DoubleVector(acceleration3));
            DoubleVector k3P = k3Value(0.0, position2, timeStep, k2P, (t, derVal) -> velocity2);


            // K4 value step:
            DoubleVector velocity3 = oldVelocity.addition(k3V.scalarMultiplication(0.5));
            DoubleVector position3 = oldPosition.addition(k3P.scalarMultiplication(0.5));
            planetsCopy.setVelocity(velocity3.getValues());
            planetsCopy.setVelocity(position3.getValues());

            double[] acceleration4 = PhysicsState.getAccelerationVector(planetsCopy, CosmicEntityPanelEnv.planetsList);
            DoubleVector k4V = k4Value(0.0, velocity3, timeStep, k3V, (t, derVal) -> new DoubleVector(acceleration4));
            DoubleVector k4P = k4Value(0.0, position3, timeStep, k3P, (t, derVal) -> velocity3);

            // Final Step [The formula (k1 + 2 * k2 + 2 * k3 + k4) / 6]
            DoubleVector newVelocity = oldVelocity.addition(k1V.addition(k2V.scalarMultiplication(2)).addition(k3V.scalarMultiplication(2)).addition(k4V).scalarMultiplication(1.0 / 6.0));
            DoubleVector newPosition = oldPosition.addition(k1P.addition(k2P.scalarMultiplication(2)).addition(k3P.scalarMultiplication(2)).addition(k4P).scalarMultiplication(1.0 / 6.0));

            planetsCopy.setVelocity(newVelocity.getValues());
            planetsCopy.setPosition(newPosition.getValues());

            newPos.add(planetsCopy);
        }

        planetsList = (ArrayList<CollisionBody>) newPos.clone();
    }


    /**
     * Solves a system of ordinary differential equations using the 4th order Runge-Kutta method.
     *
     * @param t0     Initial time.
     * @param n      Number of steps.
     * @param h      Step size.
     * @param derVal Initial value of the system of differential equations.
     * @param F      Function representing the derivative of the system of differential equations.
     * @return The solution vector after n steps.
     */

    public static DoubleVector solve(double t0, int n, double h, DoubleVector derVal, BiFunction<Double, DoubleVector, DoubleVector> F) {
        DoubleVector k1, k2, k3, k4;
        for (int i = 0; i < n; i++) {
            k1 = k1Value(t0, derVal, h, F);
            k2 = k2Value(t0, derVal, h, k1, F);
            k3 = k3Value(t0, derVal, h, k2, F);
            k4 = k4Value(t0, derVal, h, k3, F);

            //The formula (k1 + 2 * k2 + 2 * k3 + k4) / 6 is used to calculate the weighted average of the intermediate values, which is then added to the initVector.
            derVal = derVal.addition(k1.addition(k2.scalarMultiplication(2)).addition(k3.scalarMultiplication(2)).addition(k4).scalarMultiplication(1.0 / 6.0)); // Update the value of "initVector" using the Runge-Kutta formula
            t0 += h;
        }
        return derVal;
    }

    public static void main(String[] args) {
        // Define the initial conditions
        double t0 = 0.0; // Initial time
        double h = 1; // Step size
        int n = 10; // Number of steps
        DoubleVector derVal = new DoubleVector(new double[]{1.0}); // Initial value of x

        // Define the function dx/dt = -x
        BiFunction<Double, DoubleVector, DoubleVector> f = (t, x) -> new DoubleVector(new double[]{-x.getValues()[0]});

        // Solve the differential equation using the Runge-Kutta method
        DoubleVector result = solve(t0, n, h, derVal, f);

        // Print the final result
        System.out.println("Final result: " + result.getValues()[0]);
    }


}











