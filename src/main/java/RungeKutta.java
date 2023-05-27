

public class RungeKutta {
    public static void implRungeKutta4(double timeStep) {
        CosmicEntityPanelEnv.planetsList.forEach(planets -> {
            double[] oldVelocity = planets.getVelocity();
            double[] oldPosition = planets.getPosition();
            double[] accel = PhysicsState.getAccelerationVector(planets);

            double[] newVelocity = rungeKutta4(accel, oldVelocity, timeStep);
            double[] newPosition = calculateNewPosition(oldPosition, newVelocity, timeStep);

            planets.setVelocity(newVelocity);
            planets.setPosition(newPosition);
        });
    }

    public static double[] rungeKutta4(double[] accel, double[] oldVelocity, double timeStep) {
        double[][] kVelocity = new double[4][3];

        for (int i = 0; i < 3; i++) {
            kVelocity[0][i] = timeStep * accel[i];
        }

        for (int j = 1; j < 4; j++) {
            double[] velocity = new double[3];

            for (int i = 0; i < 3; i++) {
                velocity[i] = oldVelocity[i] + kVelocity[j - 1][i] / 2;
            }

            for (int i = 0; i < 3; i++) {
                kVelocity[j][i] = timeStep * accel[i];
            }
        }

        double[] newVelocity = new double[3];

        for (int i = 0; i < 3; i++) {
            newVelocity[i] = oldVelocity[i] + (kVelocity[0][i] + 2 * kVelocity[1][i] + 2 * kVelocity[2][i] + kVelocity[3][i]) / 6;
        }

        return newVelocity;
    }
    private static double[] calculateNewPosition(double[] oldPosition, double[] velocity, double timeStep) {
        double[] newPosition = new double[3];

        for (int i = 0; i < 3; i++) {
            newPosition[i] = oldPosition[i] + timeStep * velocity[i];
        }

        return newPosition;
    }


}


