//package GitHub.solarSystem_titanLanding_g11.src.main.java.phase1;

public class EulerSolver {
        public static void main(String[] args) {
            // Define time step and total time to simulate
            double timeStep = 24 * 60 * 60; // seconds (1 day)
            double totalTime = 365 * 24 * 60 * 60; // seconds (1 year)
            int nrSteps = (int) (totalTime / timeStep); //this is for the loop that updates the velocity and position for each time step


            dataStoring dataStoring = new dataStoring();
            eulerMethod(dataStoring, nrSteps, timeStep); //get the new values for the position
        }


        /**
         * The method calculates the new Velocity of each planet using the method "getAccelerationVector" from the "EulerSolverHelper" class.
         * After that it calculates the new Position of the planet using the new Velocity calculated previously.
         * @param dataStoring
         * @param nrSteps
         * @param timeStep
         */
        public static void eulerMethod(dataStoring dataStoring, int nrSteps, double timeStep) {
                     EulerSolverHelper helper = new EulerSolverHelper();
            for (int i = 0; i < nrSteps; i++) {   // in this loop the velocity and position of the planet is calculated for each time step
                // Calculate new positions for each planet
                Planet[] allPlanets = dataStoring.getAllPlanets();
                for (int j = 0; j < allPlanets.length; j++) {
                    Planet planet = allPlanets[j];

                    double[] acceleration = helper.getAccelerationVector(planet); //we need the acceleration here

                    // Calculate the new velocity
                    double[] newVelocity = new double[3];
                    for (int k = 0; k < 3; k++) {
                        newVelocity[k] = planet.getVelocity()[k] + acceleration[k] * timeStep;
                    }
                    planet.setVelocity(newVelocity);

                    // Calculate the new position
                    double[] newPosition = new double[3];
                    for (int g = 0; g < 3; g++) {
                        newPosition[g] = planet.getPosition()[g] + planet.getVelocity()[g] * timeStep;
                    }
                    planet.setPosition(newPosition);

                    // Print new position for planets
                    System.out.printf("Planet %s position: (%.2f, %.2f, %.2f)\n", dataStoring.getName(planet), newPosition[0], newPosition[1], newPosition[2]);
                }


            }
        }
    }


